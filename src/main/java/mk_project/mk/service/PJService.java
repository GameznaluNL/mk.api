package mk_project.mk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mk_project.mk.Iservice.IPJService;
import mk_project.mk.entity.PJ;
import mk_project.mk.repository.PJRepository;

@Service
public class PJService implements IPJService{
	
	@Autowired
	private PJRepository pRepository;
	
	@Override
	public List<PJ> findAllCharacters() {
		return pRepository.findAll();
	}
	@Override
	public PJ saveCharacter(PJ pj) {
		return pRepository.save(pj);
	}
	@Override
	public Optional<PJ> findCharecterById(Long id) {
		return pRepository.findById(id);
	}
	
	@Override
	public void deleteCharacter(Long id) {
		pRepository.deleteById(id);
	}
	
	@Override
	public void deleteCharacter(PJ pj) {
		pRepository.delete(pj);
	};
	
	@Override
	public void deleteAllCharacters() {
		pRepository.deleteAll();
	}
}
