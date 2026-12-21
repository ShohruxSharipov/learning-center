package uz.pdp.teacher.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class FileStorageService {

    private final String folder = "D:/Java/Modul_8/learning-center/files";

    public String save(MultipartFile file) {

        File dir = new File(folder);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        String originalFilename = file.getOriginalFilename();

        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));

        String newName = UUID.randomUUID() + extension;

        try {
            file.transferTo(new File(dir, newName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return newName;
    }

    public File getFile(String name) {
        return new File(folder, name);
    }

}
