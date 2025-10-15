package com.app.mybatis.mapper;

import com.app.mybatis.domain.PostDTO;
import com.app.mybatis.domain.PostVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface PostMapper {

//    게시글 작성
    public void insert(PostVO postVO);
//    목록
    public List<PostDTO> selectAll();

//    조회
    public Optional<PostDTO> select(Long id);

//    수정
    public void update(PostVO postVO);

//    삭제
    public void delete(Long id);

//    증가
    public void updateReadCount(Long id);
//    목록(정렬) - 동적 쿼리


}
