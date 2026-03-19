package com.strategy.cargo.UnitTest;

import com.strategy.cargo.dto.BestPriceResponse;
import com.strategy.cargo.dto.CargoRequest;
import com.strategy.cargo.exception.PricingException;
import com.strategy.cargo.factory.CargoProviderFactory;
import com.strategy.cargo.interfaces.CargoProvider;
import com.strategy.cargo.service.CargoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CargoTest {

    @Mock
    private CargoProviderFactory factory;

    @Mock
    private CargoProvider provider1;

    @Mock
    private CargoProvider provider2;

    @InjectMocks
    private CargoService cargoService;

    @Test
    void shouldReturnBestPrice() throws PricingException {

        CargoRequest request = new CargoRequest();

        when(provider1.getProviderName()).thenReturn("PTT");
        when(provider1.calculatePrice(request)).thenReturn(100.0);
        when(provider1.getEstimatedDelivery()).thenReturn("2-3 gün");

        when(provider2.getProviderName()).thenReturn("ARAS");
        when(provider2.calculatePrice(request)).thenReturn(80.0);
        when(provider2.getEstimatedDelivery()).thenReturn("1-2 gün");

        Map<String, CargoProvider> providers = Map.of(
                "PTT", provider1,
                "ARAS", provider2
        );

        when(factory.getAllProviders()).thenReturn(providers);

        BestPriceResponse response = cargoService.bestCalculatePrice(request);

        assertEquals("ARAS", response.getBestProvider());
        assertEquals(80.0, response.getBestPrice());
    }
}