package com.jh.learning.service;

import com.jh.learning.domain.vo.SignResultVO;

public interface ISignRecordService {

    SignResultVO addSignRecords();

    Byte[] querySignRecords();
}
