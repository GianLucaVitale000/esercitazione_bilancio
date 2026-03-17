package it.corso.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.corso.model.Operazione;
import it.corso.service.OperazioneService;

@RestController
@RequestMapping("/api/operation")
public class OperationController {
	
	@Autowired
	private OperazioneService operazioneService;
	
	@GetMapping
	public List<Operazione> getAllOperazioni() {
		return operazioneService.getAllOperazioni();
	}
	
	@GetMapping("/{id}")
	   public ResponseEntity<Operazione> getOperazioneById(@PathVariable Integer id) {
	       Operazione operazione = operazioneService.getOperazioneById(id);
	       if (operazione == null) {
	           return ResponseEntity.notFound().build();
	       }
	        return ResponseEntity.ok(operazione);
	   }
	 
	 @PostMapping("api")
	    public ResponseEntity<Operazione> createOperazione(@RequestBody Operazione operazione) {
	        Operazione saved = operazioneService.saveOperazione(operazione);
	        return ResponseEntity.ok(saved);
	    }
	


	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteOperazione(@PathVariable Integer id) {
	        boolean deleted = operazioneService.deleteOperazione(id);
	        if (!deleted) {
	            return ResponseEntity.notFound().build();
	        }
	        return ResponseEntity.noContent().build();
	    }

}
