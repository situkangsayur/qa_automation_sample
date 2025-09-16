package com.carbon.carbonbackend.registerservice;

import java.util.List;
import java.util.Optional;

import com.carbon.carbonbackend.model.Register;

public interface RegisterService {
    List<Register> getAllRegisters();
    Optional<Register> getRegisterById(String id);
    Register createRegister(Register register);
    Register registerUser(Register register); // New method for registration logic
    Register updateRegister(String id, Register register);
    void deleteRegister(String id);
}