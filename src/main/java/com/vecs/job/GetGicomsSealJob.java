package com.vecs.job;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import com.vecs.domain.GmtSealInfoDTO;
import com.vecs.service.GicomsCertNoService;
import com.vecs.service.IntCertNoService;
import com.vecs.service.VecsOutSealService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
/*
 *
 */
public class GetGicomsSealJob extends QuartzJobBean {

	@Autowired
	private GicomsCertNoService gicomsCertNoService;

	@Autowired
	private IntCertNoService intCertNoService;

	@Autowired
	private VecsOutSealService vecsOutSealService;

	@Override
	protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

		// GICOMS|PORT MIS 에서 지청장 직인정보 List
		List<GmtSealInfoDTO> gmtSealList = new ArrayList<GmtSealInfoDTO>();

		// GICOMS|PORT MIS 에서 지청장 서명정보 List
		List<GmtSealInfoDTO> gmtSignList = new ArrayList<GmtSealInfoDTO>();

		try {

			// GICOMS|PORT MIS 에서 지청장 직인 정보 List
			gmtSealList = gicomsCertNoService.selectGmtSealList();

			// GICOMS|PORT MIS 에서 지청장 서명 정보 List
			gmtSignList = gicomsCertNoService.selectGmtSignList();

			if (gmtSealList.size() > 0 || gmtSignList.size() > 0) {

				/*
				 * 상태 변경 (IFCONFIG (N -> I)
				 */
				gicomsCertNoService.updateGmtSealSignIdling();

				Map<String, Object> map = new HashMap<String, Object>();
				// 직인정보
				if (gmtSealList.size() > 0) {
					map.put("gmtSealList", gmtSealList);

				}
				// 서명정보
				if (gmtSignList.size() > 0) {
					// CertMaster 리스트
					map.put("gmtSignList", gmtSignList);

				}
//				//VECS_IN 직인정보 입력
				intCertNoService.mergeSealSignIfProcess(map);

				/*
				 * 상태 변경 (IFCONFIG (I -> F)
				 */
				gicomsCertNoService.updateSealSignIfFinish();
			}

		} catch (SQLException | InterruptedException e) {
			log.error(e.toString());
		}
		log.info("60초마다 Job 실행==>");
	}

}