package api.payload;

public class User {
	
	 int id=0;
	 String username;
	  String firstName;
	  String lastName;
	  String Email;
	  String password;
	  String phoneNumber;
	  int userStatus=0;
	  
	  
	  public int getId() {
		  return id;
	  }
	  public void setId(int id) {
		  this.id = id;
	  }
	  public String getUsername() {
		  return username;
	  }
	  public void setUsername(String username) {
		  this.username = username;
	  }
	  public String getFirstName() {
		  return firstName;
	  }
	  public void setFirstName(String firstName) {
		  this.firstName = firstName;
	  }
	  public String getLastName() {
		  return lastName;
	  }
	  public void setLastName(String lastName) {
		  this.lastName = lastName;
	  }
	  public String getEmail() {
		  return Email;
	  }
	  public void setEmail(String email) {
		  Email = email;
	  }
	  public String getPassword() {
		  return password;
	  }
	  public void setPassword(String password) {
		  this.password = password;
	  }
	  public String getPhoneNumber() {
		  return phoneNumber;
	  }
	  public void setPhoneNumber(String phoneNumber) {
		  this.phoneNumber = phoneNumber;
	  }
	  public int getUserStatus() {
		  return userStatus;
	  }
	  public void setUserStatus(int userStatus) {
		  this.userStatus = userStatus;
	  }
	  
		
	  
	  
}
