package top.controller;

import top.common.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import top.dto.OrderStatusDto;
import top.entity.Orders;
import top.service.OrdersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * 订单管理
 */
@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrdersService ordersService;

    /**
     * 用户下单
     * @param orders
     * @return
     */
    @PostMapping("/submit")
    public R<String> submitOrder(@RequestBody Orders orders) {
        return ordersService.submitOrder(orders);
    }

    /**
     * 订单分页查询
     * @param page
     * @param pageSize
     * @param number
     * @param beginTime
     * @param endTime
     * @return
     */
    @GetMapping("/page")
    public R<Page<Orders>> page(
        int page,
        int pageSize,
        String number,
        @DateTimeFormat(pattern = "yyyy-mm-dd HH:mm:ss") Date beginTime,
        @DateTimeFormat(pattern = "yyyy-mm-dd HH:mm:ss") Date endTime) {
        log.info(
                "订单分页查询：page={}，pageSize={}，number={},beginTime={},endTime={}",
                page,
                pageSize,
                number,
                beginTime,
                endTime);
        Page<Orders> ordersPage = ordersService.pageOrders(page, pageSize, number, beginTime, endTime);
        return R.success(ordersPage);
    }

    @PostMapping("/changeStatus")
    public R<String> changeOrder(@RequestBody OrderStatusDto orderStatusDto) {
        log.info("当前修改的状态id = " +  orderStatusDto.getStatus());
        Orders orders = ordersService.getById(orderStatusDto.getId());
        orders.setStatus(orderStatusDto.getStatus());
        ordersService.updateById(orders);
        return R.success("操作成功");
    }
}
