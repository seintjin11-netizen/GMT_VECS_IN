package com.vecs.job;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;
import org.springframework.web.util.HtmlUtils;

import com.vecs.domain.MmsContentsInfoDTO;
import com.vecs.domain.NrmsgDTO;
import com.vecs.service.GicomsCertNoService;
import com.vecs.service.IntCertNoService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
/*
 *
 */
public class SendMmsJob extends QuartzJobBean {

	@Autowired
	private GicomsCertNoService gicomsCertNoService;

	@Autowired
	private IntCertNoService intCertNoService;

	@Override
	protected void executeInternal(JobExecutionContext context) throws JobExecutionException  {

		// 외부에서 발생한 MMS List
		List<MmsContentsInfoDTO> sendMmsList = new ArrayList<MmsContentsInfoDTO>();

		try {

			sendMmsList = intCertNoService.selectMmsDataList();

			if(sendMmsList.size() > 0) {

				for(MmsContentsInfoDTO mmsContentsInfoDTO:sendMmsList) {

					intCertNoService.updateMsgStsIdling(mmsContentsInfoDTO);
					intCertNoService.updateMmsStsIdling(mmsContentsInfoDTO);

					MmsContentsInfoDTO seq = new MmsContentsInfoDTO();
					seq = gicomsCertNoService.selectNrmsgSeq();

					mmsContentsInfoDTO.setContSeq(seq.getContSeq());
					mmsContentsInfoDTO.setMmsBody(HtmlUtils.htmlUnescape(HtmlUtils.htmlUnescape(mmsContentsInfoDTO.getMmsBody())));

//					gicomsCertNoService.insertMms(mmsContentsInfoDTO);
					gicomsCertNoService.insertMsg(mmsContentsInfoDTO);

					intCertNoService.updateMsgIfFinish(mmsContentsInfoDTO);
					intCertNoService.updateMmsIfFinish(mmsContentsInfoDTO);

//					MmsContentsInfoDTO seq = new MmsContentsInfoDTO();
//					seq = gicomsCertNoService.selectMmsContentsInfoSeq();
//
//					mmsContentsInfoDTO.setContSeq(seq.getContSeq());
//					mmsContentsInfoDTO.setMmsBody(HtmlUtils.htmlUnescape(HtmlUtils.htmlUnescape(mmsContentsInfoDTO.getMmsBody())));

//					gicomsCertNoService.insertMms(mmsContentsInfoDTO);
//					gicomsCertNoService.insertMsg(mmsContentsInfoDTO);

					intCertNoService.updateMsgIfFinish(mmsContentsInfoDTO);
					intCertNoService.updateMmsIfFinish(mmsContentsInfoDTO);

				}

			}

		} catch (SQLException e) {
			log.error(e.toString());
		}
		log.info("60초마다 Job 실행==>" );
	}

}