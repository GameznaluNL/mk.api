package mk_project.mk.Iservice;

import java.util.List;
import java.util.Optional;

import mk_project.mk.entity.Aldea;

public interface IAldeaService {
	
	public List<Aldea> findAllAldea();
	public Aldea saveAldea(Aldea aldea);
	public Optional<Aldea> findAldeaById(Long id);
	public void deleteAldea (Long id);
	public void deleteAldea (Aldea aldea);
	public void deleteAllAldeas();
}
