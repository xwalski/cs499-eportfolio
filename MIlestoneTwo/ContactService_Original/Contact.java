
public class Contact {
	private String contactID;
	private String firstName;
	private String lastName;
	private String phoneNumber;
	private String address;
	
	
	public Contact(String contactID) {
		setID(contactID);
		setFirstName("default");
		setLastName("default");
		setPhoneNumber("default");
		setAddress("default");
	}
	
	public Contact(String contactID, String firstName, String lastName, String phoneNumber, String address) {
		setID(contactID);
		setFirstName(firstName);
		setLastName(lastName);
		setPhoneNumber(phoneNumber);
		setAddress(address);
	}
	
	private void setID(String contactID) {
		if (contactID == null) {
			throw new IllegalArgumentException("Contact ID cannot be null");
		}
		else if (contactID.length() > 10) {
			throw new IllegalArgumentException("Contact ID too long");
		}
		else {
			this.contactID = contactID;
		}
	}
	
	public String getContactID() {
		return this.contactID;
	}
	
	public void setFirstName(String firstName) {
		if (firstName == null) {
			throw new IllegalArgumentException("first name is null");
		}
		else if (firstName.length() > 10) {
			throw new IllegalArgumentException("first name is too long");
		}
		this.firstName = firstName;
	}
	
	public String getFirstName() {
		return this.firstName;
	}
	
	public void setLastName(String lastName) {
		if (lastName == null) {
			throw new IllegalArgumentException("last name is null");
		}
		else if (lastName.length() > 10) {
			throw new IllegalArgumentException("last name is too long");
		}
		this.lastName = lastName;
	}
	
	public String getLastName() {
		return this.lastName;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber == null) {
			throw new IllegalArgumentException("phone number is null");
		}
		else if (phoneNumber.length() > 10) {
			throw new IllegalArgumentException("phone number is too long");
		}
		this.phoneNumber = phoneNumber;
	}
	
	public String getPhoneNumber() {
		return this.phoneNumber;
	}
	
	public void setAddress(String address) {
		if (address == null) {
			throw new IllegalArgumentException("address is null");
		}
		else if (address.length() > 30) {
			throw new IllegalArgumentException("address is too long");
		}
		this.address = address;
	}
	
	public String getAddress() {
		return this.address;
	}
}
