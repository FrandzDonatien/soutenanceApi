package frandz.api_test.service;

import frandz.api_test.exception.BrandAlreadyExistsException;
import frandz.api_test.model.Brand;
import frandz.api_test.repository.BrandRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BrandService {

    @Autowired
    private final BrandRepository brandRepository;

    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    public Optional<Brand> getBrandById(Long id) {
        return brandRepository.findById(id);
    }

    public Brand createBrand(Brand brand) {
        if (brandRepository.existsByName(brand.getName())) {
            throw new BrandAlreadyExistsException("Brand name already exists.");
        }
        return brandRepository.save(brand);
    }

    public Brand updateBrand(Long id, Brand updatedBrand) {
        return brandRepository.findById(id)
                .map(existingBrand -> {
                    existingBrand.setName(updatedBrand.getName());
                    existingBrand.setDescription(updatedBrand.getDescription());
                    return brandRepository.save(existingBrand);
                })
                .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
    }

    public void deleteBrand(Long id) {
        if (!brandRepository.existsById(id)) {
            throw new IllegalArgumentException("Brand not found");
        }
        brandRepository.deleteById(id);
    }
}
