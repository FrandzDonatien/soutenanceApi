package frandz.api_test.mapper;

import frandz.api_test.dto.BrandDto;
import frandz.api_test.dto.VehiculeDto;
import frandz.api_test.model.*;

public class VehiculeMapper {

    public static VehiculeDto toDto(Vehicule vehicule) {
        if (vehicule == null) return null;
        Brand brand = vehicule.getBrand();
        BrandDto brandDto = null;
        if (brand != null) {
            brandDto = new BrandDto(
                    brand.getId(),
                    brand.getName(),
                    brand.getCountry(),
                    brand.getDescription()
            );
        }

        return new VehiculeDto(
                vehicule.getId(),
                brand != null ? brand.getId() : null,
                brandDto,
                vehicule.getModele(),
                vehicule.getAnneeFabrication(),
                vehicule.getCouleur(),
                vehicule.getVin(),
                vehicule.getKilometrage(),
                vehicule.getStatut() != null ? vehicule.getStatut().name() : null,
                vehicule.getPrixVente(),
                vehicule.getPrixJourLocation(),
                vehicule.getCarburant() != null ? vehicule.getCarburant().name() : null,
                vehicule.getTransmission() != null ? vehicule.getTransmission().name() : null,
                vehicule.getImmatriculation()
        );
    }


    public static Vehicule toEntity(VehiculeDto dto, Brand brand) {
        if (dto == null) return null;

        Vehicule vehicule = new Vehicule();
        vehicule.setId(dto.id());
        vehicule.setBrand(brand);
        vehicule.setModele(dto.modele());
        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setVin(dto.vin());
        vehicule.setAnneeFabrication(dto.annee());
        vehicule.setCouleur(dto.couleur());
        if (dto.carburant() != null) {
            vehicule.setCarburant(TypeCarburant.valueOf(dto.carburant()));
        }
        if (dto.transmission() != null) {
            vehicule.setTransmission(Transmission.valueOf(dto.transmission()));
        }
        vehicule.setKilometrage(dto.kilometrage());
        vehicule.setPrixJourLocation(dto.prixJourLocation());
        vehicule.setPrixVente(dto.prix());
        if (dto.statut() != null) {
            vehicule.setStatut(StatutVehicule.valueOf(dto.statut()));
        }
        return vehicule;
    }
}
