from typing import List, Any

from pymongo import MongoClient
from bson.objectid import ObjectId

class AnimalShelter(object):
    """ CRUD operations for Animal collection in MongoDB """

    def __init__(self):
        # Initializing the MongoClient. This helps to
        # access the MongoDB databases and collections.
        # This is hard-wired to use the aac database, the
        # animals collection, and the aac user.
        # Definitions of the connection string variables are
        # unique to the individual Apporto environment.
        #
        # You must edit the connection variables below to reflect
        # your own instance of MongoDB!
        #
        # Connection Variables
        #
        USER = 'aacuser'
        PASS = 'SNHU1234'
        HOST = 'nv-desktop-services.apporto.com'
        PORT = 32062
        DB = 'AAC'
        COL = 'animals'
        #
        # Initialize Connection
        #
        self.client = MongoClient('mongodb://%s:%s@%s:%d' % (USER,PASS,HOST,PORT))
        self.database = self.client['%s' % (DB)]
        self.collection = self.database['%s' % (COL)]

# Complete this create method to implement the C in CRUD.
    def create(self, data):
        if data is not None:
            createResult = self.database.collection.insert_one(data)  # data should be dictionary
            if createResult.inserted_id: # returns true if data was inserted correctly
                return True
            else:
                return False
        else:
            raise Exception("Nothing to save, because data parameter is empty")

# Create method to implement the R in CRUD.
    def read(self,readPair):
        if readPair is not None:
            readResult = self.database.collection.find(readPair)
            if readResult is not None:
                resultList = [] #holds all documents from the read query
                for document in readResult:
                    resultList.append(document)
                return resultList
            else:
                return []
        else:
            raise Exception("Nothing to read, read parameters are empty")

# Update method to implement the U in CRUD.
    def update(self, findPair, updatePair):
        if findPair is not None:
            updateResult = self.database.collection.update_many(findPair, {"$set": updatePair})
            return updateResult.modified_count #returns number of modified documents
        else:
            raise Exception("Nothing to update, find parameters are empty")

# Delete method to implement the D in CRUD.
    def delete(self, deletePair):
        if deletePair is not None:
            deleteResult = self.database.collection.delete_many(deletePair)
            return deleteResult.deleted_count
        else:
            raise Exception("Nothing to delete, parameters are empty")