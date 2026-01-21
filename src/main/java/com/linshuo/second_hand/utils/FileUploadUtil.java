package com.linshuo.second_hand.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Component
public class FileUploadUtil {

    @Value("${file.upload.path:uploads/images}")
    private String uploadPath;

    @Value("${file.upload.url-prefix:/uploads/images}")
    private String urlPrefix;

    public Map<String, Object> uploadImages(MultipartFile[] files) throws IOException {
        List<Map<String, String>> imageList = new ArrayList<>();
        Path uploadDir = Paths.get(System.getProperty("user.dir"), uploadPath);
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        for (MultipartFile file : files) {
            if (file.isEmpty() || !isImage(file)) continue;

            String filename = UUID.randomUUID().toString() + getExtension(file);
            Files.write(uploadDir.resolve(filename), file.getBytes());

            Map<String, String> imageInfo = new HashMap<>();
            imageInfo.put("url", urlPrefix + "/" + filename);
            imageInfo.put("filename", filename);
            imageList.add(imageInfo);
        }

        if (imageList.isEmpty()) {
            throw new IllegalArgumentException("没有成功上传任何图片");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("images", imageList);
        result.put("count", imageList.size());
        return result;
    }

    private boolean isImage(MultipartFile file) {
        String contentType = file.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }

    private String getExtension(MultipartFile file) {
        String filename = file.getOriginalFilename();
        return filename != null && filename.contains(".")
                ? filename.substring(filename.lastIndexOf("."))
                : ".jpg";
    }
}

