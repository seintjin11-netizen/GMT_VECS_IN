package com.vecs.mapper;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;

import com.vecs.config.ConnForGicomsMapper;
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

@ConnForGicomsMapper
@MapperScan("com.vecs.mapper")
public interface GicomsMapper {

	// Gicoms에서 인쇄 이벤트가 발생
	public List<CertDTO> selectCertCodeList();

	// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 변경
	public void updateCertCodeIdling();

	// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 또는 작업 완료로 변경
	public void updateCertCodeFinish();

	//  임시안전관리적합증서
	public CertDTO selectCertCodeTCOM(CertDTO certDTO);

	//  임시선박안전관리증서
	public CertDTO selectCertCodeTMGM(CertDTO certDTO);

	//  임시국제선박보안증서
	public CertDTO selectCertCodeTSEC(CertDTO certDTO);

	//  안전관리적합증서
	public CertDTO selectCertCodeCOMP(CertDTO certDTO);

	//  선박안전관리증서
	public CertDTO selectCertCodeMGMT(CertDTO certDTO);

	//  국제선박보안증서
	public CertDTO selectCertCodeSECU(CertDTO certDTO);

	//  선박이력기록부
	public CertDTO selectCertCodeCTSR(CertDTO certDTO);

	//  선박정보
	public CertShipDTO selectGmtShipMaster(CertDTO certDTO);

	//  선박정보
	public CertShipDTO selectGmtOuterShipMaster(CertDTO certDTO);

	//  선박정보
	public CertShipDTO selectGmtOuterShipMasterCsr(CertDTO certDTO);

	// 선박이력기록부
	public CsrDTO selectGmtIspsCsr(CertDTO certDTO);

	// 회사정보
	public CmpMasterDTO selectGmtCompanyMaster(CertDTO certDTO);

	//  증서 master
	public CertMasterDTO selectCertMaster(CertDTO certDTO);

	//  증서 master
	public List<CertMasterDTO> extraSelectCertMaster(CertDTO certDTO);

	//  증서 master
	public List<CertMasterDTO> selectCertMasterList(CertDTO certDTO);

	//  회사 정보
	public CertCompanyDTO selectCertCompany(CertDTO certDTO);

	//  회사 정보
	public List<CertCompanyDTO> extraSelectCertCompany(CertDTO certDTO);

	//  회사 상세 정보
	public CertDtlDTO selectCertDtl(CertDTO certDTO);

	//  선박 정보
	public CertShipDTO selectCertShip(CertDTO certDTO);

	//  선박 정보
	public CertShipDTO selectCertShipIsps(CertDTO certDTO);

	//  선박 정보
	public CertShipDTO selectOuterCertShip(CertDTO certDTO);

	//  선박 정보
	public List<CertShipDTO> extraSelectCertShip(CertDTO certDTO);

	//  선박 정보 리스트
	public List<CertShipDTO> selectCertShipList(CertDTO certDTO);

	//  선박 회사 정보
	public CmpMasterDTO selectCmpMaster(CertDTO certDTO);

	//  선박 회사 정보 리스트
	public List<CmpMasterDTO> selectCmpMasterList(CertDTO certDTO);

	//  선박 회사 정보
	public CmpMasterDTO selectOuterCmpMaster(CertDTO certDTO);

	//  선박 회사 정보
	public List<CmpMasterDTO> extraSelectOuterCmpMaster(CertDTO certDTO);

	//  국제보안증서 2,3,4페이지 추가정보 조회
	public CertInternationalMasterDTO selectCertInternationalMaster(CertDTO certDTO) ;

	// EXTRA 국제보안증서 2,3,4페이지 추가정보 조회
	public List<CertInternationalMasterDTO> extraSelectCertInternationalMaster(CertDTO certDTO);

	//  MMS 문자 정보
	public void insertMms(MmsContentsInfoDTO mmsContentsInfoDTO);

	//  MSG 문자 정보
	public void insertMsg(MmsContentsInfoDTO mmsContentsInfoDTO);

	//  MSG SEQ 조회
	public MmsContentsInfoDTO selectMmsContentsInfoSeq();

	//  MSG SEQ 조회
	public MmsContentsInfoDTO selectNrmsgSeq();

	// GICOMS|PORT MIS 에서 지청장 직인정보 List
	public List<GmtSealInfoDTO> selectGmtSealList();

	// GICOMS|PORT MIS 에서 지청장 서명정보 List
	public List<GmtSealInfoDTO> selectGmtSignList();


	// 지청장 서명, 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateGmtSealSignIdling();

	// 지청장 서명, 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateSealSignIfFinish();

}

