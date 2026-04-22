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
      //@Autowired
      //private vendor ven1
       //@Autowired
      //private vendor ven2
       //@Autowired
      //private vendor ven3

    private void fillVendors() {
        Vendor ven1 = new Vendor("1", "Anubhav Technologies", "Minakshi Sen", "Madhu", "Reddy", "anubhav.com");
        Vendor ven2 = new Vendor("2", "Tech Solutions", "John Doe", "John", "Doe", "techsolutions.com");
        Vendor ven3 = new Vendor("3", "Global Corp", "Jane Smith", "Jane", "Smith", "globalcorp.com");
        vendors.put("1", ven1);
        vendors.put("2", ven2);
        vendors.put("3", ven3);
    }

    public VendorService() {
        fillVendors();
    }

    //get All Vendors- return a internal table of all the vendors
    public  HashMap<String, Vendor> getAllVendors() {
        return vendors;
    }

    // read single vendor by KEY - read table itab with key and return the value

    public Vendor readVendorByID(String vendorId) {
        return vendors.get(vendorId);
    }

    // Add new record to vendors - Append wa to itab

    public Vendor addVendor(Vendor newVendor) {
        vendors.put(newVendor.getCode(), newVendor);
        return newVendor;
    }

    public Vendor updateVendorByID(String vendorId, Vendor updatedVendor) {
        vendors.put(vendorId, updatedVendor);
        return updatedVendor;
    }

    public Vendor deleteVendorByID(String vendorId) {
        return vendors.remove(vendorId);
    }

    

}
