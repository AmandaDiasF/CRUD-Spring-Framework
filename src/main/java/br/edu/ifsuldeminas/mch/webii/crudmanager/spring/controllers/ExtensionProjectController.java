package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.ActionArea;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.ExtensionProject;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ActionAreaRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ExtensionProjectRepository;
import jakarta.validation.Valid;

@Controller
public class ExtensionProjectController {

	@Autowired
	private ExtensionProjectRepository projectRepository;

	@Autowired
	private ActionAreaRepository actionAreaRepository;

	@GetMapping("/projects")
	public String listProjects(Model model) {
		List<ExtensionProject> projects = projectRepository.findAll();
		model.addAttribute("projetos", projects);
		return "projects";
	}

	@GetMapping("/projects/form")
	public String projectForm(@ModelAttribute("project") ExtensionProject project) {
		return "project_form";
	}

	@PostMapping("/projects/save")
	public String projectSave(@ModelAttribute("project") @Valid ExtensionProject project, 
	                          BindingResult errors, 
	                          org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
		
		if (errors.hasErrors()) {
			return "project_form";
		}
		
		// Descobre se é um novo projeto ou uma alteração verificando se o ID já existe
		boolean isAlteracao = project.getId() != null;
		
		actionAreaRepository.save(project.getActionArea());
		actionAreaRepository.flush();
		projectRepository.save(project);

		// Envia a mensagem dinâmica
		if (isAlteracao) {
			redirectAttributes.addFlashAttribute("mensagem", "Projeto alterado com sucesso!");
		} else {
			redirectAttributes.addFlashAttribute("mensagem", "Projeto salvo com sucesso!");
		}

		return "redirect:/projects";
	}
	@GetMapping("/projects/{id}")
	public String projectUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<ExtensionProject> projectOpt = projectRepository.findById(id);
		ExtensionProject project = null;
		if (projectOpt.isPresent()) {
			project = projectOpt.get();
		}
		model.addAttribute("project", project);
		return "project_form";
	}
	@GetMapping("/projects/delete/{id}")
	public String projectDelete(@PathVariable("id") Integer id, 
	                            org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) { // <- Adicionado aqui
		
		Optional<ExtensionProject> projectOpt = projectRepository.findById(id);
		
		if (projectOpt.isPresent()) {
			ActionArea area = projectOpt.get().getActionArea();
			projectRepository.delete(projectOpt.get());
			actionAreaRepository.delete(area);
			
			// Mensagem de feedback ao excluir
			redirectAttributes.addFlashAttribute("mensagem", "Projeto excluído com sucesso!");
		}
		
		return "redirect:/projects";
	}
}