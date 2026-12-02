# Sistema de Gestão de Oficinas Mecânicas

Aplicação desktop para gestão de oficinas mecânicas de pequeno e médio porte: cadastro de clientes e veículos, orçamentos, ordens de serviço, peças e estoque, financeiro e relatórios gerenciais.

Projeto desenvolvido como Trabalho de Conclusão de Curso (TCC II) do curso de **Engenharia de Software – Unicesumar**.

## Tecnologias

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 8 |
| Interface | JavaFX + FXML (Scene Builder) |
| Banco de dados | MySQL 5.6+ via JDBC (`mysql-connector-j`) |
| Relatórios | JasperReports 6.21 |
| IDE | Eclipse |
| Versionamento | Git + GitHub (um Pull Request por etapa) |

## Arquitetura

O sistema segue o padrão **MVC (Model-View-Controller)** com a camada de acesso a dados em **DAO (Data Access Object)**:

```
src/br/com/sistema/
├── conexao/      # Conexão MySQL, configuração (ConfigBanco) e DAO genérico
├── model/        # Entidades do domínio (Cliente, Veiculo, OrdemServico, Pecas...)
│   ├── dao/      # Acesso a dados de cada entidade
│   └── util/     # Utilitários do modelo
├── view/         # Telas em FXML (View)
├── controll/     # Controladores JavaFX de cada tela (Controller)
├── filtros/      # Filtros de digitação (placa, CPF, telefone, CEP...)
├── listeners/    # Formatação e validação de campos em tempo real
├── validadores/  # Validação de CPF, CNPJ e e-mail
├── relatorios/   # Modelos JasperReports (.jrxml)
└── icones/       # Recursos visuais
sql/
└── 01-estrutura.sql   # Estrutura do banco + estados/cidades + usuário de demonstração
```

## Estrutura de desenvolvimento (etapas e Pull Requests)

O desenvolvimento foi organizado em etapas, seguindo a metodologia ágil **Scrum**. Cada etapa corresponde a uma *sprint*, foi feita em uma *branch* própria, com commits pequenos e incrementais, e integrada à `main` por um **Pull Request**:

| Etapa | Branch | Conteúdo |
|---|---|---|
| 0 | `main` | Estrutura do projeto, README, configuração do Eclipse, bibliotecas e script do banco |
| 1 | `etapa-1/conexao-e-modelo` | Conexão com o banco, entidades do domínio e DAOs |
| 2 | `etapa-2/validacoes` | Filtros, listeners e validadores de campos |
| 3 | `etapa-3/cadastros` | Login, tela principal e cadastros (clientes, veículos, empresa, funcionários, usuários, agenda) |
| 4 | `etapa-4/orcamento-os-estoque` | Orçamento, Ordem de Serviço, serviços e peças/estoque |
| 5 | `etapa-5/financeiro-relatorios` | Pagamentos, despesas e relatórios (serviços, peças, comissões, DRE) |

Padrão de commits: `tipo: descrição` — `feat` (funcionalidade), `fix` (correção), `docs` (documentação), `chore` (configuração).

## Como executar

1. Instale o **JDK 8 com JavaFX** (ex.: Oracle JDK 8) e o **MySQL**.
2. Crie o banco e rode o script:
   ```sql
   CREATE DATABASE sistema_os;
   USE sistema_os;
   SOURCE sql/01-estrutura.sql;
   ```
3. Copie `config.properties.example` para `config.properties` (na pasta de execução) e preencha usuário e senha do banco. Esse arquivo **não** vai para o Git.
4. Importe o projeto no Eclipse (*File ▸ Import ▸ Existing Projects*), configure a *User Library* `JavaFX` se necessário e execute `br.com.sistema.controll.Principal`.
5. Acesse com o usuário de demonstração `ADMIN` / `admin` e troque a senha.

## Licença

Uso acadêmico.
