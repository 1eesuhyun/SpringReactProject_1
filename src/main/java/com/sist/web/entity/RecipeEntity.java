package com.sist.web.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity(name="recipe2")
@Data
public class RecipeEntity {
	/*
	 * 	NO         NOT NULL NUMBER         
		TITLE      NOT NULL VARCHAR2(4000) 
		POSTER     NOT NULL VARCHAR2(260)  
		CHEF       NOT NULL VARCHAR2(500)  
		LINK                VARCHAR2(100)  
		HIT                 NUMBER         
		LIKECOUNT           NUMBER         
		JJIMCOUNT           NUMBER         
		REPLYCOUNT          NUMBER
	 */
	@Id
	private int no;
	
	private int hit,likecount,jjimcount,replycount;
	private String title,poster,chef,link;
}
