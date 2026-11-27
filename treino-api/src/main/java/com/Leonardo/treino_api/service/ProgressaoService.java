package com.Leonardo.treino_api.service;

import com.Leonardo.treino_api.model.ExercicioTreino;
import org.springframework.stereotype.Service;

@Service
public class ProgressaoService {

    private  static final double PERCENTUAL_AUMENTO = 0.05; // 5% de aumento no usages

    public double sugerirProximaCarga(ExercicioTreino ultimoRegistro, int reoeticoesAlvo){
        boolean atingiuMeta = ultimoRegistro.getRepeticoes() >= reoeticoesAlvo;

        if (!atingiuMeta) {
            return ultimoRegistro.getCargaKg(); //retorna a mesma carga se nao atingiu a meta
        }
        double novaCarga = ultimoRegistro.getCargaKg() * (1 + PERCENTUAL_AUMENTO);
        return  arrendondarParaMultiplode(novaCarga,0.25);
    }

    private double arrendondarParaMultiplode(double valor , double multiplo) {
        return Math.round(valor * multiplo) / multiplo;
    }
}
