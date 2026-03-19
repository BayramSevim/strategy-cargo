package com.strategy.cargo.strategy;

import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.interfaces.CargoProvider;
import org.springframework.stereotype.Component;

@Component
public class MngCargoProvider implements CargoProvider {
    @Override
    public double calculatePrice(CargoRequest request) {
        double basePrice = 18.0;
        double weightCharge = request.weight * 2.0;
        int volume = request.width * request.height * request.depth;
        double volumeCharge = volume > 12000 ? ((double) volume / 12000) * 4.0 : 0;
        return basePrice + weightCharge + volumeCharge;
    }

    @Override
    public String getProviderName() {
        return "MNG";
    }

    @Override
    public String getEstimatedDelivery() {
        return "1-2 gün";
    }
}
