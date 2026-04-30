
package com.example.drug.agent;

import org.springframework.stereotype.Component;

@Component
public class SymptomAgent {
    public String analyze(String input) {
        if (input.contains("发烧")) return "发烧";
        if (input.contains("咳嗽")) return "咳嗽";
        return "普通";
    }
}
