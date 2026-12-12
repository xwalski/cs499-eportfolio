#pragma once
#ifndef CONTACT_H
#define CONTACT_H

#include <string>
#include <stdexcept>
using namespace std;

class Contact
{
	public:
		Contact(string contactID);
		string getContactID();
		string getFirstName();
		string getLastName();
		string getPhoneNumber();
		string getAddress();

		void setID(string contactID);
		void setFirstName(string firstName);
		void setLastName(string lastName);
		void setPhoneNumber(string phoneNumber);
		void setAddress(string address);

	private:
		string contactID;
		string firstName;
		string lastName;
		string phoneNumber;
		string address;
};

#endif CONTACT_H

