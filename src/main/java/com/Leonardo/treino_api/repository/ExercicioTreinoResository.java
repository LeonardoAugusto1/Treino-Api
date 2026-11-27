package com.Leonardo.treino_api.repository;

import com.Leonardo.treino_api.model.ExercicioTreino;
import com.Leonardo.treino_api.model.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExercicioTreinoResository extends JpaRepository <ExercicioTreino, Long> {
}
