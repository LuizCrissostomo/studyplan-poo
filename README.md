# StudyPlan

Agenda de estudos em Java para o console. Cadastre disciplinas, organize as tarefas de cada uma com prazo e status, e receba um aviso quando o prazo cai em um feriado nacional.

## Funcionalidades

- CRUD de **Disciplinas** (nome, professor, semestre)
- CRUD de **Tarefas** (título, descrição, prazo, status, disciplina)
- Relacionamento 1:N: uma disciplina tem várias tarefas (apagar a disciplina apaga as tarefas dela)
- Validação dos dados digitados (nome e professor só com letras, semestre no formato `aaaa.1` ou `aaaa.2`, datas reais e que não tenham passado)
- Consumo da [BrasilAPI](https://brasilapi.com.br) para listar feriados nacionais e avisar quando o prazo de uma tarefa cai em um feriado
- Dados salvos em MySQL

## Requisitos

- Java 17 ou superior
- Maven 3.9 ou superior
- MySQL 8
- Conexão com a internet (só para a consulta de feriados; sem internet o sistema continua funcionando)

## Como executar

1. Clone o repositório e entre na pasta:

```
git clone https://github.com/LuizCrissostomo/studyplan-poo.git
cd studyplan-poo
```

2. Crie o banco e as tabelas executando o arquivo `schema.sql` no MySQL (pelo MySQL Workbench, pelo cliente de linha de comando ou pelo comando abaixo, se o `mysql` estiver no PATH):

```
mysql -u root -p -e "source schema.sql"
```

3. Crie o arquivo `.env` a partir do exemplo:

```
cp .env.example .env
```

No Windows (PowerShell): `Copy-Item .env.example .env`

O `.env.example` traz valores de exemplo para host, porta, banco e usuário, e a senha vem em branco. Edite o `.env` com os dados reais do seu MySQL (principalmente `DB_PASSWORD`). O `.env` não é versionado.

4. Execute:

```
mvn compile exec:java
```

Também funciona rodando a classe `br.edu.poo.m0045.Main` direto pela IDE (IntelliJ, por exemplo), com a raiz do projeto como diretório de trabalho.

> No terminal do Windows, para digitar acentos, rode `chcp 65001` antes de executar.

## Variáveis de ambiente (`.env`)

| Variável | Descrição |
|---|---|
| `DB_HOST` | Servidor do MySQL (ex: `localhost`) |
| `DB_PORT` | Porta do MySQL (ex: `3306`) |
| `DB_NAME` | Nome do banco (`studyplan`) |
| `DB_USER` | Usuário do MySQL |
| `DB_PASSWORD` | Senha do MySQL |

## Estrutura do projeto

```
src/main/java/br/edu/poo/m0045/
├── Main.java
├── model/      Disciplina, Tarefa, StatusTarefa
├── dao/        DisciplinaDAO, TarefaDAO (acesso ao banco)
├── service/    FeriadoService (consumo da API)
├── view/       Menu (interação com o usuário)
└── util/       ConexaoDB (conexão lendo o .env)
```

## Tecnologias

Java 17, Maven, MySQL, JDBC, Gson, dotenv-java e BrasilAPI.

## Autor

Luiz Felipe