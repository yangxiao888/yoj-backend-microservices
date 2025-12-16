package com.yx.yojbackendjudgeservice.judge.responseJudgeStartegy;



import com.yx.yojbackendmodel.model.codesandbox.JudgeInfo;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

/**
 * 判断管理（简化调用）
 */
@Service
public class JudgeStrategyManage {
    public JudgeInfo doJudge(JudgeContext judgeContext){
        QuestionSubmit questionSubmit = judgeContext.getQuestionSubmit();
        String language = questionSubmit.getLanguage();
        if("java".equals(language)){
            return new JavaJudgeStrategy().doJudge(judgeContext);
        }
        return new DefaultJudgeStrategy().doJudge(judgeContext);

    }

}
