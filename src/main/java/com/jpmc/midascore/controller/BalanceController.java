package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class BalanceController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/balance")
    public Balance getBalance(@RequestParam(value = "userid", required = false) Long userId) {
        if (userId == null) {
            // If no userid is provided, return a default balance or all balances
            return new Balance(0.0f);
        }
        Optional<UserRecord> user = userRepository.findById(userId);
        float amount = (user.isPresent()) ? user.get().getBalance() : 0.0f;
        return new Balance(amount);
    }
}
