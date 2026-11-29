# Internship Scraper

A Java program that scrapes intership listings from https://github.com/SimplifyJobs/Summer2027-Internships and notifies a user whenever a new internship drops

## The Problem
Recently, as recruiting season has picked up, it has become harder and harder to keep track of what internships come out everyday and when they do. As applications are all rolling, applying early is key, but there is no way to notify one of when these internships are released.

## How it Works
Build a Java program that periodically pull internship listings from this GitHub repo: https://github.com/SimplifyJobs/Summer2027-Internships and filters them based on custom keywords. Whenever a new relevant listing drops, the progam will send a push notification of its details. This program uses Github Actions to schedule the program ot run every 30 minutes

![System Diagram](docs/System%20Diagram%20-%20Harshil%20Gandhi.png)

## Tech Stack

- **Language:** Java
- **Libraries and External Tools:** Gson, java.net.http.HttpClient, ntfy.sh, Github Actions (schedule tasks), Maven
- **Data storage:** JSON and text files

## Setup

### What you need
- A  **GitHub account**
- A **phone** (iPhone or Android)

---

### Step 1: Install the notification app
1. On your phone, open the **App Store** (iPhone) or **Google Play Store** (Android).
2. Search for **ntfy** and install it (it is free)
3. Open the app and **allow notifications** when your phone asks (it is very important you allow notifications)

### Step 2: Choose a secret notification name
Your notifications are sent to a **topic**, which is just a name you make up. Anyone who knows this name can see your notifications, so make it hard to guess.

Recommended: Use your name plus some random letters and numbers, with no spaces.

> Example: `alex-internships-k8r3`

**Write it down.** You'll need to use this later.

### Step 3: Subscribe to your topic
1. In the ntfy app, tap the **+** button.
2. Type your topic name **exactly** as you wrote it down.
3. Tap **Subscribe**.

#### Test it (optional, but recommended)
This checks that notifications reach your phone before you set anything else up.

1. On a computer, open **Terminal**
2. Type this, replacing `your-topic-name` with your topic, and press **Enter**:
   ```
   curl -d "test" ntfy.sh/your-topic-name
   ```
3. Your phone should get a notification that says **"test"** within a few seconds.

If nothing arrives, check that the topic name in the app and in the command match exactly. It is case-senstive

### Step 4: Make your own copy of the project
1. Sign in to GitHub.
2. Go to: https://github.com/HarshilGandhi148/InternshipScraper
3. Click the **Fork** button near the top right.
4. Click **Create fork**.

You now have your own copy of the project under your GitHub account. **Do the rest of the steps in your copy.**

### Step 5: Choose what internships you want
1. In your copy, click the **data** folder, then click **filters.txt**.
2. Click the **pencil icon** (Edit) near the top right of the file.
3. Change the settings to match what you're looking for:

   | Setting | What to put | Example |
   |---|---|---|
   | **Term** | The season you're applying for | `Summer 2027` |
   | **Degree** | Your degree, or several separated by commas. Options: Bachelor's, Master's, PhD, MBA | `Bachelor's` |
   | **Keywords** | Job title words you're interested in, **one per line** | `software engineer`<br>`data analyst` |

   Keywords must stay at the **bottom** of the file.

4. Click the green **Commit changes...** button, then **Commit changes** again to save.

### Step 6: Add your topic name to the project
1. In your copy of the repo, click **Settings** (along the top of the page).
2. In the left menu, click **Secrets and variables**, then **Actions**.
3. Click the green **New repository secret** button.
4. In **Name**, type exactly: `NTFY_TOPIC`
5. In **Secret**, type your topic name from Step 2.
6. Click **Add secret**.

### Step 7: Turn it on
1. In your copy of the repo, click the **Actions** tab (along the top of the page).
2. If you see a message about workflows being disabled, click the green button **"I understand my workflows, go ahead and enable them."**
3. In the left menu, click **Internship Scraper**.
4. If you see a message saying scheduled workflows are disabled, click **Enable workflow**.
5. Click the **Run workflow** button on the right, then the green **Run workflow** button.
6. Wait about 1 to 2 minutes.

Your phone should get a notification that says **"Now tracking ___ internships."** That means it works.

From now on, it checks for new internships **every 30 minutes** and notifies you only when a new one matches your interests.

---

### What the notifications mean

| Notification | What it means |
|---|---|
| **Company: Job Title** | One new internship. Click it to open the application directly. |
| **"___ new internships"** | More than 10 new internships at within past 30 minutes, shown as one summary. Click it to see the full internship list. |
| **"Now tracking ___ internships"** | The scraper just started (or restarted). You should only get this once. |

### Changing your settings later
Edit **filters.txt** again (Step 5). The new settings apply on the next check (30 minutes).

If you add a new keyword, you will get notifications for internships that were already posted and match it.

### Turning it off
Go to the **Actions** tab → click **Internship Scraper** in the left menu → click the **three dots (...)** on the right → choose **Disable workflow**.

To turn it back on, do the same and choose **Enable workflow**.

### Troubleshooting
- **No notification after Step 7:** check that your topic name is exactly the same in the ntfy app and in Step 6. It is case-sensitive. Use Step 3 to check your topic.

## Roadmap

### MVP
- [x] Set up the GitHub repo and project file structure
- [x] Fetch job listings from the SimplifyJobs GitHub repo
- [x] Create a Listing class and parse the JSON into Listing objects
- [x] Create and load filters from a `filters.txt` file
- [x] Apply keyword filters to the listings
- [x] Track seen listings to skip ones already notified
- [x] Send ntfy push notifications for new matching listings
- [x] Schedule the script to run every 30 minutes with cron

### Additional Features
- [x] Run using GitHub Actions so it works even when computer is off
- [x] Merge multiple listings in one notification
- [ ] Extra filters such as location, graduation date restrictions, and sponsorship needed


## Author

Harshil Gandhi, https://github.com/HarshilGandhi148
