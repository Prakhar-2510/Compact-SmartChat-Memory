package dev.prakharabhichandani.ccm;

import dev.prakharabhichandani.ccm.advisor.CompactingChatMemoryAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CompactingChatMemoryController {
    private final ChatClient chatClient;
    private CompactingChatMemoryAdvisor compactingChatMemoryAdvisor;

    public CompactingChatMemoryController(ChatClient.Builder builder, CompactingChatMemoryAdvisor compactingChatMemoryAdvisor) {
        this.compactingChatMemoryAdvisor = compactingChatMemoryAdvisor;
        this.chatClient=builder
                .defaultAdvisors(compactingChatMemoryAdvisor)
                .build();
    }

    @GetMapping("/compact-memory")
    public String compact(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}
