package it.corso.service;

import java.util.List;

import it.corso.model.Operazione;

public interface OperazioneService {
	Operazione saveOperazione(Operazione operazione);
	Operazione getOperazioneById(Integer id);
	List<Operazione> getAllOperazioni();
	boolean deleteOperazione(Integer id);
	double calcolaSaldo();
	

}
