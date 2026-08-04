package com.peruch.producer_service.controller;

import com.peruch.producer_service.service.ProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/producer")
public class Controller {

    private final ProducerService producerService;

    @PostMapping
    public ResponseEntity<String> produce(@RequestBody String message){
        producerService.produce(message);
        return ResponseEntity.ok().body("Sending message");
    }
}
