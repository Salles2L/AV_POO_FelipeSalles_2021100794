# Sistema de Gestão de Chamados Técnicos

Este projeto consiste na modernização e refatoração completa de um sistema corporativo de controle de chamados utilizando o paradigma de **Programação Orientada a Objetos (POO)** em Java.

## 🛠️ Arquitetura e Organização do Projeto
O sistema foi dividido em pacotes modulares para garantir uma separação limpa de responsabilidades:
* `main`: Ponto de entrada da aplicação e menu interativo.
* `model`: Classes de domínio contendo a modelagem das entidades (Usuario, Tecnico, Solicitante, Chamado).
* `service`: Camada responsável pela lógica de negócios e gerenciamento das coleções.
* `util`: Componentes utilitários, como o sistema automatizado de logs.

## 🚀 Pilares de POO Implementados
* **Encapsulamento:** Atributos privados (`private`) com acessos controlados via getters e setters.
* **Herança:** Utilização de uma superclasse abstrata (`Usuario`) estendida pelas subclasses `Tecnico` e `Solicitante`.
* **Polimorfismo:** Sobrescrita de métodos (`@Override`) avaliada em tempo de execução pela JVM.
* **Robustez:** Tratamento de erros estruturado com blocos `try-catch`.
