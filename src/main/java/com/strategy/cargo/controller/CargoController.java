package com.strategy.cargo.controller;

import com.strategy.cargo.dto.BestPriceResponse;
import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.exception.PricingException;
import com.strategy.cargo.service.CargoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cargo")
public class CargoController {

    private final CargoService cargoService;

    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<BestPriceResponse> calculatePrice(@RequestBody CargoRequest request) throws PricingException {
          return new ResponseEntity<>(cargoService.bestCalculatePrice(request), HttpStatus.OK);
    }
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
