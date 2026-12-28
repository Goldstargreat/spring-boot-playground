package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity // 이 클래스는 DB 테이블과 연결됨 → 앱 실행 시 MEMBER 테이블 자동 생성
@Data // 롬복: getter, setter, toString, equals, hashCode 자동 생성
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member
{
    @Id // 아래 필드가 기본 키(PK) = 회원을 구분하는 고유 번호
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 기본 키 값을 DB가 자동 증가(1, 2, 3…)로 매김
    private Long id; // ID 컬럼 (요청에 안 넣어도 DB가 채움)
    private String name;
    private String email;
    private Integer age; // AGE 컬럼 (나이, Integer라서 값이 없으면 null 가능)
    private String password; // 내부 관리 목적의 패스워드
    private Boolean enabled; // 계정 활성화 여부를 저장하는 프로퍼티


}