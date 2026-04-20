package com.example.hn_ks24_cntt3.service;

import com.example.hn_ks24_cntt3.model.AnimalModel;
import com.example.hn_ks24_cntt3.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    private final MemberRepository repo;

    public MemberServiceImpl(MemberRepository repo) {
        this.repo = repo;
    }

    public List<AnimalModel> getAll() {
        return repo.findAll();
    }

    @Override
    public void save(AnimalModel m) {
        repo.save(m);
    }

    public AnimalModel getById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public void find(Long id){
        repo.findById(id);
    }
}