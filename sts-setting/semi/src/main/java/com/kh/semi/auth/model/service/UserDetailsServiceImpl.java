package com.kh.semi.auth.model.service;

import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.dao.AuthMapper;
import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private final AuthMapper authMapper;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		log.info("username: {}" , username);
	
		Member user = authMapper.loadUser(username);
		
		if(user == null) {
			throw new UsernameNotFoundException("존재하지 않는 아이디입니다.");
		}
		/*String role = user.getRole();
		GrantedAuthority authority = new SimpleGrantedAuthority(role);
		List<GrantedAuthority> authorities = Collections.singleton(authority);
		*/
		return CustomUserDetails.builder()
				                .username(user.getMemberId())
				                .password(user.getMemberPwd())// 암호문
				                .memberName(user.getMemberName())
				                .status(user.getStatue())
				                .createDate(user.getCreateDate())
				                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
				                .build();
	}

	
}
