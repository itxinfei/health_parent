package com.itxinfei.xfjk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;

/**
 * 启动程序
 *
 * @author Lion Li
 */

@SpringBootApplication
public class XinfeiApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(XinfeiApplication.class);
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  心飞健康启动成功   ლ(´ڡ`ლ)ﾞ");
    }

}
