# IT Helpdesk Ticket Management System

A core Java console application for recording and tracking IT support requests. This is an AI-assisted learning project, not a production helpdesk.

## Features
- Create tickets with automatically assigned IDs, categories and priorities.
- View and search tickets by ID.
- Update status: Open, In Progress or Resolved.
- Count tickets by status.
- Save records locally in a tab-separated file and reload on restart.

## Run
Requires JDK 8 or later. Open a terminal in this folder:

```sh
javac Ticket.java Main.java
java Main
```

Try creating a software ticket, searching its ID, updating its status and checking statistics. Exit and restart to check persistence.

## Java concepts
Classes, objects, encapsulation, ArrayList, Scanner, loops, switch, methods, exception handling and file handling.

## Files
- `Ticket.java`: ticket model.
- `Main.java`: menu, operations and storage.
- `tickets.tsv`: generated locally at runtime; not tracked in Git.

## Limitations
Single-user console prototype; no authentication, database, ticket assignment or network access. Use fictional issue descriptions only.
