package progettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import progettiSpring.simpleCrud.model.Utente;

@Repository
public interface IRepoUtente extends JpaRepository<Utente, Integer> {
	//save(T t)
	//findAll()
	//findById(int id)
	
	//public Utente findById(int id); se voglio specificare la ricerca e togliere optional
	
	//deleteById(int id)
	//existsById(int id)
	
}
