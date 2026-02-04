package com.sist.web.service;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.sist.web.entity.RecipeDetailEntity;
import com.sist.web.entity.RecipeEntity;
import com.sist.web.repository.RecipeDetailRepository;
import com.sist.web.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService{
	private final RecipeRepository repo;
	private final RecipeDetailRepository drepo;

	@Override
	public Page<RecipeEntity> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return repo.findAll(pageable);
	}

	@Override
	public int recipeTotalPage() {
		// TODO Auto-generated method stub
		return (int)(Math.ceil(repo.count()/12.0));
	}

	@Override
	public RecipeDetailEntity findByNo(int no) {
		// TODO Auto-generated method stub
		return drepo.findByNo(no);
	}

	
}
