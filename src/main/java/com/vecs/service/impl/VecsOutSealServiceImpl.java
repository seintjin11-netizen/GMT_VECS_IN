package com.vecs.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vecs.domain.GmtSealInfoDTO;
import com.vecs.mapper.VecsMapper;
import com.vecs.service.VecsOutSealService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class VecsOutSealServiceImpl implements  VecsOutSealService{

	@Autowired
	private VecsMapper vecsMapper;

	@Transactional(transactionManager = "vecsTransactionManager")

	@SuppressWarnings("unchecked")
	@Override
	public void mergeSealIfProcess(Map<String, Object> hashMap) throws SQLException , InterruptedException{
		log.info(" Seal Info 60초마다 Job 실행==>" );

		// VECS_IN 에서 지청장 직인정보 List
		List<GmtSealInfoDTO> gmtSealList = new ArrayList<GmtSealInfoDTO>();

		gmtSealList = (ArrayList<GmtSealInfoDTO>) hashMap.get("vecsSealList") ;

		if(gmtSealList!=null && gmtSealList.size()> 0) {
			vecsMapper.mergeGmtSealList(gmtSealList);
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public void mergeSignIfProcess(Map<String, Object> hashMap) throws SQLException , InterruptedException{
		log.info(" Seal Info 60초마다 Job 실행==>" );

		// VECS_IN  에서 지청장 서명정보 List
		List<GmtSealInfoDTO> gmtSignList = new ArrayList<GmtSealInfoDTO>();

		gmtSignList = (ArrayList<GmtSealInfoDTO>) hashMap.get("vecsSignList") ;

		if(gmtSignList!=null && gmtSignList.size()> 0) {
			vecsMapper.mergeGmtSignList(gmtSignList);
		}


	}

}
