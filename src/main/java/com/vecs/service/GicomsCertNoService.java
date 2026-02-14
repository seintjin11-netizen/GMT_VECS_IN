package com.vecs.service;

import java.sql.SQLException;
import java.util.List;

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

public interface GicomsCertNoService {

	// Gicoms에서 인쇄 이벤트가 발생
	public List<CertDTO> selectCertCodeList() throws SQLException;

	// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 변경
	public void updateCertCodeIdling() throws SQLException;

	// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 또는 작업 완료로 변경
	public void updateCertCodeFinish() throws SQLException;

	//  임시안전관리적합증서
	public CertDTO selectCertCodeTCOM(CertDTO certDTO) throws SQLException;

	//  임시선박안전관리증서
	public CertDTO selectCertCodeTMGM(CertDTO certDTO) throws SQLException;

	//  임시국제선박보안증서
	public CertDTO selectCertCodeTSEC(CertDTO certDTO) throws SQLException;

	//  안전관리적합증서
	public CertDTO selectCertCodeCOMP(CertDTO certDTO) throws SQLException;

	//  선박안전관리증서
	public CertDTO selectCertCodeMGMT(CertDTO certDTO) throws SQLException;

	//  국제선박보안증서
	public CertDTO selectCertCodeSECU(CertDTO certDTO) throws SQLException;

	//  선박이력기록부
	public CsrDTO selectGmtIspsCsr(CertDTO certDTO) throws SQLException;

	//  선박이력기록부
	public CertDTO selectCertCodeCTSR(CertDTO certDTO) throws SQLException;

	//  선박정보
	public CertShipDTO selectGmtShipMaster(CertDTO certDTO) throws SQLException;

	//  선박정보
	public CertShipDTO selectGmtOuterShipMaster(CertDTO certDTO) throws SQLException;

	//  선박정보
	public CertShipDTO selectGmtOuterShipMasterCsr(CertDTO certDTO) throws SQLException;

	// 회사정보
	public CmpMasterDTO selectGmtCompanyMaster(CertDTO certDTO) throws SQLException;

	//  증서 master
	public CertMasterDTO selectCertMaster(CertDTO certDTO) throws SQLException;

	//  증서 master
	public List<CertMasterDTO> extraSelectCertMaster(CertDTO certDTO) throws SQLException;

	//  증서 master
	public List<CertMasterDTO> selectCertMasterList(CertDTO certDTO) throws SQLException;

	//  회사 정보
	public CertCompanyDTO selectCertCompany(CertDTO certDTO) throws SQLException;

	//  회사 정보
	public List<CertCompanyDTO> extraSelectCertCompany(CertDTO certDTO) throws SQLException;

	//  회사 정보
	public CertDtlDTO selectCertDtl(CertDTO certDTO) throws SQLException;

	//  선박 정보
	public CertShipDTO selectCertShip(CertDTO certDTO)throws SQLException;

	//  선박 정보
	public CertShipDTO selectCertShipIsps(CertDTO certDTO)throws SQLException;

	//  선박 정보
	public CertShipDTO selectOuterCertShip(CertDTO certDTO)throws SQLException;

	//  선박 정보
	public List<CertShipDTO> extraSelectCertShip(CertDTO certDTO)throws SQLException;

	//  선박 정보
	public List<CertShipDTO> selectCertShipList(CertDTO certDTO)throws SQLException;

	//  선박회사 정보
	public CmpMasterDTO selectCmpMaster(CertDTO certDTO)throws SQLException;

	//  선박회사 리스트정보
	public List<CmpMasterDTO> selectCmpMasterList(CertDTO certDTO)throws SQLException;

	//  선박회사 정보
	public CmpMasterDTO selectOuterCmpMaster(CertDTO certDTO)throws SQLException;

	//  선박회사 정보
	public List<CmpMasterDTO> extraSelectOuterCmpMaster(CertDTO certDTO)throws SQLException;

	//  국제보안증서 2,3,4페이지 추가정보 조회
	public CertInternationalMasterDTO selectCertInternationalMaster(CertDTO certDTO)throws SQLException;

	//  국제보안증서 2,3,4페이지 추가정보 조회
	public List<CertInternationalMasterDTO> extraSelectCertInternationalMaster(CertDTO certDTO)throws SQLException;

	// MSG 입력
	public void insertMsg(MmsContentsInfoDTO mmsContentsInfoDTO);

	//  MMS 문자 정보
	public void insertMms(MmsContentsInfoDTO mmsContentsInfoDTO);

	//  MSG SEQ 조회
	public MmsContentsInfoDTO selectMmsContentsInfoSeq();

	//  MSG SEQ 조회
	public MmsContentsInfoDTO selectNrmsgSeq();

	// GICOMS|PORT MIS 에서 지청장 직인정보 List
	public List<GmtSealInfoDTO> selectGmtSealList() throws SQLException;

	// GICOMS|PORT MIS 에서 지청장 서명정보 List
	public List<GmtSealInfoDTO> selectGmtSignList() throws SQLException;

	// 지청장 서명, 직인정보 이벤트가 발생된 것을 작업중 변경
	public void updateGmtSealSignIdling() throws SQLException;

	// 지청장 서명, 직인정보 이벤트 발생된 것을 작업 완료
	public void updateSealSignIfFinish() throws SQLException;


}
