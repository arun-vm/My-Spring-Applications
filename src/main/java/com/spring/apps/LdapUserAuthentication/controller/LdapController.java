package com.spring.apps.LdapUserAuthentication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LdapController {

	@GetMapping
	public String getTheResponse(){
		return "Ldap Application without Authentication";
	}
	
}
