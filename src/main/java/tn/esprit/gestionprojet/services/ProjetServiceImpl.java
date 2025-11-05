package tn.esprit.gestionprojet.services;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestionprojet.entities.DetailProjet;
import tn.esprit.gestionprojet.entities.Equipe;
import tn.esprit.gestionprojet.entities.Projet;
import tn.esprit.gestionprojet.repositories.DetailProjetRepository;
import tn.esprit.gestionprojet.repositories.EquipeRepository;
import tn.esprit.gestionprojet.repositories.ProjetRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

  final ProjetRepository projetRepository;


    @Override
    public Projet addOrUpdateProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public void deleteProjet(long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public List<Projet> findAllProject() {
        return projetRepository.findAll();
    }

    @Override
    public Projet findProjectById(long id) {
        return
                projetRepository.findById(id).get();
    }
final DetailProjetRepository detailProjetRepository;



    //Examen
    @Override
    public Projet assignProjetDetailToProject(long projetId, long idProjetDetail) {
        Projet projet = projetRepository.findById(projetId).get();
        DetailProjet projetdetail = detailProjetRepository.findById(idProjetDetail).get();
        projet.setDetailProjet(projetdetail);
        return projetRepository.save(projet);
    }

final EquipeRepository equipeRepository;
    //*---* ManyToMany
    @Override
    public Equipe assignProjetToEquipe(long projetId, long idEquipe) {
        Projet projet = projetRepository.findById(projetId).get();
        Equipe equipe = equipeRepository.findById(idEquipe).get();
        equipe.getProjets().add(projet); //insertion dans une table associative
        return equipeRepository.save(equipe);
    }

    @Override
    public Equipe assignProjetsToEquipe(List<Long> projetId,  long idEquipe) {
        List <Projet> projet = projetRepository.findAllById(projetId);
        Equipe equipe = equipeRepository.findById(idEquipe).get();
        equipe.getProjets().addAll(projet); //insertion dans une table associative
        return equipeRepository.save(equipe);
    }

    @Override
    public Projet addProjetAndAssignProjetDetail(Projet projet, long idProjetDetail) {
        DetailProjet projetdetail = detailProjetRepository.findById(idProjetDetail).get();
        projet.setDetailProjet(projetdetail);
        return projetRepository.save(projet);
    }


}


