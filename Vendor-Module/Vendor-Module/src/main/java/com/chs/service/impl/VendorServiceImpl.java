package com.chs.service.impl;

import com.chs.model.ImageModule;
import com.chs.model.VendorModule;
import com.chs.repo.ImageRepository;
import com.chs.repo.VendorRepo;
import com.chs.service.VendorService;
import com.mongodb.client.gridfs.GridFSBucket;
import com.mongodb.client.gridfs.GridFSDownloadStream;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VendorServiceImpl implements VendorService {
    @Autowired
    private VendorRepo vendorRepo;
    @Autowired
    private ImageRepository imageRepository;
    @Autowired
    private GridFsTemplate gridFsTemplate;
    @Autowired
    private GridFSBucket gridFSBucket;

    @Override
    public VendorModule addProduct(VendorModule vendorModule, MultipartFile imageFile) {
        try {
            // Save the image to GridFS and get the imageId
            String imageId = saveImage(imageFile);

            // Set the imageUrl in the VendorModule
            vendorModule.setImageUrl(imageId);

            // Continue with saving the product
            return vendorRepo.save(vendorModule);
        } catch (Exception e) {
            e.printStackTrace();
            // Handle any errors appropriately, e.g., by throwing a custom exception or returning null
            return null;
        }
    }
    private String saveImage(MultipartFile file) throws IOException {
        InputStream inputStream = file.getInputStream();
        String filename = file.getOriginalFilename();

        // Save the image to GridFS
        ObjectId fileId = gridFsTemplate.store(inputStream, filename, file.getContentType());

        // Create an Image object and save its reference to the database
        ImageModule image = new ImageModule();
        image.setFilename(filename);
        image.setImageId(fileId.toString());
        imageRepository.save(image);

        return image.getImageId();
    }

    @Override
    public VendorModule updateProduct(VendorModule vendorModule) {
        Optional<VendorModule> product = this.vendorRepo.findById(vendorModule.getProductId());
        if(product.isPresent()){
            VendorModule productUpdate = product.get();
            productUpdate.setMain_category(vendorModule.getMain_category());
            productUpdate.setSub_category(vendorModule.getSub_category());
            productUpdate.setProduct_name(vendorModule.getProduct_name());
            productUpdate.setPrice(vendorModule.getPrice());
            productUpdate.setQuantity(vendorModule.getQuantity());
            productUpdate.setWarrenty(vendorModule.getWarrenty());
            productUpdate.setDescription(vendorModule.getDescription());
            productUpdate.setSpecification(vendorModule.getSpecification());
            productUpdate.setAvailabilityStatus(vendorModule.getAvailabilityStatus());
            vendorRepo.save(productUpdate);
            return productUpdate;
        }
        else
            throw new IllegalStateException("Record not found with id : " + vendorModule.getProductId());
    }
    public void updateAvailabilityStatus(String productId, String availabilityStatus) {
        VendorModule product = vendorRepo.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));

        product.setAvailabilityStatus(availabilityStatus);
        vendorRepo.save(product);
    }

    @Override
    public List<VendorModule> getProducts() {
        List<VendorModule> products = this.vendorRepo.findAll();
        // Iterate through the products and fetch image streams
        for (VendorModule product : products) {
            try {
                if (product.getImageUrl() != null) {
                    InputStream imageStream = getImageStream(product.getImageUrl());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return products;
    }
    @Override
    public InputStream getImageStream(String imageId) throws IOException {
        ObjectId objectId = new ObjectId(imageId);

        // Open a download stream for the specified image ID
        GridFSDownloadStream downloadStream = gridFSBucket.openDownloadStream(objectId);

        // Return the image stream
        return downloadStream;
    }


    @Override
    public List<VendorModule> outOffStock() {
        List<VendorModule> productModels = vendorRepo.findAll();

        List<VendorModule> outOfStockProduct = productModels.stream()
                .filter(product -> (product.getQuantity())<=20)
                .collect(Collectors.toList());
        return outOfStockProduct;
    }

    @Override
    public VendorModule getDataById(String id) {
        Optional<VendorModule> product = this.vendorRepo.findById(id);
        if(product.isPresent())
            return product.get();
        else
            throw new IllegalStateException("Record not found with id : " + id);
    }


}
