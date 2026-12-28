package com.example.demo.controller;

import com.example.demo.dto.MemberRequest;
import com.example.demo.dto.MemberResponse;
import com.example.demo.model.Member;
import com.example.demo.repository.MemberRepository;
import com.example.demo.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // HTTP 요청을 받는 컨트롤러, 반환값을 JSON으로 응답
@RequestMapping("/api/members")
// 이 컨트롤러의 기본 주소 → 모든 메서드가 /api/members로 시작
@RequiredArgsConstructor
// 롬복: final 필드를 받는 생성자 자동 생성 → 스프링이 리포지토리와 서비스를 주입
public class MemberController
{
    private final MemberRepository memberRepository; // DB 저장·조회를 맡는 리포지토리
    private final MemberService memberService;       // 회원 관련 작업을 맡는 서비스

    @PostMapping
    // POST /api/members 요청을 이 메서드가 처리
    @ResponseStatus(HttpStatus.CREATED)
    // 성공하면 200 대신 201(생성됨)로 응답
    public MemberResponse post(@RequestBody MemberRequest memberRequest)
    // @RequestBody: 요청 본문의 JSON을 MemberRequest 객체로 만들어 전달
    {
        return memberService.create(memberRequest);
        // 저장은 서비스에게 맡기고, 결과(MemberResponse)를 JSON으로 응답
    }

    @GetMapping
    public List<MemberResponse> getAll()
    {
        return memberService.findAll();
    }


   @PatchMapping("/{id}")
   public MemberResponse patch(@PathVariable("id") Long id,
                               @RequestBody MemberRequest memberRequest)
   {
       return memberService.patch(id, memberRequest);
   }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Long id)
    {
        memberService.deleteById(id);
    }
    @GetMapping("/{id}")
    public MemberResponse get(@PathVariable("id") Long id)
    {
        return memberService.findById(id);
    }
    @PutMapping("/{id}")
    public MemberResponse put(@PathVariable("id") Long id, @RequestBody
                              MemberRequest memberRequest) {
        return memberService.update(id, memberRequest);
    }
}