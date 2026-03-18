package it.corso.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.corso.model.Operazione;
import it.corso.service.OperazioneService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/")
public class BalanceController {
	
	@Autowired
	private OperazioneService operazioneService;
	
	@GetMapping("/operation")
	public String showOperationForm(Model model) {
	    model.addAttribute("operazione", new Operazione());
	    return "operation";
	}
	
	@PostMapping("/operation")
	public String submitOperationForm(
	        @Valid @ModelAttribute("operazione") Operazione operazione,
	        BindingResult bindingResult,
	        Model model) {
	    if (bindingResult.hasErrors()) {
	        return "operation";
	    }
	    operazioneService.saveOperazione(operazione);
	    model.addAttribute("success", "Operation registered successfully!");
	    model.addAttribute("operazione", new Operazione());
	    return "operation";
	}
	
	@GetMapping("/balance")
	public String showBalance(Model model) {
		List<Operazione> operazioni = operazioneService.getAllOperazioni();
		double saldo = operazioneService.calcolaSaldo();
		model.addAttribute("operazioni", operazioni);
		model.addAttribute("saldo", saldo);
		return "balance";
	}
	
	@PostMapping("/delete/{id}")
	public String deleteOperazione(@PathVariable Integer id) {
		operazioneService.deleteOperazione(id);
		return "redirect:/balance";
	}
	
	@GetMapping("/")
	public String redirectToBalance() {
	    return "redirect:/balance";
	}

}
