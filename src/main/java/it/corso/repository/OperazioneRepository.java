package it.corso.repository;

import org.springframework.data.repository.CrudRepository;

import it.corso.model.Operazione;

public interface OperazioneRepository extends CrudRepository<Operazione, Integer> {

}
