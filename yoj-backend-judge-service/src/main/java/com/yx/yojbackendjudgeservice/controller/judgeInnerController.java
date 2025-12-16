package com.yx.yojbackendjudgeservice.controller;

import com.yx.yojbackendjudgeservice.judge.JudgeService;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import com.yx.yojbackendserviceclient.service.JudgeFeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 判题服务内部调用
 */
@RestController
@RequestMapping("/inner")
public class judgeInnerController implements JudgeFeignClient {
    @Resource
    private JudgeService judgeService;


    @PostMapping("/do")
    @Override
    public QuestionSubmit doJudge(Long questionSubmitId){
        return judgeService.doJudge(questionSubmitId);
    }

}
