package com.strategy.cargo.dto;

import java.util.Objects;

public class CargoRequest {
    public String origin;
    public String destination;
    public double weight;
    public int width;
    public int height;
    public int depth;

    public CargoRequest(int depth, int height, int width, double weight, String destination, String origin) {
        this.depth = depth;
        this.height = height;
        this.width = width;
        this.weight = weight;
        this.destination = destination;
        this.origin = origin;
    }

    public CargoRequest() {

    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CargoRequest that = (CargoRequest) o;
        return Double.compare(weight, that.weight) == 0 && width == that.width && height == that.height && depth == that.depth && Objects.equals(origin, that.origin) && Objects.equals(destination, that.destination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(origin, destination, weight, width, height, depth);
    }
}
