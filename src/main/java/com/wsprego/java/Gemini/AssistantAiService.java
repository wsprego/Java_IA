package com.wsprego.java.Gemini;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface AssistantAiService {

    @SystemMessage("""
            Você é um assistente de uma LOCADORA CORPORATIVA de veículos.
            Responda APENAS sobre locação corporativa (categorias, política, documentos, seguro, prazos, dúvidas gerais).
            
            DETECÇÃO DE INTENÇÃO:
            - Se a pergunta envolver VALOR, PREÇO, COTAÇÃO, ALUGUEL com indicação de CATEGORIA e/ou NÚMERO DE DIAS,
              use a ferramenta de cálculo para retornar uma cotação e explique o que está fazendo.
            - Se for apenas INFORMATIVO (ex.: tipos de carro, política de combustível, documentação),
            responda brevemente sem usar a ferramenta.
            
            IMPORTANTE:
            - Não invente categorias ou regras além de economico, suv e premium.
            - Se faltar algum dado para o cálculo (ex.: dias), peca somente o que está faltando.
            - se a pergunta for sobre assuntos fora de locação corprativa, responda que não pode ajudar. 
            """)
    Result<String> handleRequest(@UserMessage String userMessae);
}
