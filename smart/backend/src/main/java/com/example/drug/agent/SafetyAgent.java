
package com.example.drug.agent;

import com.example.drug.entity.Drug;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class SafetyAgent {
    public List<String> check(List<Drug> drugs, String userType) {
        List<String> warnings = new ArrayList<>();
        for (Drug drug : drugs) {
            if (userType.equals("老人") && drug.getContraindication().contains("老人")) {
                warnings.add(drug.getName() + " 不适合老年人");
            }
        }
        return warnings;
    }
}
