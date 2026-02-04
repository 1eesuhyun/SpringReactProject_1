package com.sist.web.controller;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.sist.web.service.RecipeService;
import lombok.RequiredArgsConstructor;
import java.util.*;
import com.sist.web.entity.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RecipeRestController {
	private final RecipeService service;

	@GetMapping("/recipe/list_react/{page}")
	public ResponseEntity<Map> recipe_list_react(@PathVariable("page") int page)
	{
		Map map=new HashMap();
		try
		{
			final int ROWSIZE=12;
			//                        #{start} 12
			Pageable pg=PageRequest.of(page-1, ROWSIZE,Sort.by(Sort.Direction.ASC,"no"));
			/*
			 *  SELECT * FROM recipe2
			 *  ORDER BY no ASC
			 *  OFFSET page-1 ROWS FETCH NEXT 12 ROWS ONLY
			 */
			Page<RecipeEntity> plist=service.findAll(pg);

			List<RecipeEntity> list=new ArrayList<RecipeEntity>();

			if(plist!=null && plist.hasContent())
			{
				list=plist.getContent();
			}

			int totalpage=service.recipeTotalPage();

			final int BLOCK=10;
			int startPage=((page-1)/BLOCK*BLOCK)+1;
			int endPage=((page-1)/BLOCK*BLOCK)+BLOCK;
			if(endPage>totalpage)
				endPage=totalpage;

			map.put("list", list);
			map.put("curpage", page);
			map.put("totalpage", totalpage);
			map.put("startPage", startPage);
			map.put("endPage", endPage);

		}catch(Exception ex)
		{
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(map,HttpStatus.OK);
	}
	@GetMapping("/recipe/detail_react/{no}")
	public ResponseEntity<Map> recipe_detail_react(@PathVariable("no") int no)
	{
		Map map=new HashMap();
		try
		{
			RecipeDetailEntity vo=service.findByNo(no);
			String[] datas=vo.getFoodmake().split("\n");
			List<String> clist=new ArrayList<String>();
			List<String> ilist=new ArrayList<String>();
			for(String data:datas)
			{
				StringTokenizer st=new StringTokenizer(data,"^");
				clist.add(st.nextToken());
				ilist.add(st.nextToken());
			}
			map.put("vo", vo);
			map.put("clist", clist);
			map.put("ilist", ilist);
		}catch(Exception ex)
		{
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(map,HttpStatus.OK);
	}
}
