package com.example.testing.controller;

import com.example.testing.Adminservice.Adminservice;
import com.example.testing.CustomerEntity.CustomerOrder;
import com.example.testing.CustomerRepository.CustomerOrderRepository;
import com.example.testing.entity.Admin;
import com.example.testing.entity.AdminImage;
import com.example.testing.entity.NewAdminImage;
import com.example.testing.repo.AdminImageRepo;
import com.example.testing.repo.AdminRepo;
import com.example.testing.repo.NewAdminImageRepo;
import jakarta.servlet.http.HttpSession;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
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
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AdminController {

	 @Autowired
	  private AdminRepo adminRepo;
	  
	  @Autowired
	  private Adminservice adminService;
	  
	  @Autowired
	  private AdminImageRepo adminImageRepo;
	  
	  @Autowired
	  private CustomerOrderRepository customerOrderRepository;
	  
	  @Autowired
	  private NewAdminImageRepo newAdminImageRepo;
	  
	  @GetMapping({"/adminfirst"})
	  public String first() {
	    return "adminone";
	  }
	  
	  @GetMapping({"/adminloginpage"})
	  public String adminloginpage(Model model) {
	    model.addAttribute("admin", new Admin());
	    return "adminloginpagefill";
	  }
	  
	  @PostMapping({"/admindetailsstore"})
	  public String admindetailsstore(@ModelAttribute("Admin") Admin admin, HttpSession session, Model model) {
	    Admin existingAdmin = this.adminRepo.findByEmail(admin.getEmail());
	    if (existingAdmin == null) {
	      this.adminRepo.save(admin);
	      return "redirect:/adminfirst";
	    } 
	    model.addAttribute("message", "already exist duplicate data");
	    model.addAttribute("admin", new Admin());
	    return "adminloginpagefill";
	  }
	  
	  @GetMapping({"/adminsign"})
	  public String adminsign(Model model) {
	    model.addAttribute("admin", new Admin());
	    return "adminsignfill";
	  }
	  
	  @PostMapping({"/adminsignindetailsstore"})
	  public String adminsignindetailsstore(@ModelAttribute("Admin") Admin admin, HttpSession session, Model model) {
	    Admin validAdmin = this.adminService.loginAdmin(admin.getEmail(), admin.getPassword());
	    if (validAdmin != null) {
	      session.setAttribute("loggedInAdmin", validAdmin);
	      model.addAttribute("nameis", validAdmin.getName());
	      System.out.println("************************************");
	      System.out.println("Admin logged in: " + validAdmin.getName());
	      return "admindata";
	    } 
	    return "redirect:/adminloginpage";
	  }
	  
	  @GetMapping({"/addimage"})
	  public String addimage(Model model) {
	    model.addAttribute("adminImage", new AdminImage());
	    return "adminimagetable";
	  }
	  
	  @PostMapping({"/adminimageadd"})
	  public String adminimageadd(@RequestParam("profileImage") MultipartFile file, @RequestParam("video") MultipartFile video, @RequestParam("price") int price, @RequestParam("stock") int stock, @RequestParam("name") String name, @RequestParam("tax") int tax, @RequestParam("brand") String brand, HttpSession session, Model model) {
	    try {
	      Admin loggedInAdmin = (Admin)session.getAttribute("loggedInAdmin");
	      if (loggedInAdmin == null)
	        return "redirect:/adminloginpage"; 
	      String fileName = "" + System.currentTimeMillis() + "_" + System.currentTimeMillis();
	      File uploadDir = new File("uploads/");
	      if (!uploadDir.exists())
	        uploadDir.mkdirs(); 
	      Path path = Paths.get(uploadDir.getAbsolutePath(), new String[] { fileName });
	      Files.copy(file.getInputStream(), path, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
	      String videoFileName = null;
	      if (!video.isEmpty()) {
	        videoFileName = "" + System.currentTimeMillis() + "_" + System.currentTimeMillis();
	        File videoDir = new File("videouploads/");
	        if (!videoDir.exists())
	          videoDir.mkdirs(); 
	        Path videoPath = Paths.get(videoDir.getAbsolutePath(), new String[] { videoFileName });
	        Files.copy(video.getInputStream(), videoPath, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
	      } 
	      AdminImage adminImage = new AdminImage();
	      adminImage.setImage(fileName);
	      adminImage.setName(name);
	      adminImage.setPrice(price);
	      adminImage.setStock(stock);
	      adminImage.setAdmin(loggedInAdmin);
	      adminImage.setBrand(brand);
	      adminImage.setTax(tax);
	      adminImage.setVideo(videoFileName);
	      this.adminImageRepo.save(adminImage);
	      System.out.println("not uploaded >>>>>>>>>>>>>>>>>********************************************** ");
	      return "redirect:/showalimages";
	    } catch (Exception e) {
	      System.out.println("not uploaded >>>>>>>>>>>>>>>>> " + e.getMessage());
	      return "adminimagetable";
	    } 
	  }
	  
	  @GetMapping({"/showalimages"})
	  public String showalimages(Model model, HttpSession session, @RequestParam(value = "page", defaultValue = "0") int page, @RequestParam(value = "size", defaultValue = "3") int size, @RequestParam(value = "sortBy", defaultValue = "name") String sortBy, @RequestParam(value = "direction", defaultValue = "asc") String direction) {
	    Admin loggedInAdmin = (Admin)session.getAttribute("loggedInAdmin");
	    Sort sort = direction.equals("desc") ? Sort.by(new String[] { sortBy }).descending() : Sort.by(new String[] { sortBy }).ascending();
	    PageRequest pageable = PageRequest.of(page, size, sort);
	    Page<AdminImage> adminimages = this.adminImageRepo.findAdminImageByAdmin(Integer.valueOf(loggedInAdmin.getId()), (Pageable)pageable);
	    model.addAttribute("showlist", adminimages);
	    model.addAttribute("pagesize", Integer.valueOf(3));
	    return "showingallimages";
	  }
	  
	  @GetMapping({"/viewCustomerOrders"})
	  public String viewCustomerOrders(Model model) {
	    List<CustomerOrder> orders = this.customerOrderRepository.findAll();
	    model.addAttribute("orders", orders);
	    return "adminorders";
	  }
	  
	  @PostMapping({"/updateOrderStatus"})
	  public String updateOrderStatus(@RequestParam("orderId") int orderId, @RequestParam("orderStatus") String orderStatus) {
	    CustomerOrder order = this.customerOrderRepository.findById(Integer.valueOf(orderId)).orElse(null);
	    if (order != null) {
	      order.setStatus(orderStatus);
	      this.customerOrderRepository.save(order);
	    } 
	    return "redirect:/viewCustomerOrders";
	  }
	  
	  @PostMapping({"/newadminimageadd"})
	  public String newadminimageadds(@RequestParam("profileImages") MultipartFile file, @RequestParam("findimage") int findimage, Model model, HttpSession session) {
	    try {
	      System.out.println("not uploaded >>>>>>>>>>>>>>>>>@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ ");
	      AdminImage adminImage = this.adminImageRepo.findById(Integer.valueOf(findimage)).orElse(null);
	      session.setAttribute("newadminImage", adminImage);
	      String fileName = "" + System.currentTimeMillis() + "_" + System.currentTimeMillis();
	      File uploadDir = new File("uploads/");
	      if (!uploadDir.exists())
	        uploadDir.mkdirs(); 
	      Path path = Paths.get(uploadDir.getAbsolutePath(), new String[] { fileName });
	      Files.copy(file.getInputStream(), path, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
	      NewAdminImage newAdminImage = new NewAdminImage();
	      newAdminImage.setAdminImage(adminImage);
	      newAdminImage.setImage(fileName);
	      this.newAdminImageRepo.save(newAdminImage);
	      return "redirect:/showingnewimages/" + adminImage.getaId();
	    } catch (Exception e) {
	      System.out.println("not uploaded >>>>>>>>>>>>>>>>> " + e.getMessage());
	      return "adminimagetable";
	    } 
	  }
	  
	  @GetMapping({"/showingnewimages/{aId}"})
	  public String showingnewimages(@PathVariable int aId, Model model) {
	    List<NewAdminImage> newAdminImage = this.newAdminImageRepo.findNewAdminImageByAdminImage(Integer.valueOf(aId));
	    model.addAttribute("newAdminImages", newAdminImage);
	    AdminImage adminImage = this.adminImageRepo.findById(Integer.valueOf(aId)).get();
	    model.addAttribute("adminImages", adminImage);
	    System.out.println(adminImage.getPrice());
	    System.out.println(adminImage.getStock());
	    System.out.println(adminImage.getTax());
	    return "newshowingadminimages";
	  }
	  
	  @GetMapping({"/search/{query}"})
	  @ResponseBody
	  public List<AdminImage> finding(@PathVariable String query) {
	    return this.adminImageRepo.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(query, query);
	  }
	  
	  @PostMapping({"/submiting"})
	  public String submiting(@RequestParam("profileImage") MultipartFile file, @ModelAttribute AdminImage formImage, HttpSession session) {
	    Admin loggedInAdmin = (Admin)session.getAttribute("loggedInAdmin");
	    AdminImage dbImage = this.adminImageRepo.findById(Integer.valueOf(formImage.getaId())).get();
	    dbImage.setName(formImage.getName());
	    dbImage.setPrice(formImage.getPrice());
	    dbImage.setStock(formImage.getStock());
	    dbImage.setBrand(formImage.getBrand());
	    dbImage.setAdmin(loggedInAdmin);
	    if (!file.isEmpty())
	      try {
	        String fileName = "" + System.currentTimeMillis() + "_" + System.currentTimeMillis();
	        File uploadDir = new File("uploads/");
	        if (!uploadDir.exists())
	          uploadDir.mkdirs(); 
	        Path path = Paths.get(uploadDir.getAbsolutePath(), new String[] { fileName });
	        Files.copy(file.getInputStream(), path, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
	        dbImage.setImage(fileName);
	      } catch (Exception e) {
	        e.printStackTrace();
	      }  
	    this.adminImageRepo.save(dbImage);
	    return "redirect:/showalimages";
	  }
}
