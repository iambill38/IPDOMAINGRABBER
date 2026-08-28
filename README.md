
# IP Address Lookup Tool

A simple Java desktop application that allows users to look up the IP address of a domain and view information about their local computer.

The project was built using Java Swing and Java's networking classes.

## Features

- Look up the IP address of a domain
- Display the entered domain and resolved IP address
- Display the local computer's hostname
- Display the local computer's IP address
- Handle invalid or empty domain input
- Display error messages when a domain cannot be resolved

## Technologies Used

- Java
- Java Swing
- Java AWT
- Java Networking API
- InetAddress

## How It Works

The application uses Java's `InetAddress` class to perform the domain lookup.

For example, when a user enters:

```text
google.com
```

The application uses:

```java
InetAddress inetAddress = InetAddress.getByName(domain);
String ipAddress = inetAddress.getHostAddress();
```

The returned IP address is then displayed in the GUI.

The application also uses `InetAddress.getLocalHost()` when it starts to retrieve the local computer's hostname and IP address.

## Running the Project

Make sure you have the Java Development Kit (JDK) installed.

Compile the files:

```bash
javac DomainIpAdressGui.java IPaddressdomain.java
```

Then run:

```bash
java IPaddressdomain
```

## Project Structure

```text
IP-Address-Lookup-Tool/
│
├── DomainIpAdressGui.java
├── IPaddressdomain.java
├── screenshot.png
└── README.md
```

## Error Handling

The application checks whether a domain has been entered before performing a lookup.

It also handles `UnknownHostException` if Java is unable to resolve the requested domain.

## Purpose

This project was built to practice Java Swing GUI development, event handling, exception handling, and basic networking concepts.

## Future Improvements

Some features I may add in the future:

- IPv6 support
- Multiple IP address results
- Lookup history
- Copy IP address button
- Clear button
- Reverse DNS lookup
- Improved GUI design

## Author

Bill Kongolo

Built as a Java learning project.
