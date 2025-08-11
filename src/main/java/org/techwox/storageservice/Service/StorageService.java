package org.techwox.storageservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.techwox.storageservice.Entity.ImageData;
import org.techwox.storageservice.Repository.StorageRepo;
import org.techwox.storageservice.util.ImageUtil;

import java.io.IOException;
import java.util.Optional;

@Service
public class StorageService {

    @Autowired
    private StorageRepo repo;


    public  String uploadImage(MultipartFile file) throws IOException {
       ImageData imageData = repo.save(ImageData.builder().name(file.getOriginalFilename())
                .type(file.getContentType()).imageData(ImageUtil.compressImage(file.getBytes())).build());

       if (imageData!=null){
           return "file uploaded successfully:"+file.getOriginalFilename();
       }
       return null;
    }

    public  byte[] downloadImage(String fileName){
        Optional<ImageData> dbImage = repo.findByName(fileName);
        byte[] images = ImageUtil.decompressImage(dbImage.get().getImageData());
        return images;
    }
}
