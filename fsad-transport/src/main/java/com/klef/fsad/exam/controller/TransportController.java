package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    @PostMapping("/add")
    public ResponseEntity<?> addTransport(@RequestBody Transport transport) {
        try {
            Transport saved = transportService.addTransport(transport);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return new ResponseEntity<>("Failed to add transport: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTransport(@PathVariable("id") String transportId) {
        try {
            String message = transportService.deleteTransport(transportId);
            if (message.contains("not found")) {
                return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Failed to delete transport: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllTransports() {
        try {
            List<Transport> list = transportService.getAllTransports();
            if (list.isEmpty()) {
                return new ResponseEntity<>("No transport records found.", HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Failed to retrieve transports: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTransportById(@PathVariable("id") String transportId) {
        try {
            Transport transport = transportService.getTransportById(transportId);
            if (transport == null) {
                return new ResponseEntity<>("Transport with ID '" + transportId + "' not found.", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(transport, HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Failed to retrieve transport: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
