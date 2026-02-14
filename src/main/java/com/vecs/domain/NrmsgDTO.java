package com.vecs.domain;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NrmsgDTO {

	private String msgKey;
	private String resDate;
	private String phone;
	private String callback;
	private String identifier;
	private String msgType1;
	private String contentsType1;
	private String xmsSubject;
	private String xmsText;
}