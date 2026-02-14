package com.vecs.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
import com.vecs.mapper.GicomsMapper;
import com.vecs.service.GicomsCertNoService;

import lombok.extern.slf4j.Slf4j;



@Service
@Slf4j
public class GicomsCertNoServiceImpl implements  GicomsCertNoService{

	@Autowired
	private GicomsMapper gicomsMapper;

	@Transactional(transactionManager = "gicomsTransactionManager")

	@Override
	public List<CertDTO> selectCertCodeList() throws SQLException {
		// Gicoms에서 인쇄 이벤트가 발생
		List<CertDTO> selectCertCodeList = new ArrayList<CertDTO>();
		selectCertCodeList = gicomsMapper.selectCertCodeList();
		log.info("60초마다 Job 실행==>" );
		return selectCertCodeList;
	}

	@Override
	public void updateCertCodeIdling() throws SQLException {
		// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 또는 작업 완료로 변경
		gicomsMapper.updateCertCodeIdling();

	}

	@Override
	public void updateCertCodeFinish() throws SQLException {
		// Gicoms에서 인쇄 이벤트가 발생된 것을 작업중 또는 작업 완료로 변경
		gicomsMapper.updateCertCodeFinish();

	}

	@Override
	public CertDTO selectCertCodeTCOM(CertDTO certDTO) throws SQLException {
		//  임시안전관리적합증서
		CertDTO certDTOTCOM = new CertDTO();
		certDTOTCOM = gicomsMapper.selectCertCodeTCOM(certDTO);
		return certDTOTCOM;

	}

	@Override
	public CertDTO selectCertCodeTMGM(CertDTO certDTO) throws SQLException {
		//  임시선박안전관리증서
		CertDTO certDTOTGMT = new CertDTO();
		certDTOTGMT = gicomsMapper.selectCertCodeTMGM(certDTO);
		return certDTOTGMT;
	}

	@Override
	public CertDTO selectCertCodeTSEC(CertDTO certDTO) throws SQLException {
		//  임시국제선박보안증서
		CertDTO certDTOTSEC = new CertDTO();
		certDTOTSEC = gicomsMapper.selectCertCodeTSEC(certDTO);
		return certDTOTSEC;
	}

	@Override
	public CertDTO selectCertCodeCOMP(CertDTO certDTO) throws SQLException {
		//  안전관리적합증서
		CertDTO certDTOCOMP = new CertDTO();
		certDTOCOMP = gicomsMapper.selectCertCodeCOMP(certDTO);
		return certDTOCOMP;
	}

	@Override
	public CertDTO selectCertCodeMGMT(CertDTO certDTO) throws SQLException {
		//  선박안전관리증서
		CertDTO certDTOMGMT = new CertDTO();
		certDTOMGMT = gicomsMapper.selectCertCodeMGMT(certDTO);
		return certDTOMGMT;
	}

	@Override
	public CertDTO selectCertCodeSECU(CertDTO certDTO) throws SQLException {
		//  국제선박보안증서
		CertDTO certDTOSECU = new CertDTO();
		certDTOSECU = gicomsMapper.selectCertCodeSECU(certDTO);
		return certDTOSECU;
	}

	@Override
	public CsrDTO selectGmtIspsCsr(CertDTO certDTO) throws SQLException {
		//  선박이력기록부 마스터
		CsrDTO csrDTO = new CsrDTO();
		csrDTO = gicomsMapper.selectGmtIspsCsr(certDTO);
		return csrDTO;
	}

	@Override
	public CertDTO selectCertCodeCTSR(CertDTO certDTO) throws SQLException {
		//  선박이력기록부
		CertDTO certDTOSECU = new CertDTO();
		certDTOSECU = gicomsMapper.selectCertCodeCTSR(certDTO);
		return certDTOSECU;
	}

	@Override
	public CertShipDTO selectGmtShipMaster(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO certShipDTO = new CertShipDTO();
		certShipDTO = gicomsMapper.selectGmtShipMaster(certDTO);
		return certShipDTO;
	}

	@Override
	public CertShipDTO selectGmtOuterShipMaster(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO certShipDTO = new CertShipDTO();
		certShipDTO = gicomsMapper.selectGmtOuterShipMaster(certDTO);
		return certShipDTO;
	}

	@Override
	public CertShipDTO selectGmtOuterShipMasterCsr(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO certShipDTO = new CertShipDTO();
		certShipDTO = gicomsMapper.selectGmtOuterShipMasterCsr(certDTO);
		return certShipDTO;
	}

	@Override
	public CmpMasterDTO selectGmtCompanyMaster(CertDTO certDTO) throws SQLException {
		//  회사정보
		CmpMasterDTO companyMasterDTO = new CmpMasterDTO();
		companyMasterDTO = gicomsMapper.selectGmtCompanyMaster(certDTO);
		return companyMasterDTO;
	}


	@Override
	public  CertMasterDTO selectCertMaster(CertDTO certDTO) throws SQLException {
		//  증서 Master
		CertMasterDTO certMasterDTO = new CertMasterDTO();
		certMasterDTO = gicomsMapper.selectCertMaster(certDTO);
		return certMasterDTO;
	}

	@Override
	public  List<CertMasterDTO> extraSelectCertMaster(CertDTO certDTO) throws SQLException {
		//  증서 Master
		List<CertMasterDTO> certMasterDTO = new ArrayList<CertMasterDTO>();
		certMasterDTO = gicomsMapper.extraSelectCertMaster(certDTO);
		return certMasterDTO;
	}

	@Override
	public  List<CertMasterDTO> selectCertMasterList(CertDTO certDTO) throws SQLException {
		//  증서 Master
		List<CertMasterDTO> certMasterDTO = new ArrayList<CertMasterDTO>();
		certMasterDTO = gicomsMapper.selectCertMasterList(certDTO);
		return certMasterDTO;
	}

	@Override
	public CertCompanyDTO selectCertCompany(CertDTO certDTO) throws SQLException {
		//  회사 Master
		CertCompanyDTO CmpDTO = new CertCompanyDTO();
		CmpDTO = gicomsMapper.selectCertCompany(certDTO);
		return CmpDTO;
	}

	@Override
	public List<CertCompanyDTO> extraSelectCertCompany(CertDTO certDTO) throws SQLException {
		//  회사 Master
		List<CertCompanyDTO> CmpList = new ArrayList<CertCompanyDTO>();
		CmpList = gicomsMapper.extraSelectCertCompany(certDTO);
		return CmpList;
	}

	@Override
	public CertDtlDTO selectCertDtl(CertDTO certDTO) throws SQLException {
		//  회사 상세 정보
		CertDtlDTO certDtlDTO = new CertDtlDTO();
		certDtlDTO = gicomsMapper.selectCertDtl(certDTO);
		return certDtlDTO;
	}

	@Override
	public CertShipDTO selectCertShip(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO shipDTO = new CertShipDTO();
		shipDTO = gicomsMapper.selectCertShip(certDTO);
		return shipDTO;
	}

	@Override
	public CertShipDTO selectCertShipIsps(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO shipDTO = new CertShipDTO();
		shipDTO = gicomsMapper.selectCertShipIsps(certDTO);
		return shipDTO;
	}

	@Override
	public CertShipDTO selectOuterCertShip(CertDTO certDTO) throws SQLException {
		//  선박정보
		CertShipDTO shipDTO = new CertShipDTO();
		shipDTO = gicomsMapper.selectOuterCertShip(certDTO);
		return shipDTO;
	}

	@Override
	public List<CertShipDTO> extraSelectCertShip(CertDTO certDTO) throws SQLException {
		//  선박정보
		List<CertShipDTO> extraShipList = new ArrayList<CertShipDTO>();
		extraShipList = gicomsMapper.extraSelectCertShip(certDTO);
		return extraShipList;
	}

	@Override
	public List<CertShipDTO> selectCertShipList(CertDTO certDTO) throws SQLException {
		//  선박정보
		List<CertShipDTO> shipList = new ArrayList<CertShipDTO>();
		shipList = gicomsMapper.selectCertShipList(certDTO);
		return shipList;
	}

	@Override
	public CmpMasterDTO selectCmpMaster(CertDTO certDTO) throws SQLException {
		//  선박회사정보
		CmpMasterDTO cmpMasterDTO = new CmpMasterDTO();
		cmpMasterDTO = gicomsMapper.selectCmpMaster(certDTO);
		return cmpMasterDTO;
	}

	@Override
	public List<CmpMasterDTO> selectCmpMasterList(CertDTO certDTO) throws SQLException {
		//  선박회사정보리스트
		List<CmpMasterDTO> list = new ArrayList<CmpMasterDTO>();
		list = gicomsMapper.selectCmpMasterList(certDTO);
		return list;
	}

	@Override
	public CmpMasterDTO selectOuterCmpMaster(CertDTO certDTO) throws SQLException {
		//  선박회사정보
		CmpMasterDTO cmpMasterDTO = new CmpMasterDTO();
		cmpMasterDTO = gicomsMapper.selectOuterCmpMaster(certDTO);
		return cmpMasterDTO;
	}

	@Override
	public List<CmpMasterDTO> extraSelectOuterCmpMaster(CertDTO certDTO) throws SQLException {
		//  선박회사정보
		List<CmpMasterDTO> list = new ArrayList<CmpMasterDTO>();
		list = gicomsMapper.extraSelectOuterCmpMaster(certDTO);
		return list;
	}

	@Override
	public CertInternationalMasterDTO selectCertInternationalMaster(CertDTO certDTO) throws SQLException {
		//  국제보안증서 2,3,4페이지 추가정보 조회
		CertInternationalMasterDTO certInternationalMasterDTO = new CertInternationalMasterDTO();
		certInternationalMasterDTO = gicomsMapper.selectCertInternationalMaster(certDTO);
		return certInternationalMasterDTO;
	}

	@Override
	public List<CertInternationalMasterDTO> extraSelectCertInternationalMaster(CertDTO certDTO) throws SQLException {
		//  국제보안증서 2,3,4페이지 추가정보 조회
		List<CertInternationalMasterDTO> list = new ArrayList<CertInternationalMasterDTO>();
		list = gicomsMapper.extraSelectCertInternationalMaster(certDTO);
		return list;
	}

	@Override
	public void insertMsg(MmsContentsInfoDTO mmsContentsInfoDTO) {
		gicomsMapper.insertMsg(mmsContentsInfoDTO);
	}

	@Override
	public void insertMms(MmsContentsInfoDTO mmsContentsInfoDTO) {
		gicomsMapper.insertMms(mmsContentsInfoDTO);
	}

	@Override
	public MmsContentsInfoDTO selectMmsContentsInfoSeq() {
		// TODO Auto-generated method stub
		return gicomsMapper.selectMmsContentsInfoSeq();
	}

	@Override
	public MmsContentsInfoDTO selectNrmsgSeq() {
		return gicomsMapper.selectNrmsgSeq();
	}

	@Override
	public List<GmtSealInfoDTO> selectGmtSealList() throws SQLException {
		return gicomsMapper.selectGmtSealList();
	}

	@Override
	public List<GmtSealInfoDTO> selectGmtSignList() throws SQLException {
		return gicomsMapper.selectGmtSignList();
	}

	@Override
	public void updateGmtSealSignIdling() throws SQLException {
		gicomsMapper.updateGmtSealSignIdling();
	}

	@Override
	public void updateSealSignIfFinish() throws SQLException {
		gicomsMapper.updateSealSignIfFinish();

	}




}
