package com.example.testing.configure;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class VideoWebConfig implements WebMvcConfigurer {
	  public void addResourceHandlers(ResourceHandlerRegistry registry) {
		    registry.addResourceHandler(new String[] { "/videouploads/**" }).addResourceLocations(new String[] { "file:" + System.getProperty("user.dir") + "/videouploads/" });
		  }
		}