package com.yx.yojbackendquestionservice.controller;

import com.yx.yojbackendmodel.model.entity.Question;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import com.yx.yojbackendquestionservice.service.QuestionService;
import com.yx.yojbackendquestionservice.service.QuestionSubmitService;
import com.yx.yojbackendserviceclient.service.QuestionFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 题目接口
 *
 */
@RestController
@RequestMapping("/inner")
@Slf4j
public class QuestionInnerController implements QuestionFeignClient {
    @Resource
    private QuestionService questionService;

    @Resource
    private QuestionSubmitService questionSubmitService;

    /**
     * 根据 id 获取 题目信息
     * @param questionId
     * @return
     */
    @GetMapping("/get/id")
    @Override
    public Question getQuestionById(@RequestParam("questionId") long questionId){
        return questionService.getById(questionId);
    }

    /**
     * 根据 id 获取 提交信息
     * @param questionSubmitId
     * @return
     */
    @GetMapping("/question_submit/get/ids")
    @Override
    public QuestionSubmit getQUestionSbmitById(@RequestParam("questionSubmitId") long questionSubmitId){
        return questionSubmitService.getById(questionSubmitId);
    }

    /**
     * 更新提交信息
     * @param questionSubmit
     * @return
     */
    @PostMapping("/question_submit/update")
    @Override
    public boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit){
        return questionSubmitService.updateById(questionSubmit);
    }


}
