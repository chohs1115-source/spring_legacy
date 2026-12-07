package com.office.ex.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberService {
	
	@Autowired
	MemberDao memberDao;

	public void signUpConfirm(MemberDto memberDto) {
		
		//System.out.println(memberDto.getM_id());
		
		memberDao.insertNewMember(memberDto);
		
	}

	
	
}
