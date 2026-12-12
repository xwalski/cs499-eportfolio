from typing import List, Any

from pymongo import MongoClient
from bson.objectid import ObjectId


class AnimalShelter(object):

    # Some initialization variables have been left unmodified intentionally
    # as individual MongoDB environments and credentials will vary based
    # on development environment.
    def __init__(self):
        # Connection Variables
        USER = 'aacuser'
        PASS = 'SNHU1234'
        HOST = 'nv-desktop-services.apporto.com'
        PORT = 32062
        DB = 'AAC'
        COL = 'animals'
        # Initialize Connection
        self.client = MongoClient('mongodb://%s:%s@%s:%d' % (USER, PASS, HOST, PORT))
        self.database = self.client['%s' % (DB)]
        self.collection = self.database['%s' % (COL)]

        # Create indexes for often-used fields
        self.database.collection.create_index("animal_type")

    def create(self, data):
        if data is not None:
            createResult = self.database.collection.insert_one(data)  # data should be dictionary
            if createResult.inserted_id:  # returns true if data was inserted correctly
                return True
            else:
                return False
        else:
            raise Exception("Nothing to save, because data parameter is empty")

    def read(self, readPair):
        if readPair is not None:
            readResult = self.database.collection.find(readPair)
            if readResult is not None:
                resultList = []  # holds all documents from the read query
                for document in readResult:
                    resultList.append(document)
                return resultList
            else:
                return []
        else:
            raise Exception("Nothing to read, read parameters are empty")

    def update(self, findPair, updatePair):
        if findPair is not None:
            updateResult = self.database.collection.update_many(findPair, {"$set": updatePair})
            return updateResult.modified_count  # returns number of modified documents
        else:
            raise Exception("Nothing to update, find parameters are empty")

    def delete(self, deletePair):
        if deletePair is not None:
            deleteResult = self.database.collection.delete_many(deletePair)
            return deleteResult.deleted_count
        else:
            raise Exception("Nothing to delete, parameters are empty")
