package com.tierraconnect.platform.products.interfaces.rest.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductsController {

    @GetMapping("/api/v1/products/mock")
    public List<Map<String, Object>> getMockProducts() {
        return List.of(
                Map.of(
                        "id", 1,
                        "name", "Papa Canchan",
                        "producer", "Agrícola Santa Rosa",
                        "location", "Ayacucho",
                        "quantityKg", 1200,
                        "pricePerKg", 1.80
                ),
                Map.of(
                        "id", 2,
                        "name", "Arándanos",
                        "producer", "Fundo Valle Azul",
                        "location", "La Libertad",
                        "quantityKg", 350,
                        "pricePerKg", 8.50
                ),
                Map.of(
                        "id", 3,
                        "name", "Café Especial",
                        "producer", "Cooperativa Q'osqo",
                        "location", "Cusco",
                        "quantityKg", 80,
                        "pricePerKg", 12.00
                )
        );
    }
}