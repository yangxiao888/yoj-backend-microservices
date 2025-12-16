package com.yx.yojbackendjudgeservice.judge.codesandbox.impl;


import com.yx.yojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.yx.yojbackendmodel.model.codesandbox.ExecuteCodeResponse;

/**
 * 第三方代码沙箱
 */
public class ThirdPartyCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        System.out.println("thirdParty Code Sandbox");
        return null;
    }
}
