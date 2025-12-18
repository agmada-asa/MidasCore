package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {
    @Autowired
    UserRepository userRepository;

    @GetMapping("/balance")
    public Balance getBalance(@RequestParam("userId") long id) {
        UserRecord userRecord = userRepository.findById(id).orElse(null);

        // check if the user exists based on the id
        if (userRecord != null) {
            return new Balance(userRecord.getBalance()); // return their balance if so
        }else {
            return new Balance(0); // if not return 0
        }
    }
}
