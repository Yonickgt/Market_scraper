package org.example;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.services.youtube.YouTube;
import com.google.api.services.youtube.model.SearchListResponse;
import com.google.api.services.youtube.model.SearchResult;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.io.FileWriter;

public class Bot {

    // 🔴 PASTE YOUR API KEY HERE
    private static final String API_KEY = "API key";// enter own youtube api code
    private static final String APP_NAME = "MarketSpy";

    public static void main(String[] args) {
        try {
            YouTube youtube = new YouTube.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    GsonFactory.getDefaultInstance(),
                    null)
                    .setApplicationName(APP_NAME)
                    .build();

            //SETTINGS
            String query = "#RealEstate";//write topic ,use # to search for hashtag keywords,#pizza
            List<String> countries = List.of("US", "MY");
            long daysAgo = 90L;//duration of video publish

            String dateString = ZonedDateTime.now().minusDays(daysAgo).format(DateTimeFormatter.ISO_INSTANT);
            DateTime publishedAfter = DateTime.parseRfc3339(dateString);

            System.out.println("Searching for: " + query);
            FileWriter writer = new FileWriter("market_intel.txt");

            for (String countryCode : countries) {
                System.out.println("Scanning Region: " + countryCode);
                writer.write("\n=== REGION: " + countryCode + " ===\n");

                YouTube.Search.List search = youtube.search().list(List.of("snippet"));
                search.setKey(API_KEY);
                search.setQ(query);
                search.setType(List.of("video"));
                search.setVideoDuration("short");//Video Durations setting(short <4 min,medium 4-10 min,long>10 min)
                search.setRegionCode(countryCode);
                search.setOrder("viewCount");//search by highest view count
                search.setMaxResults(5L);//how many search results
                search.setPublishedAfter(dateString);

                SearchListResponse response = search.execute();
                List<SearchResult> results = response.getItems();

                if (results != null && !results.isEmpty()) {
                    for (SearchResult result : results) {
                        String title = result.getSnippet().getTitle();


                        String date = result.getSnippet().getPublishedAt().toString();

                        String videoId = result.getId().getVideoId();
                        String link = "https://www.youtube.com/shorts/" + videoId;

                        String report = "TITLE: " + title + "\nLINK: " + link + "\n";
                        System.out.println("Found: " + title);
                        writer.write(report);
                    }
                } else {
                    System.out.println("No viral shorts found.");
                }
            }
            writer.close();
            System.out.println("Saved to market_intel.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}