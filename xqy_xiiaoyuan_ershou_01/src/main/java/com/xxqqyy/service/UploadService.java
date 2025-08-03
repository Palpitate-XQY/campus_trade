package com.xxqqyy.service;

import com.xxqqyy.common.ApiResponse;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
    ApiResponse uploadImg(MultipartFile img);
}