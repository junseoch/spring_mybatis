package com.app.mybatis.mapper;

import com.app.mybatis.domain.ProductVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ProductMapper {

    // 상품 추가
    public void insert(ProductVO productVO);

    // 상품 단일 조회
    public Optional<ProductVO> selectOne(ProductVO productVO);

    // 상품 수정
    public void update(ProductVO productVO);

    // 상품 삭제
    public void delete(ProductVO productVO);

}
