# Auction bid bot

A bot that will bid on ad auctions built in Java.

## Getting Started

### Prerequisites

 - Java JDK 8 or higher

### Clone the repository

```bash
git clone <repository-url>
```

### Starting the bot locally

Navigate to the folder:
```bash
cd playtech_task_2026/src/main
```
Compile the project:
```bash
javac Main.java
```

Run the bot ( optional argument of starting amount can be given ):
```bash
java Main 10000
```
The default starting amount is 10 000 000.

The console will print out your ad category and after giving it an input of the video, it will output the start and max bid for it:
e.g.
```
ASMR
video.viewCount=1,video.category=ASMR,video.commentCount=1,viewer.subscribed=Y,viewer.age=18-24,viewer.gender=M,viewer.interests=Music
1 1
```