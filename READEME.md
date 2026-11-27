## Treino API

API REST em Java + Spring Boot para gestão de treinos, com sugestão automática de progressão de carga baseada no desempenho do aluno.

### Destaque técnico

O endpoint `/exercicios/{id}/progressao` aplica uma regra de negócio real: compara o desempenho do último treino com a meta de repetições e sugere a próxima carga, arredondada para múltiplos de 0.25kg.

### Como rodar localmente

Git clone https://github.com/LeonardoAugusto1/Treino-Api.git

./mvnw spring-boot:run