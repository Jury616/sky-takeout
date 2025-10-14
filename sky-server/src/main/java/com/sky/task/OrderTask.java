package com.sky.task;

import com.sky.entity.Orders;
import com.sky.mapper.OrderMappper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/*
 * 定时任务类,定时检查任务状态
 */
@Component
@Slf4j
public class OrderTask {
    @Autowired
    private OrderMappper orderMappper;

    @Scheduled(cron = "0 * * * * ? ")//每分钟执行一次
    public void checkOutTimeOrder(){
        log.info("定时处理超时订单:{}", LocalDateTime.now());
        LocalDateTime time = LocalDateTime.now().plusMinutes(-15);
        List<Orders> ordersList =orderMappper.getByStatusAndOutTimeLT(Orders.PENDING_PAYMENT,time);
        if (ordersList != null&& ordersList.size()>0){
            for (Orders orders : ordersList) {
                orders.setStatus(Orders.CANCELLED);
                orders.setCancelReason("支付超时,自动取消");
                orders.setCancelTime(LocalDateTime.now());
                orderMappper.update(orders);
            }
        }
    }

    /**
     * 定时任务，检查处于派送状态的订单
     */
    @Scheduled(cron = "0 0 1 * * ? ")//每天凌晨1点执行一次
    public void checkDeliverTimeOrder(){
        log.info("定时处理处于派送状态的订单:{}", LocalDateTime.now());
        LocalDateTime time = LocalDateTime.now().plusMinutes(-60);
        List<Orders> ordersList =orderMappper.getByStatusAndOutTimeLT(Orders.DELIVERY_IN_PROGRESS,time);
        if (ordersList != null&& ordersList.size()>0){
            for (Orders orders : ordersList) {
                orders.setStatus(Orders.COMPLETED);
                orderMappper.update(orders);
            }
        }
    }
}
