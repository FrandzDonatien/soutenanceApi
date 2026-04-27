package frandz.api_test.controller.userController;


import frandz.api_test.dto.VehiculeDto;
import frandz.api_test.model.Brand;
import frandz.api_test.responses.HttpResponseModel;
import frandz.api_test.service.VehiculeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dynamic/vehicules")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    // CREATE
    @PostMapping
    public ResponseEntity<HttpResponseModel<VehiculeDto>> createVehicule(@Valid @RequestBody VehiculeDto dto) {
        HttpResponseModel<VehiculeDto> response = new HttpResponseModel<>(
                HttpStatus.ACCEPTED.value(),
                "created vehicule",
                vehiculeService.createVehicule(dto)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity< HttpResponseModel<List<VehiculeDto>>> getVehicules(){
        HttpResponseModel<List<VehiculeDto>> response = new HttpResponseModel<>(
                HttpStatus.OK.value(),
                "get Brand List",
                vehiculeService.getAllVehicules()
        );
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    // READ - par ID
    @GetMapping("/{id}")
    public ResponseEntity<HttpResponseModel<VehiculeDto>> getVehiculeById(@PathVariable Long id) {
        HttpResponseModel<VehiculeDto> response = new HttpResponseModel<>(
                HttpStatus.OK.value(),
                "get Brand List",
                vehiculeService.getVehiculeById(id)
        );
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @PutMapping
    public ResponseEntity<HttpResponseModel<VehiculeDto>> updateVehicule(@PathVariable Long id, @Valid @RequestBody VehiculeDto dto){
        HttpResponseModel<VehiculeDto> response = new HttpResponseModel<>(
                HttpStatus.OK.value(),
                "vehicule updated",
                vehiculeService.updateVehicule(id,dto)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }
}
