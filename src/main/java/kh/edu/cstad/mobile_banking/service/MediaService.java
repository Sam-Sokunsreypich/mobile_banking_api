package kh.edu.cstad.mobile_banking.service;

import kh.edu.cstad.mobile_banking.dto.MediaResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {
    MediaResponse upload(MultipartFile file);
    List<MediaResponse> uploadMultiple(List<MultipartFile> files);
    ResponseEntity<Resource> downloadMediaByName(String name, String ext);
    void deleteMediaByName(String name, String ext);
}
