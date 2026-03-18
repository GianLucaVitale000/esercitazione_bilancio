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
	
	@NotNull(message = "Date is required")
	private LocalDate data;
	
	@NotNull(message = "Description is required")
	@Pattern(regexp = "[a-zA-Z0-9àèìòù\\s'.]{1,255}", message = "Description too long or contains invalid characters")
	private String descrizione;
	
	@NotNull(message = "Amount is required")
	@Positive(message = "Amount must be positive")
	private Double importo;
	
	@NotNull(message = "Income or Expense indication is required")
	@Enumerated(EnumType.STRING)
	private Tipo tipo;

	@Override
	public String toString() {
		return String.format("Operazione{id=%d, data=%s, descrizione=%s, importo=%.2f, tipo=%s}",
				data, tipo, descrizione, importo);
	}
	
	
	
	

}
