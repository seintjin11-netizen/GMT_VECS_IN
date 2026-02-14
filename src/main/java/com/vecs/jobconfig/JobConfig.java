package com.vecs.jobconfig;

import static org.quartz.JobBuilder.newJob;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.quartz.CronScheduleBuilder;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import com.vecs.job.GetGicomsCertJob;
import com.vecs.job.GetGicomsSealJob;
import com.vecs.job.GetVecsSealJob;
import com.vecs.job.SendMmsJob;

@Configuration
public class JobConfig {

	@Value("${gicoms.ifData.period}")
	private String period;

	@Value("${gicoms.sealData.period}")
	private String sealPeriod;

	@Value("${vecs.sealData.period}")
	private String vecsSealPeriod;


	@Autowired
	private Scheduler scheduler; // 쿼츠 스케줄 객체

	@PostConstruct
	public void run() throws Exception {
		// 증서정보
		JobDetail jobDetailDoc = runJobDetail(GetGicomsCertJob.class, new HashMap<>());
		// SMS정보
		JobDetail jobDetailSms = runJobDetail(SendMmsJob.class, new HashMap<>());
		// 서명 직인 정보 PORT_MIS
		JobDetail jobDetailSeal = runJobDetail(GetGicomsSealJob.class, new HashMap<>());
		// 서명 직인 정보 VECS_IN
		JobDetail jobDetailVecsSeal = runJobDetail(GetVecsSealJob.class, new HashMap<>());

		// 크론형식 지정 후 스케줄 시작
		scheduler.scheduleJob(jobDetailDoc, runJobTrigger(period));
		scheduler.scheduleJob(jobDetailSms, runJobTrigger(period));
//		scheduler.scheduleJob(jobDetailSeal, runJobTrigger(sealPeriod));
//		scheduler.scheduleJob(jobDetailVecsSeal, runJobTrigger(vecsSealPeriod));

	}

	// 크론 스케줄 사용
	public Trigger runJobTrigger(String scheduleExp){

		return TriggerBuilder.newTrigger().withSchedule(CronScheduleBuilder.cronSchedule(scheduleExp)).build();
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public JobDetail runJobDetail(Class job, Map<String,Object> params){
		JobDataMap jobDataMap = new JobDataMap();
		jobDataMap.putAll(params);
	    // 스케줄 생성
		return newJob(job).usingJobData(jobDataMap).build();
	}

}
