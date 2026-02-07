package com.example.demo.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface Lc4jAssistant {

    @SystemMessage("${assistant.system.ping.message}")
    @UserMessage("ping")
    String ping();

    @SystemMessage("${assistant.system.ping.message}")
    String processPromptFromFile(@UserMessage String promptContent);
}
