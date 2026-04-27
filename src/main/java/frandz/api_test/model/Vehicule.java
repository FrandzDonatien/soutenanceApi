package frandz.api_test.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.Instant;

@Entity
@Table(name = "vehicules")
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @NotBlank
    @Size(max = 100)
    private String modele;

    @NotBlank
    @Size(max = 20)
    @Column(unique = true)
    private String immatriculation;

    @Size(max = 100)
    private String vin;

    @Min(1886)
    @Max(2100)
    private Integer anneeFabrication;

    @Size(max = 50)
    private String couleur;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TypeCarburant carburant;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Transmission transmission;

    @Min(0)
    private Long kilometrage;

    @DecimalMin("0.0")
    private Double prixJourLocation;

    @DecimalMin("0.0")
    private Double prixVente;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private StatutVehicule statut;



    private Instant createdAt;
    private Instant updatedAt;


    public Vehicule() {}



    @PrePersist
    protected void onCreate() {
        createdAt = updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public @NotBlank @Size(max = 100) String getModele() {
        return modele;
    }

    public void setModele(@NotBlank @Size(max = 100) String modele) {
        this.modele = modele;
    }

    public @NotBlank @Size(max = 20) String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(@NotBlank @Size(max = 20) String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public @Size(max = 100) String getVin() {
        return vin;
    }

    public void setVin(@Size(max = 100) String vin) {
        this.vin = vin;
    }

    public @Min(1886) @Max(2100) Integer getAnneeFabrication() {
        return anneeFabrication;
    }

    public void setAnneeFabrication(@Min(1886) @Max(2100) Integer anneeFabrication) {
        this.anneeFabrication = anneeFabrication;
    }

    public @Size(max = 50) String getCouleur() {
        return couleur;
    }

    public void setCouleur(@Size(max = 50) String couleur) {
        this.couleur = couleur;
    }

    public TypeCarburant getCarburant() {
        return carburant;
    }

    public void setCarburant(TypeCarburant carburant) {
        this.carburant = carburant;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public void setTransmission(Transmission transmission) {
        this.transmission = transmission;
    }

    public @Min(0) Long getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(@Min(0) Long kilometrage) {
        this.kilometrage = kilometrage;
    }

    public @DecimalMin("0.0") Double getPrixJourLocation() {
        return prixJourLocation;
    }

    public void setPrixJourLocation(@DecimalMin("0.0") Double prixJourLocation) {
        this.prixJourLocation = prixJourLocation;
    }

    public @DecimalMin("0.0") Double getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(@DecimalMin("0.0") Double prixVente) {
        this.prixVente = prixVente;
    }

    public StatutVehicule getStatut() {
        return statut;
    }

    public void setStatut(StatutVehicule statut) {
        this.statut = statut;
    }
}
