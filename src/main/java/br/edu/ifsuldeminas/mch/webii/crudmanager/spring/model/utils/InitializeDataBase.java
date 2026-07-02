package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.ActionArea;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.ExtensionProject;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ActionAreaRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ExtensionProjectRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;

@Component
public class InitializeDataBase implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AdrressRepository adrressRepository;
	
	@Autowired
	private ActionAreaRepository actionAreaRepository;
	
	@Autowired
	private ExtensionProjectRepository projectRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		// ---------------------------------------------------------
		// Inicialização dos Dados de Endereços e Usuários
		// ---------------------------------------------------------
		Address aEmerson = new Address();
		aEmerson.setPlace("Rua emerson");
		aEmerson.setNumber("10");
		aEmerson.setZipCode("130000");
		adrressRepository.save(aEmerson);
		
		Address aLuiza = new Address();
		aLuiza.setPlace("Rua luiza");
		aLuiza.setNumber("11");
		aLuiza.setZipCode("131000");
		adrressRepository.save(aLuiza);
		
		Address aAna = new Address();
		aAna.setPlace("Rua ana");
		aAna.setNumber("12");
		aAna.setZipCode("132000");
		adrressRepository.save(aAna);
		
		adrressRepository.flush();
				
		User emerson = new User();
		emerson.setName("Emerson Carvalho");
		emerson.setGender("M");
		emerson.setEmail("emerson@mail.com");
		emerson.setAddress(aEmerson);
		
		User luiza = new User();
		luiza.setName("Luiza Carvalho");
		luiza.setGender("F");
		luiza.setEmail("lu@mail.com");
		luiza.setAddress(aLuiza);
		
		User ana = new User();
		ana.setName("Ana Carvalho");
		ana.setGender("F");
		ana.setEmail("ana@mail.com");
		ana.setAddress(aAna);
		
		userRepository.save(emerson);
		userRepository.save(luiza);
		userRepository.save(ana);
		
		// ---------------------------------------------------------
		// Inicialização Independente de Áreas de Ação Temática
		// ---------------------------------------------------------
		ActionArea areaSocial = new ActionArea();
		areaSocial.setName("Inovação Social e Microcrédito");
		areaSocial.setCode("EXT-001");
		areaSocial.setDescription("Foco em capacitação, capital e comunidade para autonomia financeira.");
		actionAreaRepository.save(areaSocial);
		
		ActionArea areaTecnologia = new ActionArea();
		areaTecnologia.setName("Inclusão Digital e Tecnologia");
		areaTecnologia.setCode("EXT-002");
		areaTecnologia.setDescription("Desenvolvimento de software e letramento digital para a comunidade.");
		actionAreaRepository.save(areaTecnologia);
		
		ActionArea areaEducacao = new ActionArea();
		areaEducacao.setName("Educação e Cultura");
		areaEducacao.setCode("EXT-003");
		areaEducacao.setDescription("Projetos de reforço escolar e resgate de tradições folclóricas locais.");
		actionAreaRepository.save(areaEducacao);

		// Consolida as áreas no banco para poderem ser usadas nos projetos
		actionAreaRepository.flush();
		
		// ---------------------------------------------------------
		// Inicialização dos Projetos de Extensão
		// ---------------------------------------------------------
		ExtensionProject projetoEnedina = new ExtensionProject();
		projetoEnedina.setTitle("Projeto Enedina - Empreendedorismo e Inclusão");
		projetoEnedina.setCoordinator("Profa. Luana");
		projetoEnedina.setTargetAudience("Mulheres empreendedoras em busca de capacitação");
		// Vincula à área 1
		projetoEnedina.setActionArea(areaSocial);
		projectRepository.save(projetoEnedina);
		
		ExtensionProject projetoInclusao = new ExtensionProject();
		projetoInclusao.setTitle("Oficinas de Lógica e Sistemas Web");
		projetoInclusao.setCoordinator("Prof. Carlos");
		projetoInclusao.setTargetAudience("Jovens de escolas públicas da região");
		// Vincula à área 2
		projetoInclusao.setActionArea(areaTecnologia);
		projectRepository.save(projetoInclusao);
	}
}