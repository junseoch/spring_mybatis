package com.app.mybatis.mapper;

import com.app.mybatis.domain.MemberVO;
import com.app.mybatis.domain.PostDTO;
import com.app.mybatis.domain.PostVO;
import com.app.mybatis.enums.PostStatus;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class PostTests {

    @Autowired
    private PostMapper postMapper;
    @Autowired
    private MemberMapper memberMapper;

    @Test
    public void insertTest(){
//        PostVO postVO = new PostVO();
//        postVO.setPostTitle("오늘 뭐 먹지");
//        postVO.setPostContent("오늘 메뉴 추천좀");
//        postVO.setPostStatus("PUBLIC".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
//        postVO.setMemberId(1L);

//        PostVO postVO = new PostVO();
//        postVO.setPostTitle("나만의 비밀");
//        postVO.setPostContent("오늘 사실 안 바쁨");
//        postVO.setPostStatus("PRIVATE".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
//        postVO.setMemberId(1L);

        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test123@gmail.com");
        memberVO.setMemberPassword("1234");
        memberMapper.select(memberVO)
            .map(MemberVO::getId)
            .ifPresent(memberId -> {
                PostVO postVO = new PostVO();
                postVO.setPostTitle("제목임");
                postVO.setPostContent("오늘 사실 어쩌구 내용");
                postVO.setPostStatus("PRIVATE".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
                postVO.setMemberId(1L);
                postMapper.insert(postVO);
        });
    }

    @Test
    public void selectAllTest(){
        log.info("게시글 전체조회: {}", postMapper.selectAll());
    }

    @Test
    public void selectTest(){
        postMapper.select(3L).map(PostDTO::toString).ifPresent(log::info);
        postMapper.updateReadCount(3L);
    }


    @Test
    public void updateTest(){
        PostVO postVO = new PostVO();
        postVO.setId(1L);
        postVO.setPostTitle("수정된 제목");
        postVO.setPostContent("수정된 내용");
        postVO.setPostStatus("PRIVATE".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
        postMapper.update(postVO);
    }

    @Test
    public void deleteTest(){
        PostVO postVO = new PostVO();
        postVO.setId(3L);
        postMapper.delete(3L);
    }

    @Test
    public void updateReadCountTest(){
        MemberVO memberVO = new MemberVO();
    }

}
