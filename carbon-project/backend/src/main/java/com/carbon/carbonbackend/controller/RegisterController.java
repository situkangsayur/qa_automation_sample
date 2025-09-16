package com.carbon.carbonbackend.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carbon.carbonbackend.model.Register;
import com.carbon.carbonbackend.registerservice.RegisterService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/registers")
public class RegisterController {

    @GetMapping("/health")
    public String healthCheck() {
        return "Backend is healthy!";
    }

    @Autowired
    private RegisterService registerService;

    @GetMapping
    public List<Register> getAllRegisters() {
        return registerService.getAllRegisters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Register> getRegisterById(@PathVariable String id) {
        Optional<Register> register = registerService.getRegisterById(id);
        return register.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Register> createRegister(@RequestBody Register register) {
        Register savedRegister = registerService.createRegister(register);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRegister);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Register> updateRegister(@PathVariable String id, @RequestBody Register register) {
        Register updatedRegister = registerService.updateRegister(id, register);
        if (updatedRegister != null) {
            return ResponseEntity.ok(updatedRegister);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteRegister(@PathVariable String id) {
        try {
            registerService.deleteRegister(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}