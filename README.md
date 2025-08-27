Online Examination System in Java
This is a comprehensive, console-based Online Examination System developed in Java. The application simulates a real-world testing environment where users can log in, update their profiles, and take a time-bound, multiple-choice question (MCQ) exam.

Overview
This project is a demonstration of core Java programming concepts and Object-Oriented Programming (OOP) principles. It is designed to be a standalone command-line application that manages the entire examination process, from user authentication to final score calculation. The system ensures that a user is authenticated before they can access features like updating their profile or starting the exam.

Key Features

🔐 Secure User Authentication: A robust login system that requires a correct username and password for a user to access the exam functionalities.

👤 Profile & Password Management: Once logged in, users have the ability to update their profile information, including their name and password.

⏱️ Timed Examination: The core of the application is a timed exam. A countdown is initiated once the exam starts, and the system will automatically submit the answers when the time expires.

📝 Interactive MCQ Session: The system presents a series of multiple-choice questions, and the user can select an answer for each one within the given time limit.

📊 Automatic Grading & Submission: Upon completion or when the timer runs out, the exam is automatically submitted. The system grades the answers and immediately displays the final score to the user.

↪️ Session Management: The application maintains the user's session, ensuring that only logged-in users can access protected actions. It also includes a secure logout feature.

🎨 Enhanced Console UI: The application uses ANSI escape codes to provide a colored and more interactive user experience in the console, making it more intuitive and visually appealing.

Technologies Used
Language: Java
