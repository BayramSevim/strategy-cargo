package com.strategy.cargo.dto;

import java.util.Objects;

public class CargoResponse {
    public String provider;
    public double price;
    public String estimatedDelivery;

    public CargoResponse(String provider, double price, String estimatedDelivery) {
        this.provider = provider;
        this.price = price;
        this.estimatedDelivery = estimatedDelivery;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(String estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CargoResponse that = (CargoResponse) o;
        return Double.compare(price, that.price) == 0 && Objects.equals(provider, that.provider) && Objects.equals(estimatedDelivery, that.estimatedDelivery);
    }

    @Override
    public int hashCode() {
        return Objects.hash(provider, price, estimatedDelivery);
    }
}
