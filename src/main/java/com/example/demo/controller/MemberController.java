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
    public List<Member> getAll()
    {
        return memberRepository.findAll();
    }

    @GetMapping("/{id}")
    public Member get(@PathVariable("id") Long id)
    {
        return memberRepository.findById(id).orElse(null);
    }

    @PutMapping("{id}")
    public Member put(@PathVariable("id") Long id, @RequestBody Member member)
    {
        member.setId(id);
        return memberRepository.save(member);
    }

    @PatchMapping("{id}")
    public Member patch(@PathVariable("id") Long id, @RequestBody Member patch)
    {
        Member member = memberRepository.findById(id).orElse(null);
        if (member != null) // 회원을 찾았을 때만 {} 실행
        {
            if(patch.getName() != null) member.setName(patch.getName());
            if(patch.getEmail() != null) member.setEmail(patch.getEmail());
            if(patch.getAge() != null) member.setAge(patch.getAge());
            memberRepository.save(member);
        }
        return member;
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Long id)
    {
        memberRepository.deleteById(id);
    }
}