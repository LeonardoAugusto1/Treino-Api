package com.Leonardo.treino_api.repository;

import com.Leonardo.treino_api.model.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Repository
public interface TreinoRepositoty extends JpaRepository<Treino, Long> {

    List<Treino> findByAlunoId(Long alunoId);
}
