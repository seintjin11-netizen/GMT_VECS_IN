package com.vecs.mapper;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;

import com.vecs.config.ConnForIntMapper;
import com.vecs.domain.CertCompanyDTO;
import com.vecs.domain.CertDTO;
import com.vecs.domain.CertDtlDTO;
import com.vecs.domain.CertInternationalMasterDTO;
import com.vecs.domain.CertMasterDTO;
import com.vecs.domain.CertShipDTO;
import com.vecs.domain.CmpMasterDTO;
import com.vecs.domain.CsrDTO;
import com.vecs.domain.GmtSealInfoDTO;
import com.vecs.domain.MmsContentsInfoDTO;

@ConnForIntMapper
@MapperScan("com.vecs.mapper")

public interface IntMapper {

	public void insertCertNoList(List<CertDTO> list) ;

	public void insertCertNoExt(CertDTO certDTO) ;

	public void insertIntList(List<CertDTO> list) ;

	public void insertExt(CertDTO certDTO) ;

	public void mergeCertMasterList(List<CertMasterDTO> list) ;

	public void mergeCertCompanyList(List<CertCompanyDTO> list) ;

	public void mergeCertDtlList(List<CertDtlDTO> list) ;

	public void mergeCertShipList(List<CertShipDTO> list) ;

	public void mergeOuterCertShipList(List<CertShipDTO> list) ;

	public void mergeCmpMasterList(List<CmpMasterDTO> list) ;

	public void mergeCmpOuterMasterList(List<CmpMasterDTO> list) ;

	public void mergeCertInternationalList(List<CertInternationalMasterDTO> certInternationalMasterList) ;

	public CertDTO selectApplcntInnb(CertDTO certDTO) ;

	public void insertApplcntInnb(CertDTO certDTO);

	public void updateApplcntInnb(CertDTO certDTO);

	public List<MmsContentsInfoDTO> selectMmsDataList();

	public void updateMsgStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO);

	public void updateMmsStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO);

	public void updateMsgIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO);

	public void updateMmsIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO);

	public void mergeGmtCompanyMaster(List<CmpMasterDTO> list) ;

	public void mergeGmtShipMaster(List<CertShipDTO> list) ;

	public void mergeOuterGmtShipMaster(List<CertShipDTO> list) ;

	public void mergeGmtIspsCsr(List<CsrDTO> list) ;

	public void mergeGmtSealList(List<GmtSealInfoDTO> list);

	public void mergeGmtSignList(List<GmtSealInfoDTO> list);

	// GICOMS|PORT MIS 에서 지청장 직인정보 List
	public List<GmtSealInfoDTO> selectVecsSealList();

	// GICOMS|PORT MIS 에서 지청장 서명정보 List
	public List<GmtSealInfoDTO> selectVecsSignList();


	// 지청장 서명, 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateVecsSealIdling();

	// 지청장 서명, 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateVecsSignIdling();

	// 지청장 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateSealIfFinish();

	// 지청장 서명 이벤트가 발생된 것을 작업중 변경
	public void updateSignIfFinish();


}

