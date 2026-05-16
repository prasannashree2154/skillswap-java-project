# skillswap-java-project
SkillSwap is a full-stack web application that helps users exchange skills.

A user can:

Register
Enter skill they can teach
Enter skill they want to learn
System finds matching users automatically
Example
User 1 teaches Java, learns React
User 2 teaches React, learns Java

System matches them.

Technologies Used
Java
Spring Boot
HTML
CSS
MySQL
Spring Data JPA
Maven
Thymeleaf
Main Features
1. Registration

User enters:

Name
Email
Teach Skill
Learn Skill

Saved in database.

2. Dashboard

Main page after registration.

Used to access project features.

3. Smart Matching

System checks:

learnSkill = another user's teachSkill

Then shows matching users.

4. Match Display

Shows:

Name
Email
Skills
5. Database Storage

All users are stored in MySQL.

Data remains even after restart.

Project Flow

Register
↓
Data saved in MySQL
↓
Dashboard opens
↓
Find Match clicked
↓
System searches matching users
↓
Displays result

Project Architecture
Controller → handles requests
Service → matching logic
Repository → database access
Entity → user data model
Frontend → UI pages
