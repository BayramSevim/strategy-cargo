package com.strategy.cargo.strategy;

import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.interfaces.CargoProvider;
import org.springframework.stereotype.Component;

@Component
public class ArasCargoProvider implements CargoProvider {
    @Override
    public double calculatePrice(CargoRequest request) {
        double basePrice = 12.0;
        double weightCharge = request.weight * 3.0;
        int volume = request.width * request.height * request.depth;
        double volumeCharge = volume > 8000 ? ((double) volume / 8000) * 6.0 : 0;
        return basePrice + weightCharge + volumeCharge;
    }

    @Override
    public String getProviderName() {
        return "ARAS";
    }

    @Override
    public String getEstimatedDelivery() {
        return "1-2 gün";
    }
}
