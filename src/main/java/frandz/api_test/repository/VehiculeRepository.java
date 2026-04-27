package frandz.api_test.repository;

import frandz.api_test.model.StatutVehicule;
import frandz.api_test.model.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    //List<Vehicule> findByMarqueIgnoreCase(String marque);
    //List<Vehicule> findByStatut(StatutVehicule statutVehicule);
}
