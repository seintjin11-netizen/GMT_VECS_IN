package com.vecs.job;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import com.vecs.domain.CertCompanyDTO;
import com.vecs.domain.CertDTO;
import com.vecs.domain.CertDtlDTO;
import com.vecs.domain.CertInternationalMasterDTO;
import com.vecs.domain.CertMasterDTO;
import com.vecs.domain.CertShipDTO;
import com.vecs.domain.CmpMasterDTO;
import com.vecs.domain.CsrDTO;
import com.vecs.service.GicomsCertNoService;
import com.vecs.service.IntCertNoService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
/*
 *
 */
public class GetGicomsCertJob extends QuartzJobBean {


	@Autowired
	private GicomsCertNoService gicomsCertNoService;

	@Autowired
	private IntCertNoService intCertNoService;


	@Override
	protected void executeInternal(JobExecutionContext context) throws JobExecutionException  {


		// GICOMS에서 인쇄이벤트 발생 List
		List<CertDTO> certNoGicomsList = new ArrayList<CertDTO>();

		// 인쇄정보 내부/외부로 연동
		List<CertDTO> certNoIntList = new ArrayList<CertDTO>();

		// 	CertMaster 리스트
		List<CertMasterDTO> certMasterList = new ArrayList<CertMasterDTO>();

		// 	CertMaster 리스트
		List<CertMasterDTO> extraCertMasterList = new ArrayList<CertMasterDTO>();

		// 	CERT COMPANY 리스트
		List<CertCompanyDTO> certComapnyList = new ArrayList<CertCompanyDTO>();

		// 	CERT COMPANY 리스트
		List<CertCompanyDTO> extraCertComapnyList = new ArrayList<CertCompanyDTO>();

		// 	CertDetail 리스트
		List<CertDtlDTO> certDtlList = new ArrayList<CertDtlDTO>();

		// 	CERT SHIP 리스트
		List<CertShipDTO> certShipList = new ArrayList<CertShipDTO>();

		// 	CERT SHIP 리스트
		List<CertShipDTO> certOuterShipList = new ArrayList<CertShipDTO>();

		// 	CERT SHIP 리스트
		List<CertShipDTO> extraCertShipList = new ArrayList<CertShipDTO>();

		// 	CmpMaster 리스트
		List<CmpMasterDTO> cmpMasterList = new ArrayList<CmpMasterDTO>();

		// 	CmpOuterMaster 리스트
		List<CmpMasterDTO> cmpOuterMasterList = new ArrayList<CmpMasterDTO>();

		// 	CmpOuterMaster 리스트
		List<CmpMasterDTO> extraCmpOuterMasterList = new ArrayList<CmpMasterDTO>();

		// 	gmtCertInternationalList 리스트
		List<CertInternationalMasterDTO> gmtCertInternationalList = new ArrayList<CertInternationalMasterDTO>();

		// 	gmtCertInternationalList 리스트
		List<CertInternationalMasterDTO> extraCertInternationalList = new ArrayList<CertInternationalMasterDTO>();

		// 	gmtCompanyMaster 리스트
		List<CmpMasterDTO> gmtCompanyMaster = new ArrayList<CmpMasterDTO>();

		// 	gmtShipMaster 리스트
		List<CertShipDTO> gmtShipMaster = new ArrayList<CertShipDTO>();

		// 	gmtOuterShipMaster 리스트
		List<CertShipDTO> gmtOuterShipMaster = new ArrayList<CertShipDTO>();

		// 	gmtIspsCsr 리스트
		List<CsrDTO> gmtIspsCsr = new ArrayList<CsrDTO>();

		try {

			// GICOMS에서 발행한 문서 LIST
			certNoGicomsList = gicomsCertNoService.selectCertCodeList();

			if(certNoGicomsList.size() > 0 ) {

				/*
				 *  상태 변경 (IFCONFIG (N -> I)
				 */


				gicomsCertNoService.updateCertCodeIdling();

				for(int i =0; i < certNoGicomsList.size(); i++) {
					// GICOMS 발행문서 gicomsCertNo
					CertDTO gicomsCertNo = new CertDTO();

					// 내부AP로 IF 받을 문서 intCertNo
					CertDTO intCertNo = new CertDTO();

					//CertDtl
					CertDtlDTO certDtlDTO = new CertDtlDTO();

					//CertMaster
					CertMasterDTO certMasterDTO = new CertMasterDTO();

					//CertShip
					CertShipDTO certShipDTO = new CertShipDTO();

					//CertCompany
					CertCompanyDTO certCompanyDTO = new CertCompanyDTO();

					//Company Master
					CmpMasterDTO cmpMasterDTO = new CmpMasterDTO();

					//Company Master
					CertInternationalMasterDTO certInternationalMasterDTO = new CertInternationalMasterDTO();

					//Company OUTER Master
					CmpMasterDTO cmpOuterMasterDTO = new CmpMasterDTO();

					//GMT_ISPS_CSR
					CsrDTO csrDTO = new CsrDTO();

					gicomsCertNo = (CertDTO) certNoGicomsList.get(i);
					/*
					 * GICOMS용 certNo 정보 내부용 certNo 정보로 복사
					 */
					BeanUtils.copyProperties(intCertNo, gicomsCertNo);

					/** 안전관리적합증서 출력팝업  이전 문서 가져오기 */
					if("COMP".equals(gicomsCertNo.getEdycKnd())) {

						intCertNo = gicomsCertNoService.selectCertCodeCOMP(gicomsCertNo);
						if (intCertNo == null)
							 continue;
						/*
						 * GMT_CERT_MASTER 중간관리자를 모두 찾기 위하여.. 이전의 증서 지금의 CERT_CODE 작은놈
						 * GMT_CERT_COMPANY 이하의 모든 증서의 COMPANY_CODE를 찾아온다.
						 * GMT_CERT_DETAIL
						 *
						 */
						certMasterDTO = gicomsCertNoService.selectCertMaster(gicomsCertNo);
						certMasterList.add(certMasterDTO);

						certCompanyDTO = gicomsCertNoService.selectCertCompany(gicomsCertNo);
						certComapnyList.add(certCompanyDTO);

						// 이전의 증서 정보를 가져온다.
						extraCertMasterList.addAll(gicomsCertNoService.extraSelectCertMaster(gicomsCertNo));
						// 이전 증서의 company master 정보를 가져온다.
						extraCertComapnyList.addAll(gicomsCertNoService.extraSelectCertCompany(gicomsCertNo));

						certDtlDTO = gicomsCertNoService.selectCertDtl(gicomsCertNo);
						certDtlList.add(certDtlDTO);

					}
					/** 선박안전관리증서 출력팝업  이전 문서 가져오기 */
					else if("MGMT".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeMGMT(gicomsCertNo);

						if (intCertNo == null)
							 continue;
						/*
						 * GMT_CERT_MASTER : 중간관리자를 모두 찾기 위하여.. 이전의 증서 지금의 CERT_CODE 작은놈
						 * GMT_CERT_SHIP
						 * GMT_COMPANY_MASTER
						 * GMT_SHIP_MASTER
						 */
						certMasterList = gicomsCertNoService.selectCertMasterList(gicomsCertNo);

						certShipList = gicomsCertNoService.selectCertShipList(gicomsCertNo);

						cmpMasterList= gicomsCertNoService.selectCmpMasterList(gicomsCertNo);

						certShipDTO = gicomsCertNoService.selectGmtShipMaster(gicomsCertNo);
						gmtShipMaster.add(certShipDTO);


					}
					/** 임시안전관리적합증서 출력팝업 */
					else if("TCOM".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeTCOM(gicomsCertNo);

						if (intCertNo == null)
							 continue;

						/*
						 * GMT_CERT_MASTER
						 * GMT_CERT_COMPANY
						 *
						 */
						certMasterDTO = gicomsCertNoService.selectCertMaster(gicomsCertNo);
						certMasterList.add(certMasterDTO);

						certCompanyDTO = gicomsCertNoService.selectCertCompany(gicomsCertNo);
						certComapnyList.add(certCompanyDTO);

					}
					/** 임시선박안전관리증서 출력팝업 */
					else if("TMGM".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeTMGM(gicomsCertNo);

						if (intCertNo == null)
							 continue;
						/*
						 * GMT_CERT_MASTER
						 * GMT_CERT_SHIP
						 * GMT_COMPANY_MASTER
						 * GMT_SHIP_MASTER
						 */
						certMasterDTO = gicomsCertNoService.selectCertMaster(gicomsCertNo);
						certMasterList.add(certMasterDTO);

						certShipDTO = gicomsCertNoService.selectCertShip(gicomsCertNo);
						certShipList.add(certShipDTO);

						certShipDTO = gicomsCertNoService.selectGmtShipMaster(gicomsCertNo);
						gmtShipMaster.add(certShipDTO);

						cmpMasterDTO= gicomsCertNoService.selectCmpMaster(gicomsCertNo);
						cmpMasterList.add(cmpMasterDTO);



					}
					/** 임시국제선박보안증서 출력팝업 */
					else if("TSEC".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeTSEC(gicomsCertNo);

						if (intCertNo == null)
							 continue;

						/*
						 * GMT_CERT_MASTER
						 * GMT_OUTER_SHIP_MASTER
						 * GMT_OUTER_COMPANY_MASTER
						 *
						 */

						// GMT_CERT_SHIP
						certShipDTO = gicomsCertNoService.selectCertShipIsps(gicomsCertNo);
						certShipList.add(certShipDTO);

						// GMT_CERT_MASTER
						certMasterDTO = gicomsCertNoService.selectCertMaster(gicomsCertNo);
						certMasterList.add(certMasterDTO);

						// GMT_OUTER_SHIP_MASTER
						certShipDTO = gicomsCertNoService.selectOuterCertShip(gicomsCertNo);
						certOuterShipList.add(certShipDTO);

						// GMT_OUTER_SHIP_MASTER
						certShipDTO = gicomsCertNoService.selectGmtOuterShipMaster(gicomsCertNo);
						gmtOuterShipMaster.add(certShipDTO);


						cmpOuterMasterDTO= gicomsCertNoService.selectOuterCmpMaster(gicomsCertNo);
						cmpOuterMasterList.add(cmpOuterMasterDTO);

					}
					/** 국제선박보안증서 출력팝업 이전 문서 가져오기 */
					else if("SECU".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeSECU(gicomsCertNo);

						if (intCertNo == null)
							 continue;
						/*  //GMT_CERT_SHIP isps 에서 가져와야함
						 * GMT_CERT_MASTER 이전 모든문서
						 * GMT_OUTER_SHIP_MASTER
						 * GMT_OUTER_COMPANY_MASTER
						 * GMT_CERT_INTERNATIONAL 이전 모든문서
						 *
						 */

						// GMT_CERT_SHIP
						certShipDTO = gicomsCertNoService.selectCertShipIsps(gicomsCertNo);
						certShipList.add(certShipDTO);

						certMasterDTO = gicomsCertNoService.selectCertMaster(gicomsCertNo);
						certMasterList.add(certMasterDTO);

						// 이전의 증서 정보를 가져온다.
						extraCertMasterList.addAll(gicomsCertNoService.extraSelectCertMaster(gicomsCertNo));

						certShipDTO = gicomsCertNoService.selectOuterCertShip(gicomsCertNo);
						certOuterShipList.add(certShipDTO);

						// GMT_OUTER_SHIP_MASTER
						certShipDTO = gicomsCertNoService.selectGmtOuterShipMaster(gicomsCertNo);
						gmtOuterShipMaster.add(certShipDTO);

						cmpOuterMasterDTO= gicomsCertNoService.selectOuterCmpMaster(gicomsCertNo);
						cmpOuterMasterList.add(cmpOuterMasterDTO);

						//GMT_CERT_INTERNATIONAL
						certInternationalMasterDTO = gicomsCertNoService.selectCertInternationalMaster(gicomsCertNo);
						gmtCertInternationalList.add(certInternationalMasterDTO);

						// EXTRA GMT_CERT_MASTER
						extraCertMasterList.addAll(gicomsCertNoService.extraSelectCertMaster(gicomsCertNo));

						// EXTRA GMT_SHIP_MASTER
						extraCertShipList.addAll(gicomsCertNoService.extraSelectCertShip(gicomsCertNo));

						// EXTRA GMT_OUTER_COMPANY_MASTER
						extraCmpOuterMasterList.addAll(gicomsCertNoService.extraSelectOuterCmpMaster(gicomsCertNo));

						// EXTRA GMT_CERT_INTERNATIONAL
						extraCertInternationalList.addAll(gicomsCertNoService.extraSelectCertInternationalMaster(gicomsCertNo));

					}

					/** 선박이력기록부 */
					else if("CTSR".equals(gicomsCertNo.getEdycKnd())) {
						intCertNo = gicomsCertNoService.selectCertCodeCTSR(gicomsCertNo);

						if (intCertNo == null)
							 continue;

						/*
						 * GMT_OUTER_COMPANY_MASTER
						 * GMT_OUTER_SHIP_MASTER
						 * GMT_ISPS_CSR
						 *
						 */

						// GMT_OUTER_COMPANY_MASTER
						cmpMasterDTO= gicomsCertNoService.selectGmtCompanyMaster(gicomsCertNo);
						gmtCompanyMaster.add(cmpMasterDTO);

						// GMT_OUTER_SHIP_MASTER
						certShipDTO = gicomsCertNoService.selectGmtOuterShipMasterCsr(gicomsCertNo);
						gmtOuterShipMaster.add(certShipDTO);


						// GMT_ISPS_CSR
						csrDTO= gicomsCertNoService.selectGmtIspsCsr(gicomsCertNo);
						gmtIspsCsr.add(csrDTO);

					}

					intCertNo.setEdycKnd(gicomsCertNo.getEdycKnd());
					intCertNo.setIssuSysCode(gicomsCertNo.getIssuSysCode());
					intCertNo.setOrgCode(gicomsCertNo.getOrgCode());
					certNoIntList.add(intCertNo);

				}

				Map<String, Object> map = new HashMap<String, Object>();
				// 인쇄정보 내부/외부로 연동
				map.put("certNoIntList", 	certNoIntList);
				// CertMaster 리스트
				map.put("certMasterList", 	certMasterList);
				// CERT COMPANY 리스트
				map.put("certComapnyList", 	certComapnyList);
				// CertDetail 리스트
				map.put("certDtlList", 		certDtlList);
				// CERT SHIP 리스트
				map.put("certShipList", 	certShipList);
				// CERT OUTER SHIP 리스트
				map.put("certOuterShipList", 	certOuterShipList);
				// CmpMaster 리스트
				map.put("cmpMasterList", 	cmpMasterList);
				// cmpOuterMasterList 리스트
				map.put("cmpOuterMasterList", 		cmpOuterMasterList);
				// gmtCertInternationalList 리스트
				map.put("gmtCertInternationalList", gmtCertInternationalList);
				// GmtCompanyMaster 리스트
				map.put("gmtCompanyMaster", gmtCompanyMaster);
				// gmtShipMaster 리스트
				map.put("gmtShipMaster",	gmtShipMaster);
				// gmtOuterShipMaster 리스트
				map.put("gmtOuterShipMaster",	gmtOuterShipMaster);
				// gmtIspsCsr 리스트
				map.put("gmtIspsCsr",		gmtIspsCsr);

				// ExtraCertMaster 리스트
				map.put("extraCertMasterList", 	extraCertMasterList);
				// EXTRA CERT COMPANY 리스트
				map.put("extraCertComapnyList", 	extraCertComapnyList);
				// extraCertShipList 리스트
				map.put("extraCertShipList", 	extraCertShipList);
				// cmpOuterMasterList 리스트
				map.put("extraCmpOuterMasterList", 	extraCmpOuterMasterList);
				// extraCertInternationalList 리스트
				map.put("extraCertInternationalList", 	extraCertInternationalList);

				intCertNoService.mergeDataIfProcess(map);
				/*
				 *  상태 변경 (IFCONFIG (I -> F)
				 */
				gicomsCertNoService.updateCertCodeFinish();
			}



		} catch (SQLException e) {
			log.error(e.toString());
		} catch (IllegalAccessException e) {
			log.error(e.toString());
		} catch (InvocationTargetException e) {
			log.error(e.toString());
		}
		log.info("60초마다 Job 실행==>" );
	}

}