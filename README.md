🏥 VidaPlus – API REST para Gestão de Saúde

API REST desenvolvida em Java com Spring Boot para gerenciamento de usuários, pacientes e consultas médicas. O projeto foi criado com fins acadêmicos, aplicando conceitos de Arquitetura em Camadas, REST, JPA/Hibernate, MySQL e modelagem UML, conforme as boas práticas de desenvolvimento de software.

📌 Funcionalidades

Cadastro, consulta, atualização e remoção de Usuários

Cadastro e gerenciamento de Pacientes

Agendamento, listagem, atualização de status e exclusão de Consultas

Atualização de observações das consultas

Relacionamentos entre entidades conforme regras de negócio

Estrutura preparada para autenticação e segurança

🛠️ Tecnologias Utilizadas

Java 17

Spring Boot

Spring Web

Spring Data JPA

Hibernate

MySQL

Maven

PlantUML (modelagem)

Postman / Insomnia (testes da API)

🧱 Arquitetura do Projeto

O projeto segue o padrão de arquitetura em camadas, organizado da seguinte forma:

com.vidaplus.sghss
 ├── controller   # Endpoints REST
 ├── service      # Regras de negócio
 ├── repository   # Persistência de dados
 ├── domain       # Entidades JPA
 ├── dto          # Objetos de transferência de dados
 ├── security     # Configurações de segurança (JWT/Auth)
 └── exception    # Tratamento de exceções


Essa separação garante maior organização, manutenibilidade e escalabilidade do sistema.

🗂️ Modelagem

Diagrama de Classes (UML)

Diagrama Entidade-Relacionamento (DER)

Diagramas de Caso de Uso

Os diagramas foram criados com PlantUML, baseados diretamente no código-fonte do projeto.

🗄️ Banco de Dados

Banco relacional MySQL

Criação automática das tabelas via JPA/Hibernate

Relacionamentos:

Usuário 1 : 1 Paciente

Paciente 1 : N Consulta

Usuário (Médico) 1 : N Consulta

🚀 Como Executar o Projeto
Pré-requisitos

Java 17+

Maven

MySQL

IDE (IntelliJ, Eclipse ou VS Code)

Passos
# Clone o repositório
git clone https://github.com/seu-usuario/vidaplus-api.git

# Acesse o projeto
cd vidaplus-api

# Execute a aplicação
mvn spring-boot:run


A API estará disponível em:

http://localhost:8080

🔍 Exemplos de Endpoints

POST /api/usuarios

GET /api/usuarios

POST /api/pacientes

POST /api/consultas

PUT /api/consultas/{id}/observacoes

DELETE /api/consultas/{id}

📚 Documentação

Documentação técnica baseada em UML e DER

Testes realizados via Postman

Projeto desenvolvido como trabalho acadêmico para o curso de Análise e Desenvolvimento de Sistemas (ADS)

🔮 Melhorias Futuras

Implementação completa de autenticação com JWT

Documentação automática com Swagger/OpenAPI

Testes automatizados (JUnit e Mockito)

Interface frontend para consumo da API

Controle de permissões por tipo de usuário

👨‍💻 Autor

Pablo Ramon Galdino Barros
Projeto acadêmico – Análise e Desenvolvimento de Sistemas