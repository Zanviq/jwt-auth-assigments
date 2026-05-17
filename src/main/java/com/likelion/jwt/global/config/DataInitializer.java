package com.likelion.jwt.global.config;

import com.likelion.jwt.domain.member.entity.Member;
import com.likelion.jwt.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!memberRepository.existsByUsername("admin")) {
            memberRepository.save(Member.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin1234"))
                    .role("ROLE_ADMIN")
                    .build());
        }
    }
}
