#include "ContactService.h"

ContactService::ContactService() {}

Contact ContactService::findContact(string contactID) {
	Contact tempContact = Contact("null");
	for (int i = 0; i < contactList.size(); i++) {
		if (contactID == contactList.at(i).getContactID()) {
			tempContact = contactList.at(i);
		}
	}
	return tempContact;
}

int ContactService::getListLength() {
	return this->contactList.size();
}

void ContactService::addContact(string contactID) {
	Contact tempContact = findContact(contactID);
	if (tempContact.getContactID() == "null") {
		contactList.push_back(Contact(contactID));
	}
	else {
		throw invalid_argument("Contact already exists in list");
	}
}

void ContactService::deleteContact(string contactID) {
	int tempIndex = -1;
	for (int i = 0; i < contactList.size(); i++) {
		if (contactID == contactList.at(i).getContactID()) {
			tempIndex = i;
		}
	}

	if (tempIndex == -1) {
		throw invalid_argument("Contact does not exist in list");
	}
	else {
		contactList.erase(contactList.begin() + tempIndex);
	}
}

void ContactService::updateFirstName(string contactID, string firstName) {
	Contact tempContact = findContact(contactID);
	tempContact.setFirstName(firstName);
}

void ContactService::updateLastName(string contactID, string lastName) {
	Contact tempContact = findContact(contactID);
	tempContact.setLastName(lastName);
}

void ContactService::updatePhoneNumber(string contactID, string phoneNumber) {
	Contact tempContact = findContact(contactID);
	tempContact.setPhoneNumber(phoneNumber);
}

void ContactService::updateAddress(string contactID, string address) {
	Contact tempContact = findContact(contactID);
	tempContact.setAddress(address);
}