package com.abhay.atm_interface;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/atm")
@CrossOrigin
public class AtmController {

    private final AtmService atmService;

    public AtmController(AtmService atmService) {
        this.atmService = atmService;
    }

    @GetMapping("/history")
    public List<String> history() {
        return atmService.getHistory();
    }

    @GetMapping("/balance")
    public Map<String, Double> balance() {
        return Map.of("balance", atmService.getBalance());
    }

    @PostMapping("/withdraw")
    public Map<String, String> withdraw(
            @RequestBody Map<String, Double> request) {

        return Map.of("message",
                atmService.withdraw(request.get("amount")));
    }

    @PostMapping("/deposit")
    public Map<String, String> deposit(
            @RequestBody Map<String, Double> request) {

        return Map.of("message",
                atmService.deposit(request.get("amount")));
    }

    @PostMapping("/transfer")
    public Map<String, String> transfer(
            @RequestBody Map<String, Object> request) {

        String account = (String) request.get("account");
        double amount = ((Number) request.get("amount")).doubleValue();

        return Map.of("message",
                atmService.transfer(account, amount));
    }

    @PostMapping("/quit")
    public Map<String, String> quit() {
        return Map.of("message", atmService.quit());
    }
}