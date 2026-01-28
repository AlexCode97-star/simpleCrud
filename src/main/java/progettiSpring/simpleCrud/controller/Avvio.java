package progettiSpring.simpleCrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import progettiSpring.simpleCrud.model.Utente;
import progettiSpring.simpleCrud.repository.IRepoUtente;
//@controller: gestiamo richieste in un'architettura 3-tiers(monolite)
//@RestController gestiamo richiesta in una architettura n-tiers (microservizi)
@RestController

public class Avvio {
	@Autowired
	IRepoUtente iru;
	
	@GetMapping("/saluto")
	public String saluto() {
		return "Ciao";
	}
	@GetMapping("/saluto2")
	public String saluto(@RequestParam String parte1,String parte2) {
		return parte1+" "+parte2;

	}
	@GetMapping("/upsert")
	public String upsert(Utente utente) {
		iru.save(utente);
		return "inserimento avvenuto con successo";
	}
	@GetMapping("/readAll")
	public List<Utente> readAll() {
		return iru.findAll();
	}
	@GetMapping("/readOne")
	public Optional<Utente>readOne(@RequestParam int id){
		return iru.findById(id);
	//public Utente readOne(@RequestParam int id) {
	//	return iru.findById(id); questo è modificando la classe irepoutente
	}
	@GetMapping("/remove")
	public String remove(@RequestParam int id) {
		iru.deleteById(id);
		return "rimozione avvenuta con successo";
	}
}
