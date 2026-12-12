import java.util.ArrayList;
import java.util.List;

public class ContactService {

	private List<Contact> contactList = new ArrayList<Contact>();

	
	public ContactService() {
		
	}
	
	public Contact findContact(String contactID) {
		
		Contact tempContact = null;
		for (int i = 0; i < contactList.size(); i++) {
			if (contactID == contactList.get(i).getContactID()) {
				tempContact =  contactList.get(i);
			}
		}
		return tempContact;
	}
	
	public int getListLength() {
		return this.contactList.size();
	}
	
	public void addContact(String contactID) {
		Contact tempContact = findContact(contactID);
		if (tempContact == null) {
			contactList.add(new Contact(contactID));
		}
		else {
			throw new IllegalArgumentException("Contact already exists in list");
		}
	}
	
	public void deleteContact(String contactID) {
		int tempIndex = -1;
		for (int i = 0; i < contactList.size(); i++) {
			if (contactID == contactList.get(i).getContactID()) {
				tempIndex = i;
			}
		}
		
		if (tempIndex == -1) {
			throw new IllegalArgumentException("Contact does not exist in list");
		}
		else {
			contactList.remove(tempIndex);
		}
	}
	
	public void updateFirstName(String contactID, String firstName) {
		Contact tempContact = findContact(contactID);
		tempContact.setFirstName(firstName);
	}
	
	public void updateLastName(String contactID, String lastName) {
		Contact tempContact = findContact(contactID);
		tempContact.setLastName(lastName);
	}
	
	public void updatePhoneNumber(String contactID, String phoneNumber) {
		Contact tempContact = findContact(contactID);
		tempContact.setPhoneNumber(phoneNumber);
	}
	
	public void updateAddress(String contactID, String address) {
		Contact tempContact = findContact(contactID);
		tempContact.setAddress(address);
	}
}
