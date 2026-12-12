#include "Contact.h"

Contact::Contact(string contactID) {
		this->setID(contactID);
		this->setFirstName("default");
		this->setLastName("default");
		this->setPhoneNumber("default");
		this->setAddress("default");
	}

	string Contact::getContactID() {
		return this->contactID;
	}

	string Contact::getFirstName() {
		return this->firstName;
	}

	string Contact::getLastName() {
		return this->lastName;
	}

	string Contact::getPhoneNumber() {
		return this->phoneNumber;
	}

	string Contact::getAddress() {
		return this->address;
	}
		
	void Contact::setID(string contactID) {
			if (contactID.empty()) {
				throw invalid_argument("Contact ID cannot be null");
			}
			else if (contactID.length() > 10) {
				throw invalid_argument("Contact ID too long");
			}
			else {
				this->contactID = contactID;
			}
		}

		
	void Contact::setFirstName(string firstName) {
			if (firstName.empty()) {
				throw invalid_argument("first name is null");
			}
			else if (firstName.length() > 10) {
				throw invalid_argument("first name is too long");
			}
			this->firstName = firstName;
		}

	void Contact::setLastName(string lastName) {
			if (lastName.empty()) {
				throw invalid_argument("last name is null");
			}
			else if (lastName.length() > 10) {
				throw invalid_argument("last name is too long");
			}
			this->lastName = lastName;
		}

		void Contact::setPhoneNumber(string phoneNumber) {
			if (phoneNumber.empty()) {
				throw invalid_argument("phone number is null");
			}
			else if (phoneNumber.length() > 10) {
				throw invalid_argument("phone number is too long");
			}
			this->phoneNumber = phoneNumber;
		}

		void Contact::setAddress(string address) {
			if (address.empty()) {
				throw invalid_argument("address is null");
			}
			else if (address.length() > 30) {
				throw invalid_argument("address is too long");
			}
			this->address = address;
		}
