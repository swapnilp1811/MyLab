package com.clinic.lab.service;

import com.clinic.lab.domain.LaboratoryTest;
import com.clinic.lab.domain.TestParameter;
import com.clinic.lab.domain.enums.Units;
import com.clinic.lab.dto.CreateLabTestRequest;
import com.clinic.lab.dto.LabTestDto;
import com.clinic.lab.mapper.ApiMappers;
import com.clinic.lab.repo.LaboratoryTestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TestCatalogService {
    private final LaboratoryTestRepository testRepo;

    public List<LabTestDto> list() {
        return testRepo.findAll().stream().map(ApiMappers::toDto).toList();
    }

    public LabTestDto create(CreateLabTestRequest r) {
        var t = new LaboratoryTest();
        t.setCode(r.getCode());
        t.setName(r.getName());
        t.setTatHours(r.getTatHours());
        t.setListPrice(r.getPrice());
        if (r.getType() != null && !r.getType().isBlank()) {
            t.setDescription("TYPE: " + r.getType());
        }
        var params = new ArrayList<TestParameter>();
        if (r.getParameters() != null) {
            int i = 0;
            for (var pd : r.getParameters()) {
                var p = new TestParameter();
                p.setTest(t);
                p.setName(pd.getName());
                p.setUnits(pd.getUnits() != null ? Units.valueOf(pd.getUnits()) : Units.OTHER);
                p.setRefRangeMin(pd.getRefMin());
                p.setRefRangeMax(pd.getRefMax());
                p.setSortOrder(i++);
                params.add(p);
            }
        }
        t.setParameters(params);
        testRepo.save(t);
        return ApiMappers.toDto(t);
    }
}