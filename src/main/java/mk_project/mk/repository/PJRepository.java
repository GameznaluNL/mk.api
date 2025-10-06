package mk_project.mk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mk_project.mk.entity.PJ;


public interface PJRepository extends JpaRepository<PJ, Long>{
	
}
