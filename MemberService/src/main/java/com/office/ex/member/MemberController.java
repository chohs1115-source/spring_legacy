package com.office.ex.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberController {

	@Autowired
	MemberService memberService;
	
	// 회원 가입 양식
	@RequestMapping("/signup")
	public String signUp() {
		return "sign_up";
	}
	
	/*
	@RequestMapping("/signUpConfirm")
	public String signUpConfirm(
			@RequestParam String m_id,
			@RequestParam String m_pw,
			@RequestParam String m_mail,
			@RequestParam String m_phone
			) {
		
		System.out.println("m_id: " + m_id);
		System.out.println("m_pw: " + m_pw);
		System.out.println("m_mail: " + m_mail);
		System.out.println("m_phone: " + m_phone);
		
		return "sign_up_ok";
	}
	*/
	
	
	@RequestMapping("/signUpConfirm")
	public String signUpConfirm(MemberDto memberDto) {
		
//		System.out.println(memberDto.getM_id());
//		System.out.println(memberDto.getM_pw());
//		System.out.println(memberDto.getM_mail());
//		System.out.println(memberDto.getM_phone());
		
		memberService.signUpConfirm(memberDto);
		
		return "sign_up_ok";
	}
	
}
