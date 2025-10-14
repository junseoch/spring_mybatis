package com.app.dependency.queryfier;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class QueryfierTests {

    @Autowired
    @Qualifier("desktop")
    private Computer computer;

    @Autowired
    @Qualifier("outback")
    private Restaurant restaurant;

    @Test
    public void computerTest(){
        log.info("{}",computer.getScreenSize());
    }

    @Test
    public void getSteakPriceTest(){
        log.info("{}",restaurant.getSteakPrice());
    }

    @Test
    public void isSelfBarAbleTest(){
        log.info("{}", restaurant.isSelfBarAble());
    }

}
