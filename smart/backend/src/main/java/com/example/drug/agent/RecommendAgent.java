
package com.example.drug.agent;

import com.example.drug.entity.Drug;
import com.example.drug.repository.DrugRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RecommendAgent {
    private final DrugRepository drugRepository;

    public List<Drug> recommend(String symptom) {
        return drugRepository.findBySymptomContaining(symptom);
    }
}
