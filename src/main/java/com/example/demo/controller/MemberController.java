package com.example.demo.controller;

import com.example.demo.model.Member;
import com.example.demo.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // HTTP 요청을 받는 컨트롤러, 반환값을 JSON으로 응답
@RequestMapping("/api/members")
// 이 컨트롤러의 기본 주소 → 모든 메서드가 /api/members로 시작
@RequiredArgsConstructor
// 롬복: final 필드를 받는 생성자 자동 생성 → 스프링이 리포지토리를 주입
public class MemberController
{
    private final MemberRepository memberRepository;
    // DB 저장·조회를 맡는 리포지토리 (생성자로 주입받음)

    @PostMapping
    // POST /api/members 요청을 이 메서드가 처리
    public Member post(@RequestBody Member member)
    // @RequestBody: 클라이언트가 보낸 요청본문으로부터 Member 객체를 만들어 컨트롤러의 파라미터로 전달
    {
        return memberRepository.save(member);
        // DB에 INSERT → id가 채워진 회원을 반환 → JSON으로 응답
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
