package com.hireai.recuiter.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hireai.recuiter.model.Resume;
import com.hireai.recuiter.repository.ResumeRepository;


@Service
public class ResumeService {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private ResumeRepository resumeRepository;

//    public Resume uploadResume(MultipartFile file, UserDTO candidate) throws IOException {
//        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
//        Path path = Paths.get(UPLOAD_DIR + filename);
//        Files.createDirectories(path.getParent());
//        Files.write(path, file.getBytes());
//
//        Resume resume = new Resume();
//        resume.setCandidate(candidate);
//        resume.setFileUrl(path.toString());
//        resume.setParsedText(extractText(file));
//        return resumeRepository.save(resume);
//    }

    private String extractText(MultipartFile file) throws IOException {
        // Simple text extraction for .txt/pdf/docx – improve with Apache Tika
        return new String(file.getBytes(), StandardCharsets.UTF_8);
    }
}

