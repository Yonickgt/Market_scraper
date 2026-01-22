# 🕵️ MarketSpy - YouTube Trend Scraper

MarketSpy is a Java-based automation tool designed for marketing professionals. It scrapes YouTube for **viral Shorts and trending videos** within specific niches (e.g., Real Estate, Tech, Crypto) and specific regions (e.g., Malaysia, US).

It filters out "noise" by focusing on high-performing content from the **last 30 days**, helping you identify current winning formats for your own marketing campaigns.

## 🚀 Features
- **Viral Hunter:** Filters videos by view count to find top performers.
- **Shorts Mode:** Specifically targets YouTube Shorts (Reels) format.
- **Multi-Region:** Scans multiple countries (MY, US, SG, etc.) in one run.
- **Fresh Data:** Automatically calculates date ranges to only show trends from the last 30 days.
- **Auto-Report:** Saves all data (Title, Date, Link) to a `market_intel.txt` file.

---

## 🛠️ Prerequisites
- **Java 21** (or Java 17+)
- **Maven** (for dependency management)
- **IntelliJ IDEA** (Recommended)
- **YouTube Data API Key**

---

## 🔑 Step 1: Get Your YouTube API Key
You need a "Key" from Google to use their search engine.

1. Go to the [Google Cloud Console](https://console.cloud.google.com/).
2. Create a **New Project** (Name it `MarketSpy`).
3. In the search bar, type **"YouTube Data API v3"**.
4. Click **Enable**.
5. Go to **Credentials** (Left Menu) > **Create Credentials** > **API Key**.
6. **Copy this key.** You will need it for the code.

> ⚠️ **IMPORTANT:** Never share this key or upload it to GitHub. It is your private ID.

---

## 📦 Step 2: Setup Dependencies (pom.xml)
This project uses Maven to handle libraries. Open your `pom.xml` file and ensure these dependencies are inside the `<dependencies>` tag:

---

## ⚙️ Step 3: Configure the Bot
Open `src/main/java/org/example/Bot.java`.

1. **Paste your API Key:**
   Find the `API_KEY` line at the top of the file and replace the text:
   ```java
   private static final String API_KEY = "PASTE_YOUR_KEY_HERE";

