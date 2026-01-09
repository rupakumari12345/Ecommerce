package com.chs.service;

import com.chs.model.VendorModule;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface VendorService {

    VendorModule addProduct(VendorModule vendorModule, MultipartFile imageFile);

    VendorModule updateProduct(VendorModule vendorModule);
    void updateAvailabilityStatus(String productId, String availabilityStatus);
    List<VendorModule> getProducts();

    InputStream getImageStream(String imageId) throws IOException;

    List<VendorModule> outOffStock();
    VendorModule getDataById(String id);

}
