package com.example.hn_ks24_cntt3.service;
import com.example.hn_ks24_cntt3.model.AnimalModel;

import java.util.List;

public interface MemberService {
    List<AnimalModel> getAll();
    void save(AnimalModel m);
    AnimalModel getById(Long id);
    void delete(Long id);
    void find(Long id);
}