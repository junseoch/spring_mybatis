package com.app.dependency.queryfier;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Laptop implements Computer {

    @Override
    public int getScreenSize() {
        return 1920;
    }
}
