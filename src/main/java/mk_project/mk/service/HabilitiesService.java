package mk_project.mk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mk_project.mk.Iservice.IHabilitiesService;
import mk_project.mk.entity.Hablities;
import mk_project.mk.repository.HabiitiesRepository;


@Service
public class HabilitiesService implements IHabilitiesService{
	
	@Autowired
	private HabiitiesRepository hRepository;
	
	@Override
	public List<Hablities> findAllHabilities() {
		return hRepository.findAll();
	}
	@Override
	public Hablities saveHabilitie(Hablities hb) {
		return hRepository.save(hb);
	}
	@Override
	public Optional<Hablities> findHabilitieById(Long id) {
		return hRepository.findById(id);
	}
	@Override
	public void deleteHabilitie(Long id) {
		hRepository.deleteById(id);
	}
	
	@Override
	public void deleteHabilitie(Hablities hb) {
		hRepository.delete(hb);
	};
	
	@Override
	public void deleteAllHabilities() {
		hRepository.deleteAll();
	}

}
