# Taskwise-AI
> **A Personal Learning Journey**: This is my side project built to explore modern web development, AI integration, and full-stack application architecture. Through building Taskwise-AI, I gained hands-on experience with React, TypeScript, Firebase, and AI APIs while creating something practical.
## 🎯 About This Project
**Taskwise-AI** started as my self-learning project to understand how modern web applications are built from scratch. I wanted to challenge myself by combining multiple technologies I was curious about: React for the frontend, Firebase for backend services, and AI integration through LangChain and Google's Generative AI.
**What I Learned:**
- Building a full-stack application with React, TypeScript, and Node.js
- Implementing real-time data synchronization with Firebase Realtime Database
- Integrating AI capabilities using LangChain and Google Generative AI
- State management patterns with Zustand
- User authentication and authorization flows
- RESTful API design and implementation
---

##  Project Setup & Usage
**How to install and run your project:**  
  
- Clone the repository:  
  - `git clone https://github.com/InfiniteVoidLoop/Taskwise-AI.git`  
  - `cd Taskwise-AI`

- Install dependencies:  
  - `npm install`  

- Run the backend server:  
  - `npm run start`  

- Run the frontend in development mode:  
  - `npm run dev`  

  
##  Deployed Web URL or APK file
[https://taskwise-ai-rho.vercel.app]

##  Demo Video
**Demo video link (≤ 2 minutes):**  
**Video Upload Guideline:** when uploading your demo video to YouTube, please set the visibility to **Unlisted**.  
- “Unlisted” videos can only be viewed by users who have the link.  
- The video will not appear in search results or on your channel.  
- Share the link in your README so mentors can access it.  

[\[Link youtube\]](https://www.youtube.com/watch?v=wpw-pAGpQS4)

## Project Architecture
### Overall Architecture

```
┌────────────────────────────────────────────────────────────┐
│                        Frontend (React)                    │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Components  │  │    Zustand   │  │  AI Client   │      │
│  │              │←→│    Stores    │←→│  (LangChain) │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└────────────────────────────────────────────────────────────┘
                            ↕ (REST API)
┌────────────────────────────────────────────────────────────┐
│                     Backend (Express.js)                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │    Routes    │→ │   Handlers   │→ │ Controllers  │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└────────────────────────────────────────────────────────────┘
                            ↕
┌────────────────────────────────────────────────────────────┐
│                  Firebase Services                         │
│  ┌──────────────┐  ┌─────────────────────────────────┐     │
│  │ Auth Service │  │   Realtime Database (JSON)      │     │
│  └──────────────┘  └─────────────────────────────────┘     │
└────────────────────────────────────────────────────────────┘
```


##  Project Introduction

### a. Overview

Taskwise-AI is an intelligent task management and productivity application designed to support the users organize and track their tasks efficiently. It has a user-friendly interface with AI-powered insights which allows users to create and manage their tasks better.

### b. Key Features & Function Manual

 
**Key Features:**  
- **Task Management:** Easily add, edit, delete, and categorize.
- **AI-Powered:** The app provides AI which can create task for user.  
- **Progress Tracking:** Visualize progress in order to help users manage their tasks efficiently.  
- **Date-Based Tasks:** Assign specific dates to tasks and view them in a calendar for better scheduling.  
- **Account Management:** Users can create accounts, log in/out, and manage their profile securely.  

**Function Manual:**  
1. **Add a Task:** Click the “Add Task” button, enter task details (title, description, category), and save.  
2. **Edit a Task:** Select an existing task, modify details, and save changes.  
3. **Delete a Task:** Click the delete icon to remove a task.  
4. **Categorize Tasks:** Assign tasks to custom categories for better organization.  
5. **AI ChatBot:** Support users adding their tasks.  
6. **Mark as Completed:** Check the box next to a task to mark it as done and update progress statistics.  

### c. Unique Features (What’s special about this app?) 

 
- **Calendar Integration:** Tasks are displayed in a calendar view for clear visualization of finished and unfinished tasks.  
- **AI Task Creation:** The app’s AI can automatically generate tasks for users based on their inputs, saving time and improving planning.  
- **Progress Insights:** Provides visualization of task completion to help users improve efficiency.  
- **Account Management:** Managing user accounts, including sign up, log in/out, and profile settings, to provide a personalized and secure experience.

### d. Technology Stack and Implementation Methods


**Frontend:**  
- **React:** Core framework for building front-end.  
- **TypeScript:** Ensures type safety and better code maintainability.  
- **Vite:** Fast development server and build tool.  
- **MUI (Material-UI):** Provides ready-made UI components and date pickers.  
- **Zustand:** State management for tasks, categories, and user data.  
- **Dayjs:** Handles date manipulation for tasks and calendar features.  

**Backend:**  
- **Node.js & Express:** Provides REST API endpoints for user accounts, task management, and AI integration.  
- **Firebase:** Authentication, real-time database.    
- **Axios:** Handles HTTP requests between frontend and backend.  
- **CORS:** Manage cross-origin requests and environment variables securely.  

**AI Integration:**  
- **LangChain & OpenAI APIs:** AI framework for integrating AI and tool calling.
- **@langchain/google-genai:** Integration Google AI services.  


### e. Service Architecture & Database structure (when used)


**Service Architecture:**  
- **Realtime Database:** Firebase Realtime Database stores all user data, tasks, categories, and progress in real-time.  
- **Authentication:** Firebase Authentication manages secure user sign-up, login, and logout.  

**Database Structure (Firebase Realtime Database – JSON tree):**

    {
      "users": {
        "UID_1": [
          {
            "title": "NAVER AI HACKATHON",
            "description": "Complete project and submit",
            "category": "Learning",
            "timestamp": 1734806400000,
            "marked": true
          },
          {
            "title": "Docker",
            "description": "Learn docker",
            "category": "Learning",
            "timestamp": 1734713600000,
            "marked": true
          }
        ],
        "UID_2": [ ... ]
      }
    }


**Flow Overview:**  
1. User logs in → Backend authenticates via Firebase.  
2. Frontend fetches user tasks and categories → Renders tasks in list/calendar view.  
3. User adds/edits/deletes tasks → Backend updates the database.  
4. AI ChatBot can create tasks → Calling tool → Updates tasks in the database.  

---
## 🙏 Acknowledgments
This project was developed as part of my self-learning journey and was submitted to the NAVER AI Hackathon. Building Taskwise-AI taught me invaluable lessons about full-stack development, AI integration, and what it takes to ship a complete product.
---

**Built with curiosity and lots of coffee ☕**  
*Feel free to reach out if you have questions or want to discuss the technical decisions!*
