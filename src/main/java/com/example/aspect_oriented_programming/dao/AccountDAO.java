package com.example.aspect_oriented_programming.dao;

import com.example.aspect_oriented_programming.Account;

import java.util.List;

public interface AccountDAO {
	List<Account> findAccounts();

	List<Account> findAccounts(boolean tripWire);

	void addAccount(Account account, boolean vipFlag);

	boolean doWork();

	public String getName();

	public void setName(String name);

	public String getServiceCode();

	public void setServiceCode(String serviceCode);

}
