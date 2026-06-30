package com.app.filemanipulation.controller;

import com.app.filemanipulation.service.IFileManipulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileManipulationController {

    @Autowired
    private IFileManipulationService fileManipulationService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam MultipartFile multipartFile){
        String uploadFileUrl = fileManipulationService.uploadFile(multipartFile);
        return new ResponseEntity<>(uploadFileUrl, HttpStatus.OK);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<String> downloadFile(@PathVariable String fileName){
        String downloadFileUrl = fileManipulationService.downloadFile(fileName);
        return new ResponseEntity<>(downloadFileUrl,HttpStatus.OK);
    }
}
