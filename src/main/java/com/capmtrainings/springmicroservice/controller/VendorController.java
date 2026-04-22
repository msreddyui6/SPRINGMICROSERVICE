package com.capmtrainings.springmicroservice.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.capmtrainings.springmicroservice.entities.Vendor;
import com.capmtrainings.springmicroservice.services.VendorService;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController

public class VendorController {

    @Autowired
    public VendorService myVendorSrv;

    @RequestMapping("/vendors")
    public HashMap<String, Vendor> getAllVendors() {
        return myVendorSrv.getAllVendors();
    }
   
    

}
