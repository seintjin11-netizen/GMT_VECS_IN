package com.vecs.domain;

import java.io.InputStream;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GmtSealInfoDTO {

	private String sealId;
	private String orgCode;
	private String sealName;
	private String useStartDt;
	private String useEndDt;
	private InputStream sealImage;
	private String imageFileNm;
	private String insertUser;
	private String insertDate;
	private String updateUser;
	private String updateDate;
	private String useYn;
	private String osclSignCode;
	private String filePath;
	private String sealGubun;

}
