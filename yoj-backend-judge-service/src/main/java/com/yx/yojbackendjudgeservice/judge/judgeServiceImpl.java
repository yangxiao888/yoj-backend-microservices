package com.yx.yojbackendjudgeservice.judge;

import cn.hutool.json.JSONUtil;
import com.yx.yojbackendcommon.common.ErrorCode;
import com.yx.yojbackendcommon.exception.BusinessException;
import com.yx.yojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.yx.yojbackendjudgeservice.judge.codesandbox.CodeSandboxFactory;
import com.yx.yojbackendjudgeservice.judge.codesandbox.CodeSandboxProxy;
import com.yx.yojbackendjudgeservice.judge.responseJudgeStartegy.JudgeContext;
import com.yx.yojbackendjudgeservice.judge.responseJudgeStartegy.JudgeStrategyManage;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import com.yx.yojbackendmodel.model.codesandbox.JudgeInfo;
import com.yx.yojbackendmodel.model.dto.question.JudgeCase;
import com.yx.yojbackendmodel.model.entity.Question;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import com.yx.yojbackendmodel.model.enums.JudgeInfoMessageEnum;
import com.yx.yojbackendmodel.model.enums.QuestionSubmitStatusEnum;
import com.yx.yojbackendserviceclient.service.QuestionFeignClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 判题服务实现类
 */
@Service
public class judgeServiceImpl implements JudgeService {

    @Resource
    private QuestionFeignClient questionFeignClient;
    @Resource
    private JudgeStrategyManage judgeManage;

    @Value("${code-sandbox.type}")
    private String codeSandboxType;



    /**
     * 判题
     *
     * @param questionSubmitId
     * @return
     */
    @Override
    public QuestionSubmit doJudge(Long questionSubmitId) {
        //1.根据传入的题目提交 ID ,获取提交信息(代码、语言等)和题目信息
        QuestionSubmit questionSubmit = questionFeignClient.getQUestionSbmitById(questionSubmitId);
        if (questionSubmit == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR,"题目提交不存在");
        }
        Long questionId = questionSubmit.getQuestionId();
        Question question = questionFeignClient.getQuestionById(questionId);
        if (question == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR,"题目不存在");
        }
        //2.判断状态(只执行等待中的提交题目)
        Integer status = questionSubmit.getStatus();
        if(status != null && !status.equals(QuestionSubmitStatusEnum.WAITING.getValue())){
            throw new BusinessException(ErrorCode.OPERATION_ERROR,"题目提交状态不可判题");
        }
        //3.更新题目提交状态
        QuestionSubmit questionSubmitUpdate = new QuestionSubmit();
        questionSubmitUpdate.setId(questionSubmitId);
        questionSubmitUpdate.setStatus(QuestionSubmitStatusEnum.RUNNING.getValue());
        boolean update = questionFeignClient.updateQuestionSubmitById(questionSubmitUpdate);
        if(!update){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR,"题目提交更新错误");
        }
        //4.调用代码沙箱
        String judgeCase = question.getJudgeCase();
        List<JudgeCase> judgeCaseList = JSONUtil.toList(judgeCase, JudgeCase.class);
        List<String> inputList = judgeCaseList.stream().map(JudgeCase::getInput).collect(Collectors.toList());
        ExecuteCodeRequest executeCodeRequest = ExecuteCodeRequest.builder()
                .code(questionSubmit.getCode())
                .language(questionSubmit.getLanguage())
                .inputList(inputList)
                .build();
        //根据类型获取对应的代码沙箱--工厂模式
        CodeSandbox codeSandbox = CodeSandboxFactory.newInstance(codeSandboxType);
        //通过代理模式获取执行结果  --代理模式
        codeSandbox = new CodeSandboxProxy(codeSandbox);
        ExecuteCodeResponse executeCodeResponse = codeSandbox.executeCode(executeCodeRequest);
        //5.根据返回结果进行判断
        JudgeContext judgeContext = new JudgeContext();
        judgeContext.setJudgeInfo(executeCodeResponse.getJudgeInfo());
        judgeContext.setInputList(inputList);
        judgeContext.setOutputList(executeCodeResponse.getOutputList());
        judgeContext.setJudgeCaseList(judgeCaseList);
        judgeContext.setQuestion(question);
        judgeContext.setQuestionSubmit(questionSubmit);
        //通过策略模式根据内容判断使用算法--策略模式
        JudgeInfo judgeInfo = judgeManage.doJudge(judgeContext);

        //修改题目提交的状态
        questionSubmitUpdate = new QuestionSubmit();
        questionSubmitUpdate.setId(questionSubmitId);
        if(executeCodeResponse.getStatus() == 1 && judgeInfo.getMessage().equals(JudgeInfoMessageEnum.ACCEPTED.getText())){
            questionSubmitUpdate.setStatus(QuestionSubmitStatusEnum.SUCCEED.getValue());
        }else{
            questionSubmitUpdate.setStatus(QuestionSubmitStatusEnum.FAILED.getValue());
        }
        questionSubmitUpdate.setJudgeInfo(JSONUtil.toJsonStr(judgeInfo));
        update = questionFeignClient.updateQuestionSubmitById(questionSubmitUpdate);
        if(!update){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR,"题目提交更新错误");
        }

        //返回最新的提交信息
        QuestionSubmit questionSubmitResult= questionFeignClient.getQUestionSbmitById(questionSubmitId);
        System.out.println("判题服务执行完毕");
        return questionSubmitResult;
    }
}
