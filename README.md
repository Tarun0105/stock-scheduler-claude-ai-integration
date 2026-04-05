# 📈 Stock Market Email Scheduler (Claude AI)

A Spring Boot application that automatically generates short-term stock recommendations using Claude AI and sends them via email on a scheduled basis.

---

## 🚀 Features

- ⏰ Scheduled job using Spring Boot Scheduler
- 🤖 AI-powered stock recommendations via Claude API
- 📧 Automated email delivery using Gmail SMTP
- 🔐 Secure configuration using environment variables
- ⚙️ Configurable cron scheduling

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Scheduler
- Spring WebFlux (WebClient)
- Gradle
- Claude AI API
- Gmail SMTP

---


---

## ⚙️ Configuration

### 🔐 Environment Variables

Set the following environment variables before running the application:

```bash

MAIL_USERNAME=your_email@gmail.com
MAIL_PASSWORD=your_app_password
CLAUDE_API_KEY=your_claude_api_key

```
### ▶️ How to Run
1. Clone the Repository
```bash

git clone https://github.com/Tarun0105/stock-scheduler-claude-ai-integration.git
```
2. Set Environment variables
```bash

$env:MAIL_USERNAME="your_email@gmail.com"
$env:MAIL_PASSWORD="your_app_password"
$env:CLAUDE_API_KEY="your_api_key"
```

3. Run the Application

```bash

./gradlew bootRun
```
⏰ Scheduler Details
0 0 6 * * ?

👉 Runs every day at 6:00 AM IST

### 📧 Sample Output (Email)

Subject: Daily Stock Recommendation

Recommended Stock: XYZ Ltd

Buy Price: ₹XXX

Target Price (4 days): ₹XXX

Reason: Strong technical breakout with positive momentum...

### 🔮 Future Enhancements
- Store recommendations in a database
- Track profit/loss performance
- Add retry & fallback mechanisms
- Improve AI prompt for better accuracy
- Deploy to cloud (GCP / AWS)