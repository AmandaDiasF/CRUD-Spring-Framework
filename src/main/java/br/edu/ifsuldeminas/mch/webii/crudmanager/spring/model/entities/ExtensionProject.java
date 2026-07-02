package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity(name = "projetos_ext") // Nome de tabela novo para forçar criação limpa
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

	@ManyToOne
	@JoinColumn(name = "action_area_id", nullable = false) // Define coluna explicitamente e remove unicidade
	@NotNull(message = "A área de ação deve ser selecionada.")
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