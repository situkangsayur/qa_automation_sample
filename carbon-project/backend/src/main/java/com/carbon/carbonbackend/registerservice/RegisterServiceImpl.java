package com.carbon.carbonbackend.registerservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.carbon.carbonbackend.model.Register;
import com.carbon.carbonbackend.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private RegisterRepository registerRepository;

    @Override
    public List<Register> getAllRegisters() {
        return registerRepository.findAll();
    }

    @Override
    public Optional<Register> getRegisterById(String id) {
        return registerRepository.findById(id);
    }

    @Override
    public Register createRegister(Register register) {
        return registerRepository.save(register);
    }

    @Override
    public Register registerUser(Register register) {
        // Basic validation
        if (register.getName() == null || register.getName().trim().isEmpty()) {
            return null; // Empty username
        }
        if (register.getEmail() == null || register.getEmail().trim().isEmpty()) {
            return null; // Empty email
        }
        // Simple email format validation
        if (!register.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return null; // Invalid email format
        }
        if (register.getPassword() == null || register.getPassword().isEmpty()) {
            return null; // Empty password
        }
        if (register.getPassword().length() < 6) { // Assuming a minimum password length of 6
            return null; // Password too short
        }

        if (registerRepository.findByEmail(register.getEmail()) != null) {
            return null; // User with this email already exists
        }
        return registerRepository.save(register);
    }

    @Override
    public Register updateRegister(String id, Register register) {
        Optional<Register> existingRegister = registerRepository.findById(id);
        if (existingRegister.isPresent()) {
            Register updatedRegister = existingRegister.get();
            updatedRegister.setName(register.getName());
            updatedRegister.setEmail(register.getEmail());
            updatedRegister.setPassword(register.getPassword());
            return registerRepository.save(updatedRegister);
        } else {
            // Or throw an exception, depending on desired behavior
            return null;
        }
    }

    @Override
    public void deleteRegister(String id) {
        registerRepository.deleteById(id);
    }
}