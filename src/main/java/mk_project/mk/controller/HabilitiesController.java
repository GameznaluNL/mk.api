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

import mk_project.mk.entity.Hablities;
import mk_project.mk.Iservice.IHabilitiesService;

@RestController
@RequestMapping("/api/habilities")
@CrossOrigin(origins = "*")
public class HabilitiesController {
	@Autowired
	private IHabilitiesService hService;
	
	@GetMapping
	public List<Hablities> getAllHabilities() {
		return hService.findAllHabilities();
	}
	
	@GetMapping("/{id}")
	public Optional<Hablities> getHabilitiesById(@PathVariable Long id) {
		return hService.findHabilitieById(id);
	}
	
	@PostMapping
	public Hablities createHabilitie(@RequestBody Hablities hb) {
		return hService.saveHabilitie(hb);
	}
	
	@PostMapping("/{id}/delete")
	public void deleteHabilitie(@PathVariable Long id) {
		hService.deleteHabilitie(id);
	}
	
	@PostMapping("/delete")
	public void deleteHabilitie(@RequestBody Hablities hb) {
		hService.deleteHabilitie(hb);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllHabilities() {
		hService.deleteAllHabilities();
	}
}
