# SGHSS - Sistema de Gestão Hospitalar e de Serviços de Saúde

API REST desenvolvida em Spring Boot para o Projeto Multidisciplinar do curso de Análise e Desenvolvimento de Sistemas.

## Tecnologias
- Java 17
- Spring Boot 3.2.5
- Spring Security + JWT
- Spring Data JPA
- MySQL 8.0
- Maven
- Lombok

## Funcionalidades
- Autenticação JWT
- CRUD de Usuários (Pacientes, Médicos, Administradores)
- CRUD de Pacientes (dados clínicos)
- CRUD de Consultas (agendamento, status, prescrições)
- Controle de acesso por perfil

## Configuração

### 1. Banco de Dados
```sql
CREATE DATABASE sghss_db;