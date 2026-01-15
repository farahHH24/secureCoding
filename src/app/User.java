package app;
public class User {
    private String username;
    private String name;
    private String role; 
    private String password;
    private String driverLicense;
    private String contact;
    public User(String username, String name, String role, String password, String driverLicense, String contact) {
        this.username = username;
        this.name = name;
        this.role = role;
        this.password=password;
        this.driverLicense = driverLicense;
        this.contact = contact;
    }

    public String getUsername() { 
    	return username; 
    	}
    public String getName() { 
    	return name; 
    	}

    public String getRole() { 
    	return role; }

	public String getPassword() {
		return password;
	}
	 public String getDriverLicense(){ 
		 return driverLicense;
	}
	  public String getContact()      {
		  return contact; 
	}
	  public void setDriverLicense(String driverLicense) {
	        this.driverLicense = driverLicense;
	    }

	    public void setContact(String contact) {
	        this.contact = contact;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }
	 
    }