package mk_project.mk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mk_project.mk.Iservice.IAldeaService;
import mk_project.mk.entity.Aldea;
import mk_project.mk.repository.AldeaRepository;

@Service
public class AldeaService implements IAldeaService{
	
	@Autowired
	private AldeaRepository aRepository;
	
	@Override
	public List<Aldea> findAllAldea() {
		return aRepository.findAll();
	}
	@Override
	public Aldea saveAldea(Aldea aldea) {
		return aRepository.save(aldea);
	}
	@Override
	public Optional<Aldea> findAldeaById(Long id) {
		return aRepository.findById(id);
	}
	@Override
	public void deleteAldea(Long id) {
		aRepository.deleteById(id);
	}
	
	@Override
	public void deleteAldea(Aldea aldea) {
		aRepository.delete(aldea);
	};
	
	@Override
	public void deleteAllAldeas() {
		aRepository.deleteAll();
	}

}
