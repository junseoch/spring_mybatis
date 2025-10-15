package com.app.mybatis.mapper;

import com.app.mybatis.domain.ProductVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j

public class ProductMapperTests {

    @Autowired
    private ProductMapper productMapper;

    @Test
    public void insertTest(){
        ProductVO productVO = new ProductVO();
        productVO.setProductName("가방");
        productVO.setProductPrice(30000);
        productVO.setProductStock(10);
        productMapper.insert(productVO);
    }

    @Test
    public void selectTest(){
        ProductVO productVO = new ProductVO();
        productVO.setId(1L);
        productVO.setProductName("모니터");
        productVO.setProductPrice(20000);
        productVO.setProductStock(50);
        productMapper.selectOne(productVO).map(ProductVO::toString).ifPresent(log::info);
    }

    @Test
    public void updateTest(){
        ProductVO productVO = new ProductVO();
        productVO.setId(1L);
        productVO.setProductName("의자");
        productVO.setProductPrice(70000);
        productVO.setProductStock(99);
        productMapper.update(productVO);
    }

}
