package com.sist.web.service;
import java.util.*;
import com.sist.web.entity.FoodEntity;
import com.sist.web.vo.*;

public interface FoodService {
	public List<FoodListVO> foodListData(int start);
	public int foodTotalPage();
	public FoodEntity findByFno(int fno);
}
