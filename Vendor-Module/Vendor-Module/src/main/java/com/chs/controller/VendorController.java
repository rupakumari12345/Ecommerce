package com.chs.controller;

import com.chs.model.VendorModule;
import com.chs.service.VendorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;


@RestController
@CrossOrigin("*")
@RequestMapping("/vendor")
public class VendorController {
    @Autowired
    private VendorService vendorService;

    //Adding the product details with image
    @PostMapping("/addproduct")
    public ResponseEntity<?> addData(
            @Valid @ModelAttribute VendorModule vendorModule,
            @RequestParam("imageFile") MultipartFile imageFile) {

        VendorModule savedVendorModule = vendorService.addProduct(vendorModule, imageFile);

        if (savedVendorModule != null) {
            return ResponseEntity.ok().body(savedVendorModule);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
        }
    }


    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateData(@RequestBody VendorModule vendorModule,@PathVariable String id){
        vendorModule.setProductId(id);
        return ResponseEntity.ok().body(this.vendorService.updateProduct(vendorModule));
    }


    //setting the availability status of the products
    @PutMapping("/{id}/{availability}")
    public ResponseEntity<String> updateAvailabilityStatus(
            @PathVariable("availability") String id,
            @RequestParam String availabilityStatus
    ) {
        try {
            vendorService.updateAvailabilityStatus(id, availabilityStatus);
            return ResponseEntity.ok("Availability status updated successfully");
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/getData")
    public ResponseEntity<List<VendorModule>> getAllData() {
        List<VendorModule> products = this.vendorService.getProducts();

        return ResponseEntity.ok().body(products);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        return ResponseEntity.ok().body(this.vendorService.getDataById(id));
    }
    @GetMapping("/outOfStock")
    public ResponseEntity<Map<String, Object>> getOutOfStockProducts() {
        List<VendorModule> outOfStockProducts = vendorService.outOffStock();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "List of Out-of-Stock Products");
        response.put("products", outOfStockProducts);

        return ResponseEntity.ok(response);
    }



    @GetMapping("/img/{imageId}")
    public ResponseEntity<Resource> getImage(@PathVariable String imageId) {
        try {
            InputStream imageStream = vendorService.getImageStream(imageId);
            if (imageStream != null) {
                // Determine the content type based on the image's format (e.g., JPEG, PNG)
                MediaType mediaType = MediaType.IMAGE_JPEG; // Change to the appropriate type

                // Set the content type header
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(mediaType);
                // Create a Resource representing the image stream
                InputStreamResource resource = new InputStreamResource(imageStream);
                // Return the image with the appropriate headers
                return ResponseEntity.ok()
                        .headers(headers)
                        .contentType(mediaType)
                        .body((Resource) resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}

