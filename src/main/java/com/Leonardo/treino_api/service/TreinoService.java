package com.Leonardo.treino_api.service;

import com.Leonardo.treino_api.model.Aluno;
import com.Leonardo.treino_api.model.ExercicioTreino;
import com.Leonardo.treino_api.model.Treino;
import com.Leonardo.treino_api.repository.ExercicioTreinoResository;
import com.Leonardo.treino_api.repository.TreinoRepositoty;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreinoService {
    private final TreinoRepositoty treinoRepository;
    private final ExercicioTreinoResository exercicioTreinoResository;
    private final AlunoService alunoService;

    public TreinoService(TreinoRepositoty treinoRepository, ExercicioTreinoResository exercicioTreinoResository, AlunoService alunoService) {
        this.treinoRepository = treinoRepository;
        this.exercicioTreinoResository = exercicioTreinoResository;
        this.alunoService = alunoService;
    }

    public Treino registrar(Long alunoId, Treino treino) {
        Aluno aluno = alunoService.buscarporId(alunoId);
        treino.setAluno(aluno);

        for (ExercicioTreino exercicioTreino : treino.getExercicioTreinos()) {
            exercicioTreino.setTreino(treino);
        }
        return treinoRepository.save(treino);
    }

    public List<Treino> listarpPorAluno(Long  alunoId){
        return treinoRepository.findByAlunoId(alunoId);
    }

    public ExercicioTreino bucarExercicio (Long exercicoTreinoId){
        return  exercicioTreinoResository.findById(exercicoTreinoId)
                .orElseThrow(() -> new RuntimeException("Exercicio não encontrado com o ID: " + exercicoTreinoId));
    }
}
