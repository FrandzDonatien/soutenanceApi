package frandz.api_test.service;

import frandz.api_test.dto.VehiculeDto;
import frandz.api_test.exception.BrandAlreadyExistsException;
import frandz.api_test.mapper.VehiculeMapper;
import frandz.api_test.model.Brand;
import frandz.api_test.model.Vehicule;
import frandz.api_test.repository.BrandRepository;
import frandz.api_test.repository.VehiculeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class VehiculeService {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private final BrandRepository brandRepository;

    // CREATE
    public VehiculeDto createVehicule(VehiculeDto dto) {
        Brand brand = brandRepository.findById(dto.brandId())
                .orElseThrow(() -> new EntityNotFoundException("Marque introuvable avec id=" + dto.brandId()));
        Vehicule vehicule = VehiculeMapper.toEntity(dto, brand);
        vehicule = vehiculeRepository.save(vehicule);
        return VehiculeMapper.toDto(vehicule);
    }

    // READ - liste
    public List<VehiculeDto> getAllVehicules() {
        return vehiculeRepository.findAll().stream()
                .map(VehiculeMapper::toDto)
                .collect(Collectors.toList());
    }

    // READ - par ID
    public VehiculeDto getVehiculeById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable avec id=" + id));
        return VehiculeMapper.toDto(vehicule);
    }

    // UPDATE
    public VehiculeDto updateVehicule(Long id, VehiculeDto dto) {
        Vehicule existing = vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable avec id=" + id));

        Brand brand = brandRepository.findById(dto.brandId())
                .orElseThrow(() -> new EntityNotFoundException("Marque introuvable avec id=" + dto.brandId()));

        Vehicule updated = VehiculeMapper.toEntity(dto, brand);
        updated.setId(existing.getId()); // on conserve l’ID

        updated = vehiculeRepository.save(updated);
        return VehiculeMapper.toDto(updated);
    }

    // DELETE
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException("Véhicule introuvable avec id=" + id);
        }
        vehiculeRepository.deleteById(id);
    }
}
