package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.Repositories;

import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities.PreInscriptionDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPreInscriptionRepository extends JpaRepository<PreInscriptionDao, String> {
}
