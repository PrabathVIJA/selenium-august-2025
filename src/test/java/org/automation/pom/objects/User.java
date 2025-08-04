package org.automation.pom.objects;

public class User {

	private String userName;
	private String password;
public User(String userName, String password) {
		this.userName = userName;
		this.password = password;
	}
	//	private String firstName;
//	private String lastName;
//	private String billingAddress;
//	private String city;
//	private String postalCode;
//	private String email;
	public String getUserName() {
		return userName;
	}
//	public void setUserName(String userName) {
//		this.userName = userName;
//	}
	public String getPassword() {
		return password;
	}
//	public void setPassword(String password) {
//		this.password = password;
//	}
	
	
	
}
