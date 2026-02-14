package com.vecs.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vecs.domain.CertCompanyDTO;
import com.vecs.domain.CertDTO;
import com.vecs.domain.CertInternationalMasterDTO;
import com.vecs.domain.CertMasterDTO;
import com.vecs.domain.CertShipDTO;
import com.vecs.domain.CmpMasterDTO;
import com.vecs.domain.CsrDTO;
import com.vecs.domain.GmtSealInfoDTO;
import com.vecs.domain.MmsContentsInfoDTO;
import com.vecs.mapper.IntMapper;
import com.vecs.service.IntCertNoService;

import lombok.extern.slf4j.Slf4j;

@Service
@Primary
@Slf4j
public class IntCertNoServiceImpl implements  IntCertNoService{

	@Autowired
	private IntMapper intMapper;

	@Transactional(transactionManager = "transactionManager")


	@SuppressWarnings("unchecked")
	@Override
	public void mergeDataIfProcess(Map<String, Object> hashMap) throws SQLException {

		log.info("60초마다 Job 실행==>" );

		// 인쇄정보 내부/외부로 연동
		List<CertDTO> certNoIntList = new ArrayList<CertDTO>();
		certNoIntList = (ArrayList<CertDTO>) hashMap.get("certNoIntList") ;

		// 	CertMaster 리스트
		List<CertMasterDTO> certMasterList = new ArrayList<CertMasterDTO>();
		certMasterList = (ArrayList<CertMasterDTO>) hashMap.get("certMasterList") ;

		// 	CERT COMPANY 리스트
		List<CertCompanyDTO> certComapnyList = new ArrayList<CertCompanyDTO>();
		certComapnyList = (ArrayList<CertCompanyDTO>) hashMap.get("certComapnyList") ;

		// 	CertDetail 리스트
//		List<CertDtlDTO> certDtlList = new ArrayList<CertDtlDTO>();
//		certDtlList = (ArrayList<CertDtlDTO>) hashMap.get("certDtlList") ;

		// 	CERT SHIP 리스트
		List<CertShipDTO> certShipList = new ArrayList<CertShipDTO>();
		certShipList = (ArrayList<CertShipDTO>) hashMap.get("certShipList") ;

		List<CertShipDTO> filtered = certShipList.stream()
			    .filter(dto -> Objects.nonNull(dto) && Objects.nonNull(dto.getCertCode()))
			    .filter(dto -> !dto.getCertCode().trim().isEmpty())
			    .collect(Collectors.toList());



		// 	CmpMaster 리스트
		List<CmpMasterDTO> cmpMasterList = new ArrayList<CmpMasterDTO>();
		cmpMasterList = (ArrayList<CmpMasterDTO>) hashMap.get("cmpMasterList") ;

		// 	CmpOuterMaster 리스트
		List<CmpMasterDTO> cmpOuterMasterList = new ArrayList<CmpMasterDTO>();
		cmpOuterMasterList = (ArrayList<CmpMasterDTO>) hashMap.get("cmpOuterMasterList") ;

//		// 	gmtCompanyMaster 리스트
		List<CmpMasterDTO> gmtCompanyMaster = new ArrayList<CmpMasterDTO>();
		gmtCompanyMaster = (ArrayList<CmpMasterDTO>) hashMap.get("gmtCompanyMaster") ;

		// 	gmtCertInternational 리스트
		List<CertInternationalMasterDTO> gmtCertInternationalList = new ArrayList<CertInternationalMasterDTO>();
		gmtCertInternationalList = (ArrayList<CertInternationalMasterDTO>) hashMap.get("gmtCertInternationalList") ;

		// 	gmtShipMaster 리스트
		List<CertShipDTO> gmtShipMaster = new ArrayList<CertShipDTO>();
		gmtShipMaster = (ArrayList<CertShipDTO>) hashMap.get("gmtShipMaster") ;

		// 	gmtOuterShipMaster 리스트
		List<CertShipDTO> gmtOuterShipMaster = new ArrayList<CertShipDTO>();
		gmtOuterShipMaster = (ArrayList<CertShipDTO>) hashMap.get("gmtOuterShipMaster") ;

		// 	gmtIspsCsr 리스트
		List<CsrDTO> gmtIspsCsr = new ArrayList<CsrDTO>();
		gmtIspsCsr = (ArrayList<CsrDTO>) hashMap.get("gmtIspsCsr") ;


		// 	ExtraCertMaster 리스트
		List<CertMasterDTO> extraCertMasterList = new ArrayList<CertMasterDTO>();
		extraCertMasterList = (ArrayList<CertMasterDTO>) hashMap.get("extraCertMasterList") ;

		// 	ExtraCertMaster 리스트
		List<CertCompanyDTO> extraCertComapnyList = new ArrayList<CertCompanyDTO>();
		extraCertComapnyList = (ArrayList<CertCompanyDTO>) hashMap.get("extraCertComapnyList") ;

		// 	EXTRA CERT SHIP 리스트
		List<CertShipDTO> extraCertShipList = new ArrayList<CertShipDTO>();
		extraCertShipList = (ArrayList<CertShipDTO>) hashMap.get("extraCertShipList") ;

		// 	EXTRA COMPANY_OUTER_LIST 리스트
		List<CmpMasterDTO> extraCmpOuterMasterList = new ArrayList<CmpMasterDTO>();
		cmpOuterMasterList = (ArrayList<CmpMasterDTO>) hashMap.get("extraCmpOuterMasterList") ;

		// 	gmtCertInternational 리스트
		List<CertInternationalMasterDTO> extraCertInternationalList = new ArrayList<CertInternationalMasterDTO>();
		extraCertInternationalList = (ArrayList<CertInternationalMasterDTO>) hashMap.get("extraCertInternationalList") ;



		if(certMasterList!=null && certMasterList.size()> 0)
			intMapper.mergeCertMasterList(certMasterList);

		if(certComapnyList!=null && certComapnyList.size()> 0)
			intMapper.mergeCertCompanyList(certComapnyList);

//		if(certDtlList.size()> 0)
//			intCertNoService.mergeCertDtlList(certDtlList);

		if(filtered!=null && filtered.size()> 0)
			intMapper.mergeCertShipList(filtered);

		if(cmpMasterList!=null && cmpMasterList.size()> 0)
			intMapper.mergeCmpMasterList(cmpMasterList);

		if(cmpOuterMasterList!=null && cmpOuterMasterList.size()> 0)
			intMapper.mergeCmpOuterMasterList(cmpOuterMasterList);

		if(gmtCertInternationalList!=null && gmtCertInternationalList.size()> 0)
			intMapper.mergeCertInternationalList(gmtCertInternationalList);

//		// GMT_COMPANY_MASTER
		if(gmtCompanyMaster!=null && gmtCompanyMaster.size()> 0)
			intMapper.mergeGmtCompanyMaster(gmtCompanyMaster);

//		// GMT_SHIP_MASTER
		if(gmtShipMaster!=null && gmtShipMaster.size()> 0)
			intMapper.mergeGmtShipMaster(gmtShipMaster);

//		// GMT_OUTER_SHIP_MASTER
		if(gmtOuterShipMaster!=null && gmtOuterShipMaster.size()> 0)
			intMapper.mergeOuterGmtShipMaster(gmtOuterShipMaster);

//		// GMT_ISPS_CSR
		if(gmtIspsCsr!=null && gmtIspsCsr.size()> 0)
			intMapper.mergeGmtIspsCsr(gmtIspsCsr);

		if(extraCertMasterList!=null && extraCertMasterList.size()> 0)
			intMapper.mergeCertMasterList(extraCertMasterList);

		if(extraCertComapnyList!=null && extraCertComapnyList.size()> 0)
			intMapper.mergeCertCompanyList(extraCertComapnyList);

		if(extraCertShipList!=null && extraCertShipList.size()> 0)
			intMapper.mergeOuterCertShipList(extraCertShipList);

		if(extraCmpOuterMasterList!=null && extraCmpOuterMasterList.size()> 0)
			intMapper.mergeCmpOuterMasterList(extraCmpOuterMasterList);

		if(extraCertInternationalList!=null && extraCertInternationalList.size()> 0)
			intMapper.mergeCertInternationalList(extraCertInternationalList);

		if(certNoIntList.size() > 0 ) {

			intMapper.insertCertNoList(certNoIntList);
			intMapper.insertIntList(certNoIntList);

			for(int i =0; i < certNoIntList.size(); i++) {
				CertDTO insertIntCertNoExt = new CertDTO();
				insertIntCertNoExt = (CertDTO) certNoIntList.get(i);
				/*
				 * 신청인 정보를 기준 (이름, 이메일, 전화번호) 동일: 신청자 고유번호
				 * 미 존재 하면  INSERT 하면서 SEQ를 얻어온다.
				 * 신청인 이름이 존재하고 연락처가 존재 하는 경우만 정보를 입력한다.
				 *
				 */

				if(insertIntCertNoExt.getDpName() != null &&(insertIntCertNoExt.getDpEmail() != null || insertIntCertNoExt.getDpPhone() != null )) {
					CertDTO dpInfo = new CertDTO();
					// 내부DB에서 연락처 존재 유무 조회
					dpInfo = intMapper.selectApplcntInnb(insertIntCertNoExt);

					if(dpInfo!=null) {
						// 기존 신청자 (동일 이름, 전화번호 이메일 존재)
						insertIntCertNoExt.setApplcntInnb(dpInfo.getApplcntInnb());
					} else {
						// 신규 신청자
						intMapper.insertApplcntInnb(insertIntCertNoExt);
					}
					// 기존 정보에 연락처 update
					intMapper.updateApplcntInnb(insertIntCertNoExt);
				}


				intMapper.insertCertNoExt(insertIntCertNoExt);
				intMapper.insertExt(insertIntCertNoExt);
			}
		}


		// TODO Auto-generated method stub

	}

	@Override
	public List<MmsContentsInfoDTO> selectMmsDataList() throws SQLException {

		List<MmsContentsInfoDTO> selectMmsDataList = new ArrayList<MmsContentsInfoDTO>();

		selectMmsDataList = intMapper.selectMmsDataList();
		// TODO Auto-generated method stub
		return selectMmsDataList;
	}

	@Override
	public void updateMsgStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException {
		intMapper.updateMsgStsIdling(mmsContentsInfoDTO);

	}

	@Override
	public void updateMmsStsIdling(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException {
		intMapper.updateMmsStsIdling(mmsContentsInfoDTO);

	}

	@Override
	public void updateMsgIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException {
		intMapper.updateMsgIfFinish(mmsContentsInfoDTO);

	}

	@Override
	public void updateMmsIfFinish(MmsContentsInfoDTO mmsContentsInfoDTO) throws SQLException {
		intMapper.updateMmsIfFinish(mmsContentsInfoDTO);

	}

	@SuppressWarnings("unchecked")
	@Override
	public void mergeSealSignIfProcess(Map<String, Object> hashMap) throws SQLException, InterruptedException {
		log.info(" Seal Info 60초마다 Job 실행==>" );

		// GICOMS|PORT MIS 에서 지청장 직인정보 List
		List<GmtSealInfoDTO> gmtSealList = new ArrayList<GmtSealInfoDTO>();

		// GICOMS|PORT MIS 에서 지청장 서명정보 List
		List<GmtSealInfoDTO> gmtSignList = new ArrayList<GmtSealInfoDTO>();

		gmtSealList = (ArrayList<GmtSealInfoDTO>) hashMap.get("gmtSealList") ;

		gmtSignList = (ArrayList<GmtSealInfoDTO>) hashMap.get("gmtSignList") ;

		if(gmtSealList!=null && gmtSealList.size()> 0) {
			intMapper.mergeGmtSealList(gmtSealList);
		}

		Thread.sleep(5000);


		if(gmtSignList!=null && gmtSignList.size()> 0) {
			intMapper.mergeGmtSignList(gmtSignList);
		}


	}

	@Override
	public List<GmtSealInfoDTO> selectVecsSealList() throws SQLException {
		return intMapper.selectVecsSealList();
	}

	@Override
	public List<GmtSealInfoDTO> selectVecsSignList() throws SQLException {
		return intMapper.selectVecsSignList();
	}

	@Override
	public void updateVecsSealIdling() throws SQLException {
		intMapper.updateVecsSealIdling();

	}

	@Override
	public void updateVecsSignIdling() throws SQLException {
		intMapper.updateVecsSignIdling();

	}

	@Override
	public void updateSealIfFinish() throws SQLException {
		intMapper.updateSealIfFinish();

	}

	@Override
	public void updateSignIfFinish() throws SQLException {
		intMapper.updateSignIfFinish();

	}

}
