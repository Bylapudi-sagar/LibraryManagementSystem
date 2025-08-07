# 📚 Library Management System (Task 3 – ElevateLabs Internship)

A simple console-based Library Management System built using Java, focusing on core Object-Oriented Programming (OOP) concepts like Abstraction, Encapsulation, Inheritance, and Polymorphism.

---

## 📌 Project Objectives

- Create a multi-class Java project using core OOP principles
- Manage books and users with functionality to:
  - Add new books
  - Issue books to a user
  - Return books from a user
  - Display summary of user transactions
- Handle exceptions gracefully without crashing the program

---

## 🛠️ Technologies Used

- Java 8+
- Eclipse IDE
- Console (Terminal) for I/O

---

## 🧱 Project Structure

elevateLabs_task3/
│
├── Book.java # Book class with properties and issue/return methods
├── User.java # User class with book tracking
├── Library.java # Core logic for issuing/returning books
├── Main.java # User interaction and flow
└── README.md # Project documentation


---

## 📋 Features

- 📖 Add multiple books via user input
- 👤 Create a user dynamically with ID and name
- 🌀 Issue and return books using loops
- ✅ Validates input and handles exceptions
- 📊 Shows transaction summary at the end

---

## ▶️ How to Run

1. Clone or download the repo  
2. Open in Eclipse IDE
3. Run `Main.java`  
4. Interact using the console

---

## 🔐 OOP Concepts Used

| Concept        | Implementation                                                                 |
|----------------|--------------------------------------------------------------------------------|
| Abstraction    | Hides internal logic in methods like `issueBook()` and `returnBook()`                 |
| Encapsulation  | Private fields in classes with controlled access                               |
| Inheritance    | Can be extended further to support Admins, BookTypes, etc.                     |
| Polymorphism   | Can be applied with method overriding if further extended                      |

---

## 💡 Sample Output

How many books do you want to add? 5

Enter details for Book 1
Enter Book ID: 401
Enter Book Title: A suitable boy
Enter Book Author:  Vikram Seth

Enter details for Book 2
Enter Book ID: 108
Enter Book Title: A village by the sea
Enter Book Author:  Anita Desai

Enter details for Book 3
Enter Book ID: 12
Enter Book Title: Bharat Bharati
Enter Book Author: Maithaill Bharan

Enter details for Book 4
Enter Book ID: 789
Enter Book Title: Godan
Enter Book Author: Prem Chand

Enter details for Book 5
Enter Book ID: 234
Enter Book Title: Being Indian
Enter Book Author:  Pawan Varma

Enter your user ID: 345
Enter your name: Kiran Kumar
Enter Book ID to issue (or 0 to stop): 12
Book issued to Kiran Kumar
Enter Book ID to issue (or 0 to stop): 234
Book issued to Kiran Kumar
Enter Book ID to issue (or 0 to stop): 108
Book issued to Kiran Kumar
Enter Book ID to issue (or 0 to stop): 0
Enter Book ID to return (or 0 to stop): 0

 Transaction Summary for Kiran Kumar (User ID: 345)
 Books still issued to you:
 - Bharat Bharati by Maithaill Bharan
 - Being Indian by  Pawan Varma
 - A village by the sea by  Anita Desai

 Please return the above books on time to avoid penalties.

 Thank you for using our Library Management System.


---

## 🙌 Author

Bylapudi Sagar – ElevateLabs Java Developer Internship  
Feel free to reach out for feedback or collaboration!

---

## 📎 Submission

✔️ Task 3 Completed  
🔗 GitHub Repository: https://github.com/Bylapudi-sagar/LibraryManagementSystem



