# Plataforma de Reports de Irregularidades na cidade (Backend)

Este repositório contém a API backend da plataforma de denúncias de irregularidades na cidade. A API é construída utilizando **Spring Boot**, com segurança via **Spring Security** e autenticação baseada em **JWT**. Os dados são armazenados em um banco de dados **PostgreSQL** e as imagens das denúncias são salvas no **AWS S3**.

## Funcionalidades

- Criação de conta de usuário e login via JWT.
- Realização de denúncias, incluindo o uso de geolocalização para capturar a localização exata.
- Uso do **Nominatim** para realizar georreferenciamento (reverse geocoding) e salvar o endereço da denúncia.
- Armazenamento de imagens das denúncias no **AWS S3**.
- Visualização das denúncias em um mapa na interface do frontend, utilizando **OpenStreetMap**.

## Tecnologias Usadas

- **Spring Boot** (para desenvolvimento da API)
- **Spring Security** com **JWT** (para autenticação)
- **PostgreSQL** (banco de dados)
- **AWS S3** (para armazenamento de imagens)
- **Nominatim API** (para georreferenciamento)
- **JPA/Hibernate** (para persistência de dados)
- **Maven** (como gerenciador de dependências)

## Como Rodar o Backend Localmente

### Pré-requisitos

- **Java** 
- **PostgreSQL** instalado e rodando
- **AWS S3** configurado com uma chave de acesso válida
- **Maven** instalado

### Passos

1. Clone o repositório:

   git clone https://github.com/Wandlyngerx/nafaixa-back-end
   cd nafaixa-back-end
