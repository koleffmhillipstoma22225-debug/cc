
package com.example.drug.service;

import com.example.drug.agent.*;
import com.example.drug.entity.Drug;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DrugService {

    private final SymptomAgent symptomAgent;
    private final RecommendAgent recommendAgent;
    private final SafetyAgent safetyAgent;

    public Map<String, Object> process(String input, String userType) {
        String symptom = symptomAgent.analyze(input);
        List<Drug> drugs = recommendAgent.recommend(symptom);
        List<String> warnings = safetyAgent.check(drugs, userType);

        Map<String, Object> result = new HashMap<>();
        result.put("symptom", symptom);
        result.put("drugs", drugs);
        result.put("warnings", warnings);
        return result;
    }
}
