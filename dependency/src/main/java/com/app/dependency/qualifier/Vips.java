package com.app.dependency.qualifier;

import org.springframework.stereotype.Component;

@Component
public class Vips implements Restaurant {

    @Override
    public int getSteakPrice() {
        return 20000;
    }

    @Override
    public boolean isSelfBarAble() {
        return true;
    }
}
