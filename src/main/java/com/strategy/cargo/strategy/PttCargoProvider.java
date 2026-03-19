package com.strategy.cargo.strategy;

import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.interfaces.CargoProvider;
import org.springframework.stereotype.Component;

@Component
public class PttCargoProvider implements CargoProvider {
    @Override
    public double calculatePrice(CargoRequest request) {
        double basePrice = 15.0;
        double weightCharge = request.weight * 2.5;
        int volume = request.width * request.height * request.depth;
        double volumeCharge = volume > 10000 ? ((double) volume / 10000) * 5.0 : 0;
        return basePrice + weightCharge + volumeCharge;
    }

    @Override
    public String getProviderName() {
        return "PTT";
    }

    @Override
    public String getEstimatedDelivery() {
        return "2-3 gün";
    }
}
