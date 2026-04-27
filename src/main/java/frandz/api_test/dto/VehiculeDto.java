package frandz.api_test.dto;

import jakarta.validation.constraints.NotNull;

public record VehiculeDto(
        Long id,
        @NotNull
        Long brandId,
        BrandDto brand,
        String modele,
        Integer annee,
        String couleur,
        String vin,
        Long kilometrage,
        String statut,
        Double prix,
        Double prixJourLocation,
        String carburant,
        String transmission,
        String immatriculation

) {
}
