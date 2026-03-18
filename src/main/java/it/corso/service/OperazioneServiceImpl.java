package it.corso.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.corso.model.Operazione;
import it.corso.model.Tipo;
import it.corso.repository.OperazioneRepository;

@Service
public class OperazioneServiceImpl implements OperazioneService {
	
	@Autowired
	private OperazioneRepository operazioneRepository;
	
	// 1) salva un'operazione (crea o aggiorna)
	@Override
	public Operazione saveOperazione(Operazione operazione) {
		return operazioneRepository.save(operazione);
	}

	// 2) recupera un'operazione per id
	@Override
	public Operazione getOperazioneById(Integer id) {
		return operazioneRepository.findById(id).orElse(null);
	}

	// 3) recupera tutte le operazioni
	@Override
	public List<Operazione> getAllOperazioni() {
		return operazioneRepository.findAllByOrderByDataDesc();
	}

	// 4) elimina un'operazione per id
	@Override
	public boolean deleteOperazione(Integer id) {
		operazioneRepository.deleteById(id);
		return true;

	}

	// 5) calcola il saldo totale (entrate - uscite)
	@Override
	public double calcolaSaldo() {
		List<Operazione> operazioni = getAllOperazioni();
		double saldo = 0.0;
		for(Operazione op : operazioni) {
			if(op.getTipo() == Tipo.ENTRATA) {
				saldo += op.getImporto();
			} else if(op.getTipo() == Tipo.USCITA) {
				saldo -= op.getImporto();
			}
		}
		return saldo;
	}
	
	

}
