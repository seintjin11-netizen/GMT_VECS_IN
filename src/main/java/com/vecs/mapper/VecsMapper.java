package com.vecs.mapper;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;

import com.vecs.config.ConnForVecsMapper;
import com.vecs.domain.GmtSealInfoDTO;

@ConnForVecsMapper
@MapperScan("com.vecs.mapper")

public interface VecsMapper {

	public void mergeGmtSealList(List<GmtSealInfoDTO> list);

	public void mergeGmtSignList(List<GmtSealInfoDTO> list);


}

