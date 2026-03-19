package com.strategy.cargo.dto;

import java.util.List;
import java.util.Objects;

public class BestPriceResponse {
    private String bestProvider;
    private double bestPrice;
    private String estimatedDelivery;
    private List<CargoResponse> allPrices;

    public BestPriceResponse(String bestProvider, double bestPrice, String estimatedDelivery, List<CargoResponse> allPrices) {
        this.bestProvider = bestProvider;
        this.bestPrice = bestPrice;
        this.estimatedDelivery = estimatedDelivery;
        this.allPrices = allPrices;
    }

    public String getBestProvider() {
        return bestProvider;
    }

    public void setBestProvider(String bestProvider) {
        this.bestProvider = bestProvider;
    }

    public double getBestPrice() {
        return bestPrice;
    }

    public void setBestPrice(double bestPrice) {
        this.bestPrice = bestPrice;
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(String estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public List<CargoResponse> getAllPrices() {
        return allPrices;
    }

    public void setAllPrices(List<CargoResponse> allPrices) {
        this.allPrices = allPrices;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BestPriceResponse that = (BestPriceResponse) o;
        return Double.compare(bestPrice, that.bestPrice) == 0 && Objects.equals(bestProvider, that.bestProvider) && Objects.equals(estimatedDelivery, that.estimatedDelivery) && Objects.equals(allPrices, that.allPrices);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bestProvider, bestPrice, estimatedDelivery, allPrices);
    }
}
