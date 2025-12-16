package com.yx.yojbackendjudgeservice.judge;


import com.yx.yojbackendmodel.model.entity.QuestionSubmit;

/**
 * 判题服务
 */

public interface JudgeService {

    QuestionSubmit doJudge(Long questionSubmitId);
}
