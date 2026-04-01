# Sistema de Cadastro de Estudantes — Java Fundamentos

Projeto final do curso **"Java Fundamentos + Orientação a Objetos"** da plataforma [DestinoDev](https://destinodev.com).

## Descrição

Sistema de gerenciamento de estudantes desenvolvido em Java puro (sem frameworks), aplicando todos os pilares da Orientação a Objetos:

- **Encapsulamento**: atributos privados com getters/setters validados
- **Herança e Polimorfismo**: repositório genérico reutilizável
- **Abstração**: interface `Repositorio<T>` para desacoplar persistência
- **Tratamento de Exceções**: `EstudanteException` customizada

## Funcionalidades

- Cadastrar estudante com matrícula gerada automaticamente
- Listar todos os estudantes
- Buscar estudante por matrícula
- Atualizar nome e email
- Remover estudante
- Relatório da turma com média geral e taxa de aprovação

## Pré-requisitos

- Java 21+ (JDK instalado)
- Nenhuma dependência externa necessária

## Como Executar

```bash
# 1. Clonar o repositório
git clone https://github.com/seu-usuario/java-fundamentos-orientacao-objetos.git
cd java-fundamentos-orientacao-objetos

# 2. Compilar
javac -d out src/main/java/com/destinodev/estudantes/**/*.java src/main/java/com/destinodev/estudantes/*.java

# 3. Executar
java -cp out com.destinodev.estudantes.Main
```

Ou, de forma simples compilando todos de uma vez:

```bash
find src/main/java -name "*.java" | xargs javac -d out
java -cp out com.destinodev.estudantes.Main
```

## Estrutura do Projeto

```
src/
└── main/java/com/destinodev/estudantes/
    ├── Main.java                      ← Ponto de entrada
    ├── model/
    │   └── Estudante.java             ← Entidade principal
    ├── exception/
    │   └── EstudanteException.java    ← Exceção customizada
    ├── repository/
    │   ├── Repositorio.java           ← Interface genérica
    │   └── RepositorioEstudantes.java ← Implementação em memória
    └── ui/
        └── Menu.java                  ← Interface do usuário (console)
```

## Exemplo de Uso

```
=== SISTEMA DE ESTUDANTES ===
1. Cadastrar | 2. Listar | 3. Buscar
4. Atualizar | 5. Remover | 6. Relatório | 0. Sair
Escolha: 1

Nome: Ana Silva
Email: ana@email.com
Quantidade de notas: 3
Nota 1: 8.5
Nota 2: 9.0
Nota 3: 7.5
Cadastrado com matrícula: EST-0001
```

## Tecnologias

- **Java 21** — linguagem principal
- **Java Collections Framework** — `LinkedHashMap` para armazenamento
- **Optional API** — para buscas seguras sem NullPointerException
- **Stream API** — para cálculos do relatório

## Autor

Desenvolvido como projeto final do curso Java Fundamentos + Orientação a Objetos — DestinoDev
