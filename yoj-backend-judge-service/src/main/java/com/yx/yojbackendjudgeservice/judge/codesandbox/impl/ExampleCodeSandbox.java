package com.yx.yojbackendjudgeservice.judge.codesandbox.impl;





import com.yx.yojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import com.yx.yojbackendmodel.model.codesandbox.JudgeInfo;
import com.yx.yojbackendmodel.model.enums.JudgeInfoMessageEnum;
import com.yx.yojbackendmodel.model.enums.QuestionSubmitStatusEnum;

import java.util.List;

/**
 * 示例代码沙箱
 */
public class ExampleCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        List<String> inputList = request.getInputList();
        ExecuteCodeResponse executeCodeResponse = new ExecuteCodeResponse();

        executeCodeResponse.setMessage("示例代码沙箱运行成功");
        executeCodeResponse.setOutputList(inputList);
        executeCodeResponse.setStatus(QuestionSubmitStatusEnum.SUCCEED.getValue());
        JudgeInfo judgeInfo = new JudgeInfo();
        judgeInfo.setMessage(JudgeInfoMessageEnum.ACCEPTED.getText());
        judgeInfo.setMemory(100L);
        judgeInfo.setTime(100L);
        executeCodeResponse.setJudgeInfo(judgeInfo);

        return executeCodeResponse;
    }
}
