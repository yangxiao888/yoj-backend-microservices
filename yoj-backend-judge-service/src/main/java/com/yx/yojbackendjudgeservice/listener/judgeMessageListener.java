package com.yx.yojbackendjudgeservice.listener;

import com.yx.yojbackendcommon.common.ErrorCode;
import com.yx.yojbackendcommon.exception.BusinessException;
import com.yx.yojbackendjudgeservice.judge.JudgeService;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 判题服务消息监听器
 */
@Component
public class judgeMessageListener  {
    @Resource
    private JudgeService judgeService;


    //监听 MQ 消息队列
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "judge.exchange.queue"),
            exchange = @Exchange(name = "judge.exchange", type = ExchangeTypes.DIRECT),
            key = "judge.do"
    ))
    public void doJudge(Long questionSubmitId){
        try {
            System.out.println("收到判题消息，ID：" + questionSubmitId + "，开始处理");
            judgeService.doJudge(questionSubmitId);
            System.out.println("判题消息处理完成，ID：" + questionSubmitId);
        } catch (Exception e) {
            System.err.println("判题消息处理失败，ID：" + questionSubmitId + "，错误：" + e.getMessage());
            // 抛出异常会导致消息重新入队（auto模式下），如果不想重试，这里可以捕获异常不抛出
            // 注意：如果需要死信队列处理失败消息，需要额外配置
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "判题服务消息处理异常：" + e.getMessage());
        }
    }

}
