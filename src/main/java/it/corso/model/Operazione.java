package it.corso.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "operazioni")
public class Operazione {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotNull(message = "La data è obbligatoria")
	private LocalDate data;
	
	@NotNull(message = "La descrizione è obbligatoria")
	@Pattern(regexp = "[a-zA-Z0-9àèìòù\\s'.]{1,255}", message = "Descrizione troppo lunga o con caratteri non ammessi")
	private String descrizione;
	
	@NotNull(message = "L'importo è obbligatorio")
	@Positive(message = "L'importo deve essere positivo")
	private Double importo;
	
	@NotNull(message = "L'indicazione ENTRATA o USCITA è obbligatoria")
	@Enumerated(EnumType.STRING)
	private Tipo tipo;

	@Override
	public String toString() {
		return String.format("Operazione{id=%d, data=%s, descrizione=%s, importo=%.2f, tipo=%s}",
				data, tipo, descrizione, importo);
	}
	
	
	
	

}
