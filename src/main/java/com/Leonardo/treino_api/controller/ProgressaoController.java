package com.Leonardo.treino_api.controller;

import com.Leonardo.treino_api.model.ExercicioTreino;
import com.Leonardo.treino_api.service.ProgressaoService;
import com.Leonardo.treino_api.service.TreinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/exercicios/{exerciciosTreinoId}/progressao")
public class ProgressaoController {
    private final ProgressaoService progressaoService;
    private final TreinoService treinoService;

    @Autowired
    public ProgressaoController(ProgressaoService progressaoService, TreinoService treinoService) {
        this.progressaoService = progressaoService;
        this.treinoService = treinoService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> sugerirProgressao(
            @PathVariable Long exerciciosTreinoId,
            @RequestParam int repeticoesAlvo) {
        ExercicioTreino ultimoRegistro = treinoService.bucarExercicio(exerciciosTreinoId);
        double cargaSugerida = progressaoService.sugerirProximaCarga(ultimoRegistro, repeticoesAlvo);
        return ResponseEntity.ok(Map.of(
                "exercicio", ultimoRegistro.getNomeExercicio(),
                "cargaAnterior", ultimoRegistro.getCargaKg(),
                "cargaSugerida", cargaSugerida
        ));
    }
}
