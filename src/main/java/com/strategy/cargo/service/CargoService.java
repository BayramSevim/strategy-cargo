package com.strategy.cargo.service;

import com.strategy.cargo.dto.BestPriceResponse;
import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.dto.CargoResponse;
import com.strategy.cargo.exception.PricingException;
import com.strategy.cargo.factory.CargoProviderFactory;
import com.strategy.cargo.interfaces.CargoProvider;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class CargoService {

    private final CargoProviderFactory factory;

    public CargoService(CargoProviderFactory factory) {
        this.factory = factory;
    }

    public BestPriceResponse bestCalculatePrice(CargoRequest request) throws PricingException {
        Map<String, CargoProvider> providers = factory.getAllProviders();

         List<CargoResponse> prices = providers.values().stream()
                 .map(cargoProvider -> new CargoResponse(
                                 cargoProvider.getProviderName(),
                                 cargoProvider.calculatePrice(request),
                                 cargoProvider.getEstimatedDelivery()
                         )
                 ).toList();

        CargoResponse best = prices.stream()
                .min(Comparator.comparingDouble(CargoResponse::getPrice))
                .orElseThrow(() -> new PricingException("No providers available"));

        return new BestPriceResponse(
                best.getProvider(),
                best.getPrice(),
                best.getEstimatedDelivery(),
                prices
        );
    }
}
