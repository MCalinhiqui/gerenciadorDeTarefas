
# Aplização Desktop para gerenciamento de tarefas

Esta aplicação permite gerenciar tarefas ou atividades, para todo tipo de pessoas que desejam ter sua lista de tarefas, rotinas ou planos organizados/as, com detalhes sobre o estado (Pendente, Anulada, Concluida).

## Screenshots

**Tela principal**
![Tela principal](./doc/img/telaPrincipal.png)

**Tela principal com descrição de tarefa**
![Tela principal com descrição de tarefa](doc/img/telaPrincipal-comDescricaoDeTarefa.png)

**Tela de registro de tarefa**
![Tela de registro de tarefa](./doc/img/telaDeRegistroDeTarefa.png)

**Tela de edição de tarefa**
![Tela de edição de tarefa](./doc/img/telaDeEdicaoDeTarefa.png)

**Tela de exclusão**
![Tela de exclusão](./doc/img/telaDeExclusao.png)

## Funcionalidades

- Adicionar tarefas
- Editar tarefas
- Excluir tarefas
- Visualizar tarefa, seu estado e descrição

## 🛠 Aprendizados

Este projecto serviu para colocar em prática alguns novos conceitos da programação com linguagem Java que eu aprendi até aqui, incluindo:
- POO
- Collections
- Annotations
- Hibernate com JPA
- Lambda expressions
- JDBC com PostgreSQL
- Exceptions (lançamento e tratamento)

## 📂 Estrutura de diretórios

    doc/
    lib/
    nbproject/
    src/
    └──main/
       ├──java/
       │   └──ao/
       │      └──com/
       │         └──mcali/
       │            ├──app/ - Classe principal da aplicação
       │            ├──controller/ - Controladores (lógica das telas Swing)
       │            ├──dao/ - Acesso a dados (Hibernate/JPA)
       │            ├──domain/ -  Entidades do sistema
       │            ├──service/ - Regras de negócio
       │            └──ui/ - Telas em Swing
       └──resources/
          └──META-INF/ - Arquivos de configuração (ex: persistence.xml)
    test/
    └──main/
       ├──java/
       │   └──ao/
       │      └──com/
       │         └──mcali/ - Testes unitários JUnit
       └──resources/ - Recursos de teste
    build.xml
    manifest.mf
    README.md

## ⚙️ Tecnologias utilizadas

- IDE: NetBeans
- JDK (versão 24)
- JUnit (versão 4)
- Banco de Dados: PostgreSQL
- Swing (para interface gráfica)
- JPA / Hibernate (para persistência)
- 
## 🚀 Como Executar

1. **Pré-requisitos**
- Java JDK 24+ instalado
- Banco de dados configurado (PostgreSQL)
- Git (para clonar o projeto)

2. **Clonar o repositório**
   ```bash
   git clone https://github.com/MCalinhiqui/gerenciadorDeTarefas
   ```
3. **Configurar o banco de dados**
- Crie um banco de dados no seu SGBD.
-  Configure as credenciais no arquivo:
   src/main/resources/META-INF/persistence.xml

4. **Compilar e Executar a aplicação**

   Rodando direto pela sua IDE (NetBeans/IntelliJ/Eclipse):
- Clique com o botão direito na classe Application.java
- Escolha Run File / Run 'Application.main()

5. **Dependências externas**

Este projeto utiliza as seguintes bibliotecas (já incluídas na pasta `lib/`):

- PostgreSQL JDBC Driver
- Hibernate Core
- JUnit
- 
## 👨🏽‍💻 Autor

- [Moisés Calinhiqui](https://www.github.com/mcalinhiqui)

## 🔗 Links
[![Repositório](https://img.shields.io/badge/github-000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/MCalinhiqui)


