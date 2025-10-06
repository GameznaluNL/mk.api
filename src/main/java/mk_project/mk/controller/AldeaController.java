package mk_project.mk.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mk_project.mk.entity.Aldea;
import mk_project.mk.Iservice.IAldeaService;

@RestController
@RequestMapping("/api/aldeas")
@CrossOrigin(origins = "*")
public class AldeaController {
	@Autowired
	private IAldeaService aService;
	
	@GetMapping
	public List<Aldea> getAllAldeas() {
		return aService.findAllAldea();
	}
	
	@GetMapping("/{id}")
	public Optional<Aldea> getAldeaById(@PathVariable Long id) {
		return aService.findAldeaById(id);
	}
	
	@PostMapping
	public Aldea createHabilitie(@RequestBody Aldea aldea) {
		return aService.saveAldea(aldea);
	}
	
	@PostMapping("/{id}/delete")
	public void deleteAldea(@PathVariable Long id) {
		aService.deleteAldea(id);
	}
	
	@PostMapping("/delete")
	public void deleteAldea(@RequestBody Aldea aldea) {
		aService.deleteAldea(aldea);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllAldeas() {
		aService.deleteAllAldeas();
	}
}
