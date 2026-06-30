package com.app.filemanipulation.service;

import com.app.filemanipulation.utility.CustomApiResponse;
import org.springframework.web.multipart.MultipartFile;

public interface IFileManipulationService {

    String uploadFile(MultipartFile multipartFile);

    String downloadFile(String fileName);
}
