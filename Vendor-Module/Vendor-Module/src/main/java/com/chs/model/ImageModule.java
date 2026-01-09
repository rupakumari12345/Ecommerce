package com.chs.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class ImageModule {
    @Id
    private String imageId;
    private String filename;
}
