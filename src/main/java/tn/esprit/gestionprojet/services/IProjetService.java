package tn.esprit.gestionprojet.services;


import tn.esprit.gestionprojet.entities.Equipe;
import tn.esprit.gestionprojet.entities.Projet;

import java.util.List;

public interface IProjetService {

    Projet addOrUpdateProjet(Projet projet);
    void deleteProjet(long id);
    List<Projet> findAllProject();
    Projet findProjectById(long id);
    Projet assignProjetDetailToProject(long projetId, long idProjetDetail);//Examen
    Equipe assignProjetToEquipe(long projetId, long idEquipe);
    public Equipe assignProjetsToEquipe(List<Long> projetId,  long idEquipe);
    Projet addProjetAndAssignProjetDetail(Projet projet, long idProjetDetail);



}
