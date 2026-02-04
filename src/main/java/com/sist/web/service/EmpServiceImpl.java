package com.sist.web.service;
import java.util.List;

import org.springframework.stereotype.Service;
import com.sist.web.entity.Emp;
import com.sist.web.repository.EmpRepository;

import lombok.RequiredArgsConstructor;
import com.sist.web.vo.*;

@Service
@RequiredArgsConstructor
public class EmpServiceImpl implements EmpService{
	private final EmpRepository repo;

	@Override
	public List<Emp> findByDeptDeptno() {
		// TODO Auto-generated method stub
		return repo.findByDeptDeptno();
	}

	@Override
	public List<EmpDeptVO> findEmpDeptVO() {
		// TODO Auto-generated method stub
		return repo.findEmpDeptVO();
	}
}
