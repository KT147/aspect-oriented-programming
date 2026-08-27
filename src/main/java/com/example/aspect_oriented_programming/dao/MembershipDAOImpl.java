package com.example.aspect_oriented_programming.dao;

import org.springframework.stereotype.Repository;

@Repository
public class MembershipDAOImpl implements MembershipDAO{

	@Override
	public boolean addMember() {
		System.out.println(getClass() + " Adding a membership account");
		return true;
	}

	@Override
	public void goToSleep() {
		System.out.println(getClass() + " going to sleep");
	}
}
