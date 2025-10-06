package mk_project.mk.Iservice;

import java.util.List;
import java.util.Optional;

import mk_project.mk.entity.Hablities;

public interface IHabilitiesService {
	
	public List<Hablities> findAllHabilities();
	public Hablities saveHabilitie(Hablities habilities);
	public Optional<Hablities> findHabilitieById(Long id);
	public void deleteHabilitie (Long id);
	public void deleteHabilitie (Hablities hb);
	public void deleteAllHabilities();
}