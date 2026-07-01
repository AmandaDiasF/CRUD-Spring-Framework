package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import org.hibernate.validator.constraints.Length;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity(name = "areas_acao")
public class ActionArea {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "O nome da área de ação não pode ser vazio.")
	private String name;

	@NotBlank(message = "A descrição não pode ser vazia.")
	@Length(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
	private String description;

	@NotBlank(message = "O código identificador não pode ser vazio.")
	@Length(max = 10, message = "O código deve ter no máximo 10 caracteres.")
	private String code;

	public ActionArea() {}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}
}