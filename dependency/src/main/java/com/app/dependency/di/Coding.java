package com.app.dependency.di;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Data
@Component
@RequiredArgsConstructor
public class Coding {

    final private Computer computer;

//    생성자 주입을 받자
//    @Autowired
//    Coding(Computer computer) {
//        this.computer = computer;
//    }
}


