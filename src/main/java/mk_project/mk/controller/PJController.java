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

import mk_project.mk.entity.PJ;
import mk_project.mk.Iservice.IPJService;

@RestController
@RequestMapping("/api/characters")
@CrossOrigin(origins = "*")
public class PJController {
	@Autowired
	private IPJService pService;
	
	@GetMapping
	public List<PJ> getAllCharacters() {
		return pService.findAllCharacters();
	}
	
	@GetMapping("/{id}")
	public Optional<PJ> getCharacterByID(@PathVariable Long id) {
		return pService.findCharecterById(id);
	}
	
	@PostMapping
	public PJ createPJ(@RequestBody PJ pj) {
		return pService.saveCharacter(pj);
	}
	
	@PostMapping("/{id}/delete")
	public void deleteCharacter(@PathVariable Long id) {
		pService.deleteCharacter(id);
	}
	
	@PostMapping("/delete")
	public void deleteCharacter(@RequestBody PJ pj) {
		pService.deleteCharacter(pj);
	}
	
	@PostMapping("/delete/all")
	public void deleteAllCharacters() {
		pService.deleteAllCharacters();
	}
}
