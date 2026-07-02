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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.ActionArea;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ActionAreaRepository;
import jakarta.validation.Valid;

@Controller
public class ActionAreaController {

    @Autowired
    private ActionAreaRepository actionAreaRepository;

    @GetMapping("/areas")
    public String listAreas(Model model) {
        List<ActionArea> areas = actionAreaRepository.findAll();
        model.addAttribute("areas", areas);
        return "areas";
    }

    @GetMapping("/areas/form")
    public String areaForm(@ModelAttribute("area") ActionArea area) {
        return "area_form";
    }

    @PostMapping("/areas/save")
    public String areaSave(@ModelAttribute("area") @Valid ActionArea area, 
                           BindingResult errors, 
                           RedirectAttributes redirectAttributes) {
        
        if (errors.hasErrors()) {
            return "area_form";
        }
        
        boolean isAlteracao = area.getId() != null;
        actionAreaRepository.save(area);

        if (isAlteracao) {
            redirectAttributes.addFlashAttribute("mensagem", "Área de Ação alterada com sucesso!");
        } else {
            redirectAttributes.addFlashAttribute("mensagem", "Área de Ação salva com sucesso!");
        }

        return "redirect:/areas";
    }

    @GetMapping("/areas/{id}")
    public String areaUpdate(@PathVariable("id") Integer id, Model model) {
        Optional<ActionArea> areaOpt = actionAreaRepository.findById(id);
        ActionArea area = null;
        if (areaOpt.isPresent()) {
            area = areaOpt.get();
        }
        model.addAttribute("area", area);
        return "area_form";
    }

    @PostMapping("/areas/delete/{id}")
    public String areaDelete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            Optional<ActionArea> areaOpt = actionAreaRepository.findById(id);
            if (areaOpt.isPresent()) {
                actionAreaRepository.delete(areaOpt.get());
                redirectAttributes.addFlashAttribute("mensagem", "Área de Ação excluída com sucesso!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não é possível excluir uma Área de Ação vinculada a um projeto.");
        }
        return "redirect:/areas";
    }
}