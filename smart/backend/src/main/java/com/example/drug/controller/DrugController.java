
package com.example.drug.controller;

import com.example.drug.service.DrugService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/drug")
@RequiredArgsConstructor
public class DrugController {

    private final DrugService drugService;

    @GetMapping("/recommend")
    public Map<String, Object> recommend(
            @RequestParam String input,
            @RequestParam(defaultValue = "普通") String userType) {
        return drugService.process(input, userType);
    }
}
