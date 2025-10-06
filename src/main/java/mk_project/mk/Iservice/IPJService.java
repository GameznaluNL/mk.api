package mk_project.mk.Iservice;

import java.util.List;
import java.util.Optional;

import mk_project.mk.entity.PJ;

public interface IPJService {
	
	public List<PJ> findAllCharacters();
	public PJ saveCharacter(PJ pj);
	public Optional<PJ> findCharecterById(Long id);
	public void deleteCharacter(Long id);
	public void deleteCharacter(PJ pj);
	public void deleteAllCharacters();
}
