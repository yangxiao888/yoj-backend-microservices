package com.yx.yojbackendserviceclient.service;

import com.yx.yojbackendmodel.model.entity.Question;
import com.yx.yojbackendmodel.model.entity.QuestionSubmit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *题目服务调用
 */
@FeignClient(name = "yoj-backend-question-service", path = "/api/question/inner")
public interface QuestionFeignClient {


    /**
     * 根据 id 获取 题目信息
     * @param questionId
     * @return
     */
    @GetMapping("/get/id")
    Question getQuestionById(@RequestParam("questionId") long questionId);

    /**
     * 根据 id 获取 提交信息
     * @param questionSubmitId
     * @return
     */
    @GetMapping("/question_submit/get/ids")
    QuestionSubmit getQUestionSbmitById(@RequestParam("questionSubmitId") long questionSubmitId);

    /**
     * 更新提交信息
     * @param questionSubmit
     * @return
     */
    @PostMapping("/question_submit/update")
    boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit);


}
