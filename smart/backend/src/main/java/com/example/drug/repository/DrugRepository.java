
package com.example.drug.repository;

import com.example.drug.entity.Drug;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DrugRepository extends JpaRepository<Drug, Long> {
    List<Drug> findBySymptomContaining(String symptom);
}
