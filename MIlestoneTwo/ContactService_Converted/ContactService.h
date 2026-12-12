#pragma once
#ifndef CONTACTSERVICE_H
#define CONTACTSERVICE_H
#include <string>
#include <vector>
#include <stdexcept>
#include "Contact.h"
class ContactService
{
	public:
		ContactService();
		Contact findContact(string contactID);
		int getListLength();
		void addContact(string contactID);
		void deleteContact(string contactID);
		void updateFirstName(string contactID, string firstName);
		void updateLastName(string contactID, string lastName);
		void updatePhoneNumber(string contactID, string phoneNumber);
		void updateAddress(string contactID, string address);

	private:
		vector<Contact> contactList;

};

#endif CONTACTSERVICE_H