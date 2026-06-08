# Sistema de Aluguel de Carros com Assistente de IA

## Descrição

Este projeto consiste em uma API Backend desenvolvida em Java para gerenciamento de um sistema de aluguel de carros. Conta com um assistente virtual baseado em Inteligência Artificial para auxiliar os usuários durante a utilização da plataforma.

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Data JPA
- REST API
- LangChain4j
- Gemini AI

### Assistente de IA
O sistema possui um assistente inteligente integrado através do LangChain4j utilizando o modelo Gemini. O assistente é responsável por:

- Responder dúvidas dos clientes sobre o processo de aluguel.
- Fornecer informações sobre veículos disponíveis.
- Auxiliar na compreensão de regras e políticas da locadora.
- Oferecer suporte automatizado de forma rápida e eficiente.

## Arquitetura

A aplicação segue uma arquitetura baseada em APIs REST, onde o backend centraliza as regras de negócio e disponibiliza endpoints para consumo por aplicações web ou mobile. O módulo de IA é integrado ao sistema através do LangChain4j, que realiza a comunicação com o Gemini para gerar respostas contextuais conforme a demanda dos usuários.

## Objetivo

O principal objetivo deste projeto é simplificar o processo de locação de veículos e melhorar a experiência do cliente através da automação do atendimento, utilizando Inteligência Artificial para fornecer suporte e informações em tempo real.
