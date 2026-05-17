package com.likelion.jwt.domain.admin.controller;

import com.likelion.jwt.domain.auth.dto.response.MemberInfoResponse;
import com.likelion.jwt.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final MemberRepository memberRepository;

    @GetMapping("/members")
    public ResponseEntity<List<MemberInfoResponse>> members() {
        List<MemberInfoResponse> members = memberRepository.findAll().stream()
                .map(m -> new MemberInfoResponse(m.getUsername(), m.getRole()))
                .toList();
        return ResponseEntity.ok(members);
    }
}
