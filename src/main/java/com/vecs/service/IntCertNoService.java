package com.vecs.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.vecs.domain.GmtSealInfoDTO;
import com.vecs.domain.MmsContentsInfoDTO;

public interface IntCertNoService {

	public void mergeDataIfProcess(Map<String, Object> hashMap) throws SQLException;

	public List<MmsContentsInfoDTO> selectMmsDataList() throws SQLException;

	public void updateMsgStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException;

	public void updateMmsStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException;

	public void updateMsgIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException;

	public void updateMmsIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException;

	public void mergeSealSignIfProcess(Map<String, Object> hashMap) throws SQLException, InterruptedException;

	// VECS_IN 에서 지청장 직인정보 List
	public List<GmtSealInfoDTO> selectVecsSealList() throws SQLException;

	// VECS_IN 에서 지청장 서명정보 List
	public List<GmtSealInfoDTO> selectVecsSignList() throws SQLException;

	// 지청장 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateVecsSealIdling() throws SQLException;

	// 지청장 서명 이벤트가 발생된 것을 작업중 변경
	public void updateVecsSignIdling() throws SQLException;

	// 지청장 서명 이벤트 발생된 것을 작업 완료
	public void updateSealIfFinish() throws SQLException;

	// 지청장 직인정보 이벤트 발생된 것을 작업 완료
	public void updateSignIfFinish() throws SQLException;



}
