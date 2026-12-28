package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor // 받는 값이 없는 생성자
@AllArgsConstructor // 값을 전부 받는 생성자
public class MemberRequest
{
    private String name;
    private String email;
    private Integer age;
}
