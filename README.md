# task6

Homework: Library Management System
Part 1 — Object Comparison
Create a Book class with the following fields:
title


author


genre


publicationYear


Implement:
Constructor


Getters


toString()


Override:
equals(Object o)


hashCode()
In the main method, create multiple Book objects and compare them using == and equals().

Part 2 — Collections
Create a Library class that stores books in a collection.
Implement functionality to:
Add a book


Remove a book


Search books by title


Search books by author


Search books by genre


Display all books


Count the total number of books


All operations must be implemented using traditional collection handling and loops(without stream and lambda).

Part 3 — Comparable and Comparator
Define the natural ordering of Book objects using Comparable.
Natural ordering: by title


Create separate Comparator implementations to sort books:
By author


By publication year


Extend the Library functionality to display books sorted using each ordering strategy.

Main Method
Demonstrate:
Object comparison (== vs equals)


Collection operations


Sorting using Comparable and Comparator

