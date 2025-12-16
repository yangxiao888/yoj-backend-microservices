package com.yx.yojbackendjudgeservice.judge.codesandbox;


import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeResponse;

/**
 * 代码沙箱接口
 */
public interface CodeSandbox {
    /**
     * 执行代码
     *
     * @param request 判题参数
     * @return 判题结果
     */
     ExecuteCodeResponse executeCode(ExecuteCodeRequest request);
}
