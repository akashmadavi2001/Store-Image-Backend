package com.website.product.Service;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.website.product.Entity.ProDto;
import com.website.product.Entity.ProEntity;
import com.website.product.Repository.ProRepo;

@Service
public class ProServ {

    @Autowired
    private ProRepo proRepo;

    public List<ProEntity> showList() {
        return proRepo.findAll();
    }

    public ProEntity showData(Long id) {
        return proRepo.findById(id).get();
    }

    public ProEntity saveData(ProDto proDto) {

        ProEntity proEntity = new ProEntity();

        MultipartFile imgFile = proDto.getImgfile();
        Date createAt = new Date();
        String storagefileimg = createAt.getTime() + "_" + imgFile.getOriginalFilename();

        try {
            String fileLocation = "public/image/";
            Path filePath = Paths.get(fileLocation);

            if (!Files.exists(filePath)) {
                Files.createDirectories(filePath);
            }

            try (InputStream inputStream = imgFile.getInputStream()) {
                Files.copy(inputStream, Paths.get(fileLocation + storagefileimg), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        proEntity.setImgfile(storagefileimg);
        proEntity.setName(proDto.getName());
        proEntity.setPrice(proDto.getPrice());
        proEntity.setText(proDto.getText());
        return proRepo.save(proEntity);
    }

    public ProEntity updateData(ProDto proDto, Long id) {

        ProEntity proEntity = proRepo.findById(id).get();

        String fileLocation = "public/image/";
        Path oldfilePath = Paths.get(fileLocation + proEntity.getImgfile());

        try {
            if (Files.exists(oldfilePath)) {
                Files.delete(oldfilePath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        MultipartFile imgFile = proDto.getImgfile();
        Date createAt = new Date();
        String storagefileimg = createAt.getTime() + "_" + imgFile.getOriginalFilename();

        try (InputStream inputStream = imgFile.getInputStream()) {
            Files.copy(inputStream, Paths.get(fileLocation + storagefileimg), StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            e.printStackTrace();
        }

        proEntity.setImgfile(storagefileimg);
        proEntity.setName(proDto.getName());
        proEntity.setPrice(proDto.getPrice());
        proEntity.setText(proDto.getText());
        return proRepo.save(proEntity);
    }

    public void deleteData(Long id) {

        ProEntity proEntity = proRepo.findById(id).get();

        String fileLocation = "public/image/";
        Path oldfilePath = Paths.get(fileLocation + proEntity.getImgfile());

        try {
            if (Files.exists(oldfilePath)) {
                Files.delete(oldfilePath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        proRepo.deleteById(id);
    }
}
