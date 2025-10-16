package com.app.mybatis.mapper;

import com.app.mybatis.domain.MemberVO;
import com.app.mybatis.domain.PostDTO;
import com.app.mybatis.domain.PostVO;
import com.app.mybatis.enums.PostStatus;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Random;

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
                postVO.setMemberId(memberId);
                postMapper.insert(postVO);
        });
    }

    @Test
    public void selectAllTest(){
        log.info("게시글 전체조회: {}", postMapper.selectAll());
    }

    @Test
    public void selectTest(){
        postMapper.updateReadCount(3L);
        postMapper.select(3L).map(PostDTO::toString).ifPresent(log::info);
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
    public void insertTests() {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test123@gmail.com");
        memberVO.setMemberPassword("1234");
        memberMapper.select(memberVO).map(MemberVO::getId).ifPresent(memberId -> {
           for(int i = 0; i < 50; i++){
               PostVO postVO = new PostVO();
               postVO.setPostTitle("테스트 작성글" + (i + 1));
               postVO.setPostContent("테스트 작성 내용" + (i + 1));
               postVO.setMemberId(memberId);
               postMapper.insert(postVO);
           }
        });

    }

    @Test
    public void updateReadCountTest(){
        Random random = new Random();
        for(int i = 0; i < 10000; i++){
            Long id = Long.valueOf(random.nextLong(1,50));
            postMapper.select(id)
                    .map(PostDTO::getId)
                    .ifPresent(postMapper::updateReadCount);
        }
        random.nextInt(50);
    }

    @Test
    public void selectAllWithOrderTest(){
        String order = null;
        //if(order == null){ order = "";}
        order = "popular";
        // order가 리액트에 들어가 있는 것
        postMapper.selectAllWithOrder(order)
                .stream().map(PostDTO::toString).forEach(log::info);
    }

    @Test
    public void selectAllWithParamsTest(){
        HashMap<String,Object> params = new HashMap<>();
        params.put("order", "popular");
        params.put("cursor", 3);
        params.put("direction", "desc");
        postMapper.selectAllWithParams(params)
                .stream().map(PostDTO::toString).forEach(log::info);
    }
}
