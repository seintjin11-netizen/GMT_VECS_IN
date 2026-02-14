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
public class GetVecsSealJob extends QuartzJobBean {

	@Autowired
	private IntCertNoService intCertNoService;

	@Autowired
	private VecsOutSealService vecsOutSealService;

	@Override
	protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

		// VECS_IN 에서 지청장 직인정보 List
		List<GmtSealInfoDTO> vecsSealList = new ArrayList<GmtSealInfoDTO>();

		// VECS_IN 에서 지청장 서명정보 List
		List<GmtSealInfoDTO> vecsSignList = new ArrayList<GmtSealInfoDTO>();

		try {

			// GICOMS|PORT MIS 에서 지청장 직인 정보 List
			vecsSealList = intCertNoService.selectVecsSealList();

			// GICOMS|PORT MIS 에서 지청장 서명 정보 List
			vecsSignList = intCertNoService.selectVecsSignList();

			Map<String, Object> map = new HashMap<String, Object>();

			if (vecsSealList.size() > 0 ) {
				/*
				 * 상태 변경 (IFCONFIG (N -> I)
				 */
				intCertNoService.updateVecsSealIdling();
				// 직인정보
				map.put("vecsSealList", vecsSealList);

				//VECS_OUT 직인정보 입력
				vecsOutSealService.mergeSealIfProcess(map);

				/*
				 * 상태 변경 (IFCONFIG (I -> F)
				 */
				intCertNoService.updateSealIfFinish();

			}


			if ( vecsSignList.size() > 0) {

				/*
				 * 상태 변경 (IFCONFIG (N -> I)
				 */
				intCertNoService.updateVecsSignIdling();

				// 서명정보
				map.put("vecsSignList", vecsSignList);

				//VECS_OUT 직인정보 입력
				vecsOutSealService.mergeSignIfProcess(map);
				/*
				 * 상태 변경 (IFCONFIG (I -> F)
				 */
				intCertNoService.updateSignIfFinish();
			}

		} catch (SQLException | InterruptedException e) {
			log.error(e.toString());
		}
		log.info("60초마다 Job 실행==>");
	}

}