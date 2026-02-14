package com.vecs.service;

import java.sql.SQLException;
import java.util.Map;

public interface VecsOutSealService {

	public void mergeSealIfProcess(Map<String, Object> hashMap) throws SQLException , InterruptedException;

	public void mergeSignIfProcess(Map<String, Object> hashMap) throws SQLException , InterruptedException;

}
