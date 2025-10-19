package com.example.TuskProd.controller;

import com.example.TuskProd.dto.UavDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/uav")
public class UAVController {
    private final KafkaTemplate<String, UavDto> kafkaTemplate;

    public UAVController(KafkaTemplate<String, UavDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<Void> sendUAVData(@Valid @RequestBody UavDto uavDto) {
        kafkaTemplate.send("uav-topic", uavDto);
        return ResponseEntity.ok().build();
    }
}

