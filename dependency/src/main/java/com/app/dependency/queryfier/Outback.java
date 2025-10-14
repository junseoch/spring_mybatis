package com.app.dependency.queryfier;

import lombok.Data;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@Data
public class Outback implements Restaurant {

    @Override
    public int getSteakPrice() {
        return 20000;
    }

    @Override
    public boolean isSelfBarAble() {
        return true;
    }

}
