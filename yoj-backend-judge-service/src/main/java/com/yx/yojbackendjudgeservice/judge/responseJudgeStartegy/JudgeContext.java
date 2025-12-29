package com.yx.yojbackendjudgeservice.judge.responseJudgeStartegy;



import com.yx.yojbackendmodel.model.codesandbox.JudgeInfo;
import com.yx.yojbackendmodel.model.dto.question.JudgeCase;
import com.yx.yojbackendmodel.model.entity.Question;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import lombok.Data;

import java.util.List;

/**
 * 判题策略上下文
 */
@Data
public class JudgeContext {

    private JudgeInfo judgeInfo;

    private List<String> inputList;

    private List<String> outputList;

    private List<JudgeCase> judgeCaseList;

    private Question question;

    private QuestionSubmit questionSubmit;


    public void setJudgeInfo(com.yx.yojbackendmodel.model.codesandbox.JudgeInfo judgeInfo) {
        this.judgeInfo = judgeInfo;
    }

}
