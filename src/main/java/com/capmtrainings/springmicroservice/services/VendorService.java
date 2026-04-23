package com.capmtrainings.springmicroservice.services;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.capmtrainings.springmicroservice.entities.Vendor;
@Component
public class VendorService {
    // this is like a internal table in java - variable which can store multiple
// VENDOR objects

    private HashMap<String, Vendor> vendors = new HashMap<String, Vendor>();
    //scope class instance name- private vendor objects - ven1, ven2, ven3
      @Autowired
      private Vendor ven1;
    @Autowired
      private Vendor ven2;
     @Autowired
      private Vendor ven3;

    private void fillVendors() {
       // Vendor ven1 = new Vendor("1", "Anubhav Technologies", "Minakshi Sen", "Madhu", "Reddy", "anubhav.com");
       // Vendor ven2 = new Vendor("2", "Tech Solutions", "John Doe", "John", "Doe", "techsolutions.com");
       // Vendor ven3 = new Vendor("3", "Global Corp", "Jane Smith", "Jane", "Smith", "globalcorp.com");
        vendors.put("1", ven1);
        vendors.put("2", ven2);
        vendors.put("3", ven3);
        ven1.setCode("Vend1");
        ven2.setCode("Vend2");
        ven3.setCode("Vend3");
    }

    public VendorService() {
        //fillVendors();
    }

    //get All Vendors- return a internal table of all the vendors
    public  HashMap<String, Vendor> getAllVendors() {
        fillVendors();
        return vendors;
    }

    // read single vendor by KEY - read table itab with key and return the value

    public Vendor readVendorByID(String vendorId) {
        fillVendors();
        return vendors.get(vendorId);
    }

    // Add new record to vendors - Append wa to itab

    public Vendor addVendor(Vendor newVendor) {
        fillVendors();
        vendors.put(newVendor.getCode(), newVendor);
        return newVendor;
    }

    public Vendor updateVendorByID(String vendorId, Vendor updatedVendor) {
        fillVendors();
        vendors.put(vendorId, updatedVendor);
        return updatedVendor;
    }

    public Vendor deleteVendorByID(String vendorId) {
        fillVendors();
        return vendors.remove(vendorId);
    }

    

}
