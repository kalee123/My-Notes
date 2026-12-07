# Library Management System

## Problem definition

A library management system (LMS) is software that automates the activities of a library. It organises and maintains the records of a large number of books and members in a systematic way.

- A **librarian** uses it to track the number of books in the library.
- It keeps records of **new books**, **borrowed books with due dates**, **members who borrowed books**, **returned books**, and **fines for late returns**.
- It stores and updates the **complete library database**.
- It also supports the physical library: a user can find a **book's position in the library** and **search whether a book is currently available**.

## What the design must cover

1. **Search**: search and manage books and other resources by various attributes (title, author, category, etc.).
2. **Borrowing workflows**: handle borrowing, returning, and reserving books.
3. **Roles**: manage user roles (librarian, member) and their permissions.
4. **Fines and renewals**: calculate fines for overdue books and support renewing borrowed books.

## Questions the interviewer may ask

Settle these before designing, because each answer changes the design.

| Topic | Question |
|-------|----------|
| **Versatility (actors)** | Can only a librarian use the software, or all library members? The actors of the system must be fixed first. |
| **Book reservation** | What is the mechanism of book reservation? |
| | Can a member reserve a book again if it is already reserved? |
| | How does the status of the book change when a member returns a book? |
| **Book renewal** | What is the mechanism of book renewal if a member wants to hold a book for longer? |
| **Fine management** | How is the fine calculated and deducted if the book is returned late? |

## Requirements

| # | Requirement |
|---|-------------|
| R1 | The system should store information about books and members, and maintain a complete log of all book borrowing, return, reservation, and renewal transactions. |
| R2 | Every book must have a unique identification number and detailed information, including rack/location in the library. |
| R3 | Each book should include the ISBN, title, author name, subject, and publication date. |
| R4 | A book can have multiple copies; each physical copy is a distinct book item with a unique ID. |
| R5 | The system must support two types of users: librarian and member, each with a library card and a unique card number. |
| R6 | Every user must have a library card with a unique card number. |
| R7 | Members can borrow a maximum of 10 books at a time. |
| R8 | A member can borrow a book for 15 days. |
| R9 | Only one member can reserve each book item at a time. |
| R10 | The system must record who issued, reserved, or renewed a book item and on which date. |
| R11 | According to policy limits, the system must allow members to renew borrowed books. |
| R12 | The system should notify members if a book is not returned by the due date or when a reserved book becomes available. |
| R13 | If a book is unavailable, a member should be able to reserve it for when it becomes available. |
| R14 | The system should allow users to search for books by title, author, subject, or publication date. |

## The simplest story

Before designing for all four points, start with one path through the system:

> A member borrows a book and returns it.

Everything else is an upgrade to this story.
