package com.vecs.domain;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MsgDataDTO {

	private String userdata;
	private String msgSeq;
	private String subId;
	private String curState;
	private String sentDate;
	private String rsltDate;
	private String reqDate;
	private String rsltCode;
	private String rsltCode2;
	private String rsltNet;
	private String callTo;
	private String callFrom;
	private String smsTxt;
	private String msgType;
	private String contSeq;
	private String sysId;
	private String msgSts;

}