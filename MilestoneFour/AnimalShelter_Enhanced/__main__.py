import sys

from AnimalShelter import AnimalShelter
import base64
import json


def main():
    animals = AnimalShelter()  # initialize database
    if check_password(load_credentials()):
        # Authentication Success, give access to database here
        return
    else:
        sys.exit()  # Authentication Failure, exit program


def load_credentials() -> json:
    with open("local_password_storage.json", "r") as jsonfile:
        credentials = json.load(jsonfile)
        print(credentials)
        return credentials


def check_password(credentials) -> bool:
    username = input("Enter your username: ")
    password = input("Enter your password: ")

    for user in credentials["users"]:
        if user["username"] == username:
            if base64.b64decode(user["password"]).decode("UTF-8") == password:
                return True

    return False


if __name__ == "__main__":
    main()
