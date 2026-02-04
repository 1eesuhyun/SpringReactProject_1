package com.sist.web.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sist.web.entity.RecipeDetailEntity;

@Repository
public interface RecipeDetailRepository extends JpaRepository<RecipeDetailEntity, Integer>{
	public RecipeDetailEntity findByNo(int no);
	// select * from recipedetail where no=10(매개변수 값)
}
