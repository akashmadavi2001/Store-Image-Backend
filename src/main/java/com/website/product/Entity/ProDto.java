package com.website.product.Entity;

import org.springframework.web.multipart.MultipartFile;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProDto {
    
    private String name;
    private String text;
    private double price;
    private MultipartFile imgfile;

}
