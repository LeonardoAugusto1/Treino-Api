package com.Leonardo.treino_api.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Treino {
    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private LocalDate data;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExercicioTreino> exercicioTreinos = new ArrayList<>();

    public Treino() {}

    public Treino(Long id, String nome, LocalDate data, Aluno aluno) {
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.aluno = aluno;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public List<ExercicioTreino> getExercicioTreinos() {
        return exercicioTreinos;
    }

    public void setExercicioTreinos(List<ExercicioTreino> exercicioTreinos) {
        this.exercicioTreinos = exercicioTreinos;
    }
}
