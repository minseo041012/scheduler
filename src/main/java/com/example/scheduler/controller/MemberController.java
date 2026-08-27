package com.example.scheduler.controller;

import com.example.scheduler.entity.Member;
import com.example.scheduler.service.MemberService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public Member createMember(@RequestBody Member member) {
        //System.out.println("name = " + member.getName());
        //System.out.println("email = " + member.getEmail());

        return memberService.save(member);
    }
}