package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import org.hibernate.validator.constraints.Length;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@Entity(name = "projetos")
public class ExtensionProject {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "O título do projeto não pode ser vazio.")
	private String title;

	@NotBlank(message = "O nome do coordenador não pode ser vazio.")
	private String coordinator;

	@NotBlank(message = "O público-alvo não pode ser vazio.")
	private String targetAudience;

	@OneToOne(optional = false)
	@Valid
	private ActionArea actionArea;

	public ExtensionProject() {}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCoordinator() {
		return coordinator;
	}

	public void setCoordinator(String coordinator) {
		this.coordinator = coordinator;
	}

	public String getTargetAudience() {
		return targetAudience;
	}

	public void setTargetAudience(String targetAudience) {
		this.targetAudience = targetAudience;
	}

	public ActionArea getActionArea() {
		return actionArea;
	}

	public void setActionArea(ActionArea actionArea) {
		this.actionArea = actionArea;
	}
}