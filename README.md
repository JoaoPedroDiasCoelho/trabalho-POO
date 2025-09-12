# 🐾 Loja de Pets - Sistema de Adoção

Um sistema simples em Java para gerenciar uma loja de pets, permitindo adicionar animais (cachorros e gatos), listá-los e processá-los para adoção.

## 📋 Sobre o Projeto

Este é um projeto console desenvolvido em Java que simula uma loja de pets chamada "Meu Cantinho Feliz". O sistema permite gerenciar um catálogo básico de animais disponíveis para adoção, focando em simplicidade e funcionalidade essencial.

## ✨ Funcionalidades

- ➕ **Adicionar Animal**: Cadastrar novos cachorros ou gatos na loja
  - Cachorros: nome, idade e raça
  - Gatos: nome, idade e cor
- 📋 **Listar Animais**: Visualizar todos os animais disponíveis na loja
- 🏠 **Adotar Animal**: Processar adoção de um animal pelo ID
- 🎯 **Menu Interativo**: Interface simples via console

## 🛠️ Tecnologias Utilizadas

- **Java** - Linguagem de programação
- **Scanner** - Para entrada de dados via console
- **Tratamento de Exceções** - InputMismatchException e AnimalException customizada

## 📁 Estrutura do Projeto

```
projeto-loja-pets/
│
├── src/Animal/
│   ├── TesteAnimal.java       # Classe principal com menu
│   ├── LojaDePets.java        # Gerenciamento da loja
│   ├── Animal.java            # Classe abstrata base
│   ├── Cachorro.java          # Classe para cachorros
│   ├── Gato.java              # Classe para gatos
│   └── AnimalException.java   # Exceção customizada
│
└── README.md
```

## 🚀 Como Executar

### Pré-requisitos
- Java 8 ou superior instalado
- Terminal ou IDE Java

### Passos
1. **Clone ou baixe o projeto**
   ```bash
   git clone https://github.com/seu-usuario/loja-de-pets.git
   ```

2. **Compile o projeto**
   ```bash
   cd src
   javac Animal/*.java
   ```

3. **Execute a aplicação**
   ```bash
   java Animal.TesteAnimal
   ```

## 🎮 Como Usar

Ao executar o programa, você verá o menu principal:

```
--- Loja de Pets: Meu Cantinho Feliz ---
1. Adicionar novo animal
2. Adotar um animal
3. Listar animais disponíveis
0. Sair
```

### Exemplos de Uso:

**1. Adicionar um Cachorro:**
- Escolha opção 1
- Digite 1 para Cachorro
- Informe nome, idade e raça

**2. Adicionar um Gato:**
- Escolha opção 1  
- Digite 2 para Gato
- Informe nome, idade e cor

**3. Listar Animais:**
- Escolha opção 3
- Verá todos os animais cadastrados com seus IDs

**4. Adotar Animal:**
- Escolha opção 2
- Digite o ID do animal que deseja adotar

## 💻 Exemplo de Execução

```
--- Loja de Pets: Meu Cantinho Feliz ---
1. Adicionar novo animal
2. Adotar um animal  
3. Listar animais disponíveis
0. Sair
Escolha uma opção: 1

--- Adicionar Novo Animal ---
Qual tipo de animal? (1) Cachorro, (2) Gato: 1
Nome: Rex
Idade: 3
Raça do Cachorro: Golden Retriever
Rex' adicionado com sucesso!
```

## 🏗️ Arquitetura Simples

O projeto segue uma estrutura orientada a objetos básica:

- **TesteAnimal**: Classe principal com o menu e lógica de interação
- **LojaDePets**: Gerencia a coleção de animais
- **Animal**: Classe abstrata base (presumivelmente)
- **Cachorro/Gato**: Classes específicas que herdam de Animal
- **AnimalException**: Tratamento de erros customizado

## 🔧 Características Técnicas

- Interface de linha de comando simples
- Tratamento básico de exceções
- Sistema de IDs para identificar animais
- Validação de entrada de dados
- Menu em loop até o usuário escolher sair

## 🤝 Como Contribuir

1. Faça um fork do projeto
2. Crie uma branch para sua alteração
3. Faça suas modificações
4. Teste o funcionamento
5. Envie um pull request

## 📝 Possíveis Melhorias

- [ ] Persistência de dados em arquivo
- [ ] Mais informações sobre os animais
- [ ] Busca por nome ou características
- [ ] Histórico de adoções
- [ ] Validações mais robustas

## 📄 Licença

Este projeto é de uso educacional e está disponível sob licença MIT.

---

💡 **Projeto desenvolvido para praticar conceitos de POO em Java e estruturas básicas de dados.**
