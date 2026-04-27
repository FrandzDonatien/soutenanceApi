package frandz.api_test.controller.userController;


import frandz.api_test.exception.BrandAlreadyExistsException;
import frandz.api_test.model.Brand;
import frandz.api_test.responses.HttpResponseModel;
import frandz.api_test.responses.MessageResponse;
import frandz.api_test.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/dynamic/brands")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class BrandController {

    private final BrandService brandService;

    @GetMapping
    public ResponseEntity<?> getAllBrands()
    {
        HttpResponseModel<List<Brand>> response = new HttpResponseModel<>(
                HttpStatus.OK.value(),
                "get Brand List",
                brandService.getAllBrands()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @GetMapping("/{id}")
    public ResponseEntity<HttpResponseModel<Brand>> getBrandById(@PathVariable Long id) {
        Optional<Brand> optionalBrand = brandService.getBrandById(id);

        if (optionalBrand.isPresent()) {
            HttpResponseModel<Brand> response = new HttpResponseModel<>(
                    HttpStatus.OK.value(),
                    "Brand retrieved successfully",
                    optionalBrand.get()
            );
            return ResponseEntity.ok(response);
        } else {
            HttpResponseModel<Brand> response = new HttpResponseModel<>(
                    HttpStatus.NOT_FOUND.value(),
                    "Brand not found",
                    null
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<?> createBrand(@RequestBody Brand brand){
        HttpResponseModel<Brand> response = new HttpResponseModel<>(
                HttpStatus.ACCEPTED.value(),
                "created brand",
                brandService.createBrand(brand)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBrand(@PathVariable Long id, @RequestBody Brand brand) {
        HttpResponseModel<Brand> response = new HttpResponseModel<>(
                HttpStatus.ACCEPTED.value(),
                "Brand Updated",
                brandService.updateBrand(id,brand)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrand(@PathVariable Long id) {
        try {
            brandService.deleteBrand(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
