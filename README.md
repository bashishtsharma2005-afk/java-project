# Notification Scheduler

A menu-driven Java console application that schedules notifications and sends them in the correct time order. Built for the **Data Structures and Algorithms (DSA)** course, **Project PS No. 74**.

| | |
|---|---|
| **Student** | Bashisht Kumar (ERP ID: RU-25-10377) |
| **Programme** | B.Tech Computer Science & Engineering (Full Stack) in association with Google, 3rd Semester, Section M |
| **Course** | DSA - RU-100-01-00029 |
| **Guide** | Abhijeet Dutta, Technical Trainer |
| **University** | Rungta International Skills University, Bhilai, Chhattisgarh |

## Features

- Schedule a notification with a time (`HH:MM`, 24-hour) and a message.
- Add a **recurring reminder** that repeats at a fixed interval (1 to 1440 minutes, at most 10 active).
- **Process due notifications**: for the current time you enter, every due notification is sent, earliest first.
- Cancel a notification by its ID; a cancelled notification is never sent.
- View all pending notifications in time order.
- Input validation: invalid times (for example `25:90`), empty messages and duplicate notifications (same time and message) are rejected.
- Pending notifications are saved to `notifications.txt` and loaded again at start-up.

## Data structures and algorithms used

| Concept | Where it is used |
|---|---|
| `PriorityQueue` | Keeps pending notifications ordered by scheduled time (earliest at the front) |
| `Queue` | Holds due notifications and sends them in first-in-first-out order |
| Circular queue (manual, array based) | Holds the next occurrence of recurring reminders until they go back to the `PriorityQueue` |
| Greedy rule | Always selects the due notification with the earliest scheduled time first |
| File handling | Saves and loads `notifications.txt` |

## Requirements

- JDK 8 or later (JDK 17 or later recommended)
- A terminal or command prompt

## How to run

**Option 1: compile and run**

```bash
javac NotificationScheduler.java
java NotificationScheduler
```

**Option 2: run the source file directly (JDK 11 or later)**

```bash
java NotificationScheduler.java
```

Run the program from the folder where you want `notifications.txt` to be created.

## Menu

```
1. Schedule Notification
2. Cancel Notification
3. Process Due Notifications
4. View Pending
5. Add Recurring Reminder
6. Exit
```

The scheduler works on a single day (00:00 to 23:59). The "current time" is entered by the user when processing, so the program can be tested without waiting. A recurring reminder stops for the day when its next time would pass 23:59.

## Sample run

Schedule 10:20 and 10:10, then process at 10:15:

```
Enter choice: 1
Time (HH:MM): 10:20
Message: Submit report
Notification scheduled: N101 | 10:20

Enter choice: 1
Time (HH:MM): 10:10
Message: Team meeting
Notification scheduled: N102 | 10:10

Enter choice: 3
Current time (HH:MM): 10:15
Sent: Notification scheduled for 10:10 | N102 | Team meeting

Enter choice: 4
1. N101 | 10:20 | Submit report | one-time
```

The 10:10 notification is sent first, and the 10:20 notification stays pending.

## Test cases

| Case | Input | Output |
|---|---|---|
| Normal | Schedule `10:30`, message `Team meeting` | `Notification scheduled: N101 \| 10:30` |
| Boundary | Process Due at `10:15` with nothing due | `No notifications ready to send.` |
| Invalid | Schedule with time `25:90` | `Invalid time. Notification not scheduled.` |
| Greedy order | `N101` at 10:20, `N102` at 10:10, process at 10:15 | `Sent: Notification scheduled for 10:10 \| N102 \| Team meeting` |

## Time complexity

`n` = pending notifications, `k` = notifications that are due.

| Operation | Time |
|---|---|
| Add to the PriorityQueue | O(log n) |
| Duplicate check while scheduling | O(n) |
| Look at the next notification | O(1) |
| Process k due notifications | O(k log n) |
| Circular queue enqueue / dequeue | O(1) |
| Cancel by ID | O(n) |
| View all pending | O(n log n) |
| Save / load file | O(n) / O(n log n) |

## Data file format

`notifications.txt` stores one notification per line:

```
ID|HH:MM|Message|Interval
N101|10:20|Submit report|0
```

An interval of `0` means a one-time notification. The `|` character is not allowed in a message. A damaged line is skipped when the file is loaded.

## Project structure

```
NotificationScheduler.java   # the complete program (Notification, CircularQueue, NotificationScheduler)
notifications.txt            # created by the program when you exit or change the schedule
README.md
```

## Future scope

- Use the real system clock and a timer thread so notifications are sent automatically.
- Add dates and multi-day recurring schedules.
- Send notifications by e-mail or SMS.
- Add priority levels and a `HashMap` for lookup by ID.
- Add a graphical interface (Swing or JavaFX) and database storage.
