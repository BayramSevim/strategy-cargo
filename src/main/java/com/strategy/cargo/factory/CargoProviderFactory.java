package com.strategy.cargo.factory;

import com.strategy.cargo.interfaces.CargoProvider;
import com.strategy.cargo.strategy.ArasCargoProvider;
import com.strategy.cargo.strategy.MngCargoProvider;
import com.strategy.cargo.strategy.PttCargoProvider;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CargoProviderFactory {
    private final Map<String, CargoProvider> providers;

    public CargoProviderFactory(PttCargoProvider ptt,
                                ArasCargoProvider aras,
                                MngCargoProvider mng){
        this.providers = new HashMap<>();
        providers.put("PTT",ptt);
        providers.put("ARAS",aras);
        providers.put("MNG",mng);
    }

    public Map<String,CargoProvider> getAllProviders(){
        return providers;
    }
}
