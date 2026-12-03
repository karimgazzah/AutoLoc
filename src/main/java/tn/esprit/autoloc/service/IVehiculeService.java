package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule assignAgence (Long idVehicule, Long idAgence);


    Vehicule assignEquipement (Long idVehicule, Long idEquipement);


    void unassignEquipement (Long idVehicule, Long idEquipement);

    Vehicule addVehiculeAndAssignAgence (Vehicule vehicule, Long idAgence);
}
