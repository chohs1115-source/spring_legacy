package com.office.library.user.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user/member")
public class UserMemberController {

	final private String CLASS_NAME = "[UserMemberController]";
	
	final private UserMemberService userMemberService;
	
	public UserMemberController(UserMemberService userMemberService) {
		this.userMemberService = userMemberService;
	}
	
}
