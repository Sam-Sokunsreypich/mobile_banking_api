package kh.edu.cstad.mobile_banking.service.impl;

import kh.edu.cstad.mobile_banking.domain.Media;
import kh.edu.cstad.mobile_banking.dto.MediaResponse;
import kh.edu.cstad.mobile_banking.repository.MediaRepository;
import kh.edu.cstad.mobile_banking.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    @Value("${media.server-path}")
    private String serverPath;

    @Value("${media.base-uri}")
    private String baseUri;

    private final MediaRepository mediaRepository;
    @Override
    public MediaResponse upload(MultipartFile file) {
        String name = UUID.randomUUID().toString();

        int lastIndexOf = Objects.requireNonNull(file.getOriginalFilename())
                .lastIndexOf(".");

        String extension = file.getOriginalFilename();

        Path path = Paths.get(serverPath + String.format("%s.%s",name,extension));

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Media upload failed");
        }

        Media media = new Media();
        media.setName(name);
        media.setExtension(extension);
        media.setMimeTypeFile(file.getContentType());
        media.setIsDeleted(false);

        media = mediaRepository.save(media);

        return MediaResponse.builder()
                .name(media.getName())
                .mineTypeFile(media.getMimeTypeFile())
                .size(file.getSize())
                .uri(baseUri + String.format("%s.%s",name,extension))
                .build();
    }

    @Override
    public List<MediaResponse> uploadMultiple(List<MultipartFile> files) {
        return files.stream()
                .map(this::upload)
                .collect(Collectors.toList());
    }

    @Override
    public ResponseEntity<Resource> downloadMediaByName(String name, String ext) {
        Path filePath = Paths.get(serverPath + name + "." + ext);

        if (!Files.exists(filePath)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found");
        }

        try {
            Resource resource = new UrlResource(filePath.toUri());

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM) // Force download
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + name + "." + ext + "\"")
                    .body(resource);

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Download failed");
        }
    }

    @Override
    public void deleteMediaByName(String name, String ext) {
        Path filePath = Paths.get(serverPath + name + "." + ext);

        if (!Files.exists(filePath)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found");
        }

        try {
            Files.delete(filePath);
        }catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Delete failed");
        }



    }
}
