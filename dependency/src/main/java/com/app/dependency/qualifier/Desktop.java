package com.app.dependency.qualifier;

import lombok.Data;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Data
@Component
@Primary
public class Desktop implements Computer {
    @Override
    public int getScreenSize() {
        return 2560;
    }
}
