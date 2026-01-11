# CodeTech_Task 3

Company : CodeTech IT Solutions

Name : KP SUMANTH

Intern ID : CT12DR1418

Domain : Java Programming

Duration : 12 Weeks

Mentor : Neela Santhosh

# Project Overview

This project is a client–server chat application developed using Java Sockets and Multithreading.
The server can handle multiple clients at the same time, and all connected clients can communicate with each other in real time.

->The application follows a TCP-based client–server architecture, where:

One server listens for incoming connections

Each client connects to the server

Every client is handled using a separate thread

# Technologies Used

Java (JDK 17+ / 25)

Java Sockets (TCP)

Multithreading

VS Code


# How the Application Works
🔹 Server Side

The server runs on a fixed port (5000)

It waits for clients to connect

For every new client, a new thread is created using ClientHandler

Messages from one client are broadcast to all other connected clients

🔹 Client Side

Each client connects to the server using a socket

A separate thread listens for messages from the server

The main thread sends user messages to the server

# Features

1.Supports multiple clients

2.Real-time message broadcasting

3.Uses multithreading

4.Simple and modular code structure

5.Command-line based interaction

# Commands
Start the Server - java -cp . server.ChatServer

Start the client(n) - java -cp . client.ChatClient


# Outputs

<img width="897" height="221" alt="Image" src="https://github.com/user-attachments/assets/5a177e65-75d6-42a6-a68d-b218df532af1" />

<img width="844" height="253" alt="Image" src="https://github.com/user-attachments/assets/b34a02af-26f7-4637-a2fe-7009eeb61bb0" />

<img width="844" height="253" alt="Image" src="https://github.com/user-attachments/assets/22549193-2faf-4187-9423-3c27c65ef8c7" />

<img width="817" height="225" alt="Image" src="https://github.com/user-attachments/assets/aa627993-40d1-4160-8b86-9000e32ad367" />

<img width="825" height="252" alt="Image" src="https://github.com/user-attachments/assets/57b3464c-48b8-429f-af56-299af3e196f6" />

<img width="907" height="740" alt="Image" src="https://github.com/user-attachments/assets/9af99c6a-bae6-4e44-9409-6195065ae56b" />

