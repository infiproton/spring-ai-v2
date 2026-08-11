package com.infiproton.ai.controller;

import com.infiproton.ai.dto.AudioUploadResponse;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.service.AudioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/audio")
@RequiredArgsConstructor
public class AudioController {
    private final AudioService audioService;

    @PostMapping("/to-text")
    public ResponseEntity<ChatResponse> toText(@RequestParam("file") MultipartFile file) {
        AudioUploadResponse uploadResponse = audioService.store(file);
        String text = audioService.speechToText(uploadResponse.getStoredFilename());
        return ResponseEntity.ok(new ChatResponse("", text));
    }

    @PostMapping("/upload")
    public ResponseEntity<AudioUploadResponse> uploadAudio(
            @RequestParam("file")MultipartFile file) {
        AudioUploadResponse response = audioService.store(file);
        return ResponseEntity.ok(response);
    }
}
