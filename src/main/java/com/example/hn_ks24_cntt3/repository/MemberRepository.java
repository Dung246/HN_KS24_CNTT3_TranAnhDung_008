package com.example.hn_ks24_cntt3.repository;
import com.example.hn_ks24_cntt3.model.AnimalModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MemberRepository {

    private final Map<Long, AnimalModel> data = new HashMap<>();
    private long id = 1;

    public List<AnimalModel> findAll() {
        return new ArrayList<>(data.values());
    }

    public void save(AnimalModel m) {
        if (m.getId() < 0) {
            m.setId(id++);
        }
        data.put(m.getId(), m);
    }

    public AnimalModel findById(Long id) {
        return data.get(id);
    }

    public void delete(Long id) {
        data.remove(id);
    }
}