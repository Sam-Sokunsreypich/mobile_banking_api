package kh.edu.cstad.mobile_banking.controller;

import jakarta.servlet.http.HttpServletResponse;
import kh.edu.cstad.mobile_banking.dto.MediaResponse;
import kh.edu.cstad.mobile_banking.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medias")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    public MediaResponse upload(@RequestPart MultipartFile file) {
        return mediaService.upload(file);
    }

    @PostMapping("/multiples")
    public List<MediaResponse> uploadMultiple(@RequestPart List<MultipartFile> files) {
        return mediaService.uploadMultiple(files);
    }

    @GetMapping("/download")
    public ResponseEntity<Resource> downloadMediaByName(@RequestParam String name, @RequestParam String ext) {
        return mediaService.downloadMediaByName(name,ext);
    }

    @DeleteMapping("/delete")
    public void deleteMediaByName(@RequestParam String name , @RequestParam String ext) {
        mediaService.deleteMediaByName(name,ext);
    }
}
