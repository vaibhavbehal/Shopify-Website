package com.example.testing.controller;

import com.example.testing.CustomerEntity.CartTable;
import com.example.testing.CustomerEntity.Customer;
import com.example.testing.CustomerEntity.CustomerOrder;
import com.example.testing.CustomerRepository.CustomerAddToCartPage;
import com.example.testing.CustomerRepository.CustomerOrderRepository;
import com.example.testing.CustomerRepository.CustomerRepo;
import com.example.testing.CustomerService.CustomerServices;
import com.example.testing.CustomerService.EmailService;
import com.example.testing.entity.Admin;
import com.example.testing.entity.AdminImage;
import com.example.testing.entity.NewAdminImage;
import com.example.testing.repo.AdminImageRepo;
import com.example.testing.repo.NewAdminImageRepo;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CustomerController {
Random random=new Random(1000);
	 @Autowired
	  private CustomerRepo customerRepo;
	  
	  @Autowired
	  private CustomerServices customerServices;
	  
	  @Autowired
	  private AdminImageRepo adminImageRepo;
	  
	  @Autowired
	  private CustomerOrderRepository customerOrderRepository;
	  
	  @Autowired
	  private NewAdminImageRepo newAdminImageRepo;
	  
	  @Autowired
	  private CustomerAddToCartPage customerAddToCartPage;
	  
	  @Autowired
	  private EmailService emailService;
	  
	  @GetMapping({"/welcomecustomer"})
	  public String welcome(Model model) {
	    return "customer1";
	  }
	  
	  @GetMapping({"/customersign"})
	  public String signpage(Model model) {
	    model.addAttribute("customer", new Customer());
	    return "customersignpag";
	  }
	  
	  @PostMapping({"/customersigninpagestore"})
	  public String customersignindatabase(@ModelAttribute("customer") Customer customer, HttpSession session, Model model) {
	    Customer c = this.customerRepo.findByEmail(customer.getEmail());
	    if (c == null) {
	      this.customerRepo.save(customer);
	      return "redirect:/welcomecustomer";
	    } 
	    return "customersignpag";
	  }
	  
	  @GetMapping({"/customerloginpage"})
	  public String customerlogin(Model model) {
	    model.addAttribute("customer", new Customer());
	    return "customerlogin";
	  }
	  
	  @PostMapping({"/customerloginstore"})
	  public String customerlogincheck(@ModelAttribute("customer") Customer customer, HttpSession session, Model model, @RequestParam(value = "page", defaultValue = "0") int page, @RequestParam(value = "size", defaultValue = "13") int size, @RequestParam(value = "sortBy", defaultValue = "name") String sortBy, @RequestParam(value = "direction", defaultValue = "asc") String direction) {
	    Customer validcustomer = this.customerServices.loggedincustomer(customer.getEmail(), customer.getPassword());
	    Sort sort = direction.equals("desc") ? Sort.by(new String[] { sortBy }).descending() : Sort.by(new String[] { sortBy }).ascending();
	    PageRequest pageable = PageRequest.of(page, size, sort);
	    if (validcustomer != null) {
	      session.setAttribute("loggedincustomername", validcustomer.getName());
	      session.setAttribute("loggedincustomer", validcustomer);
	      Admin loggedInAdmin = (Admin)session.getAttribute("loggedInAdmin");
	      Page<AdminImage> adminimages = this.adminImageRepo.findAdminImageByAdmin(Integer.valueOf(loggedInAdmin.getId()), (Pageable)pageable);
	      model.addAttribute("showlists", adminimages);
	      return "customerimagepage";
	    } 
	    return "redirect:/customerloginpage";
	  }
	  
	  @GetMapping({"/customerorderhistory"})
	  public String customerorder(Model model, HttpSession session) {
	    Customer loggedInCustomer = (Customer)session.getAttribute("loggedincustomer");
	    Customer customer = this.customerRepo.findById(Integer.valueOf(loggedInCustomer.getCustomerid())).get();
	    String email = customer.getEmail();
	    model.addAttribute("checkemail", email);
	    List<CustomerOrder> orders = this.customerOrderRepository.findAll();
	    model.addAttribute("orders", orders);
	    return "showingcustomerorderdetails";
	  }
	  
	  @GetMapping({"/showingnewimagesss/{aId}"})
	  public String showingnewimages(@PathVariable int aId, Model model) {
	    List<NewAdminImage> newAdminImage = this.newAdminImageRepo.findNewAdminImageByAdminImage(Integer.valueOf(aId));
	    model.addAttribute("newAdminImages", newAdminImage);
	    AdminImage adminImage = this.adminImageRepo.findById(Integer.valueOf(aId)).get();
	    model.addAttribute("adminImagess", adminImage);
	    return "ShowingCustomerImages";
	  }
	  
	  @PostMapping({"/updatestock/{aId}"})
	  @ResponseBody
	  public String updatingstock(@PathVariable int aId, @RequestParam("decreases") Integer decreases, HttpSession session) {
	    System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	    AdminImage adminImage = this.adminImageRepo.findById(Integer.valueOf(aId)).get();
	    int checkingstock = adminImage.getStock();
	    if (checkingstock <= 0)
	      return "this item is out of stock"; 
	    adminImage.setStock(decreases.intValue());
	    this.adminImageRepo.save(adminImage);
	    System.out.println("" + adminImage.getStock() + "????????????????????????");
	    return "success";
	  }
	  
	  @GetMapping({"/buyImage"})
	  public String payment(Model model, @RequestParam("imageId") int imageId, HttpSession session, @RequestParam("price") int price, @RequestParam("quantity") int quantity, @RequestParam("doing") int doing) {
	    Customer loggedInCustomer = (Customer)session.getAttribute("loggedincustomer");
	    System.out.println("" + doing + " ??????????????????????????????????????????????????????");
	    if (loggedInCustomer == null)
	      return "redirect:/customerloginpage"; 
	    AdminImage selectedImage = this.adminImageRepo.findById(Integer.valueOf(imageId)).orElse(null);
	    if (selectedImage == null)
	      return "redirect:/customerimagepage"; 
	    CustomerOrder order = new CustomerOrder();
	    order.setCustomer(loggedInCustomer);
	    order.setAdminImage(selectedImage);
	    order.setName(loggedInCustomer.getName());
	    order.setEmail(loggedInCustomer.getEmail());
	    order.setStatus("pending");
	    order.setPrice(price);
	    order.setQuantity(quantity);
	    this.customerOrderRepository.save(order);
	    model.addAttribute("doing", Integer.valueOf(doing));
	    model.addAttribute("price", Integer.valueOf(price));
	    model.addAttribute("quantity", Integer.valueOf(quantity));
	    model.addAttribute("selectedImages", selectedImage);
	    return "orderSuccess";
	  }
	  
	  @PostMapping({"/addtocart"})
	  public String addtocart(@RequestParam("cart") int cart, Model model, HttpSession session) {
	    AdminImage adminImage = this.adminImageRepo.findById(Integer.valueOf(cart)).get();
	    Customer loggedInCustomer = (Customer)session.getAttribute("loggedincustomer");
	    Customer customer = this.customerRepo.findById(Integer.valueOf(loggedInCustomer.getCustomerid())).get();
	    int a = adminImage.getaId();
	    List<CartTable> carttable = this.customerAddToCartPage.findCartTableByAdminImage(adminImage.getaId());
	    boolean alreadyExists = carttable.stream().anyMatch(c -> (c.getCustomer().getCustomerid() == customer.getCustomerid()));
	    if (!alreadyExists) {
	      System.out.println("yes ????????");
	      CartTable cartTable = new CartTable();
	      cartTable.setImage(adminImage.getImage());
	      cartTable.setAdminImage(adminImage);
	      cartTable.setCustomer(loggedInCustomer);
	      cartTable.setName(customer.getName());
	      this.customerAddToCartPage.save(cartTable);
	    } 
	    List<CartTable> carttables = this.customerAddToCartPage.findCartTableByCustomer(loggedInCustomer.getCustomerid());
	    model.addAttribute("carttables", carttables);
	    System.out.println("outttt>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> ????????");
	    return "addcartpage";
	  }
	  
	  @GetMapping({"/showingcustomercart"})
	  public String showingcustomercart(HttpSession session, Model model) {
	    Customer loggedInCustomer = (Customer)session.getAttribute("loggedincustomer");
	    List<CartTable> carttables = this.customerAddToCartPage.findCartTableByCustomer(loggedInCustomer.getCustomerid());
	    model.addAttribute("carttables", carttables);
	    return "addcartpage";
	  }
	  
	  @GetMapping({"/findallproducts/{query}"})
	  @ResponseBody
	  public List<AdminImage> findproducts(@PathVariable("query") String query) {
	    return this.adminImageRepo.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(query, query);
	  }
	  
//	  @GetMapping({"/showingallproducts/{brand}/{name}"})
//	  public String finding(@PathVariable("brand") String brand, @PathVariable("name") String name, Model model) {
//	    List<AdminImage> adminImage = this.adminImageRepo.findAdminImageByBrandAndName(brand, name);
//	    model.addAttribute("adminImage", adminImage);
//	    return "customersearchproducts";
//	  }
//	  @GetMapping({"/showingallproducts/{brand}/{name}"})
//	  public String finding(@PathVariable("brand") String brand,@PathVariable("name") String name, Model model) {
//	    List<AdminImage> adminImage = this.adminImageRepo.findAdminImageByBrandAndNameIgnoreCaseContaining(brand,name);
//	    model.addAttribute("adminImage", adminImage);
//	    return "customersearchproducts";
//	  }   
	  @GetMapping("/showingallproducts/{brand}/{name}")
	  public String finding(
	          @PathVariable String brand,
	          @PathVariable String name,
	          Model model) {

	      List<AdminImage> adminImage =
	          adminImageRepo.findExactProducts(
	              brand.trim(),
	              name.trim()
	          );

	      model.addAttribute("adminImage", adminImage);
	      return "customersearchproducts";
	  }


	  
	  @GetMapping({"/logoutpage"})
	  public String logout(HttpSession session) {
	    Customer loggedincustomer = (Customer)session.getAttribute("loggedincustomer");
	    Customer customer = this.customerRepo.findById(Integer.valueOf(loggedincustomer.getCustomerid())).get();
	    this.customerRepo.delete(customer);
	    return "redirect:/customersign";
	  }
	  
	  @GetMapping("/forgetpassword")
	  public String forgetpassword() {
		  return "customerenteremail";
	  }
	  
	  @PostMapping("/otpsend")
	  public String otpsend(@RequestParam("name")String name,HttpSession session) {
		  System.out.println(name +" //////////");
		  int otp=random.nextInt(999999);   
		  String subject="OTP for Welcome Customer";
		  String message=String.valueOf(otp);
		  session.setAttribute("otpcheck", message);
		  session.setAttribute("email", name);
		  System.out.println(message);
		  String to=name;
		  boolean flag=this.emailService.sendEmail(subject, message, to);
		  if(flag) {
			  return "customerenterotp"; 
		  }
		  return ""; 
	  }
	  
	  @PostMapping("/otpcheckings")
	  public String otpchecking(@RequestParam("otpchecking")String otpchecking,HttpSession session ) {
		  String testing=(String) session.getAttribute("otpcheck");
		  String test2=otpchecking;
		  System.out.println(test2);
		  System.out.println(testing);
		  if( testing.equals(test2)) {
			  System.out.println("yes ////////////////////");
		  }
		  else {
			  System.out.println("no//////9999999999999999999999");
		  }
		  return "customerenterpassword";
	  }
	  
	  @PostMapping("/newpasswordset")
	  public String newpasswordset(@RequestParam("newpassword")String newpassword,HttpSession session ) {
		  String testing=(String) session.getAttribute("email");
		  
		  Customer customer=this.customerRepo.findByEmail(testing);
		  System.out.println(customer.getEmail() + " " + customer.getName()); 
		  customer.setPassword(newpassword);
		  this.customerRepo.save(customer);  
		  System.out.println(customer.getPassword() + " " + customer.getEmail()); 
		  
		  return "redirect:/customerloginpage";
	  }
}
   










