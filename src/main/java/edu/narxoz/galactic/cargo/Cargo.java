package edu.narxoz.galactic.cargo;

public record Cargo(double weightKg, String description) {
    public Cargo {
        if (weightKg <= 0) throw new IllegalArgumentException();
    }
}
