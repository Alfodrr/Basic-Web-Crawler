package com.crawler.crawler.services;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
public class CrawlerService {

    public String crawlWebsite(String url) throws IOException {

    	//Document doc -- basically represents the whole html page
        Document document = Jsoup.connect(url) //creates connection for the url example : www.google.com
                .userAgent("Mozilla/5.0")
                .timeout(10000) //sets maximum time for it wait in this it is 10 sec
                .get();//after the connection is established it connects to the link

        StringBuilder result = new StringBuilder(); //rather than creating multiple string objects, StringBuilder modifies the same object 

        // Title
        result.append("Title: ").append(document.title()).append("\n\n"); //in this document.title() means the title of webpage 

        // Extract links
        Elements links = document.select("a[href]"); //used to select anchor tags similar for <p> tag
        result.append("Links:\n");

        for (Element link : links) { //IF THERE ARE NO MORE LINKS IN WEBPAGE THE LOOP AUTOMATICALLY STOPS
            result.append(link.absUrl("href")).append("\n"); //.absUrl gets the actually links from the webpage
        }

        result.append("\n\nParagraphs:\n");

        // Extract paragraphs
        Elements paragraphs = document.select("p");

        for (Element p : paragraphs) {
            result.append(p.text()).append("\n");
        }

        return result.toString();
    }
    
    //BY THIS EXAMPLE WE CAN CRAWL ANY SITE
    //http://localhost:8080/crawler?url=https://www.google.com
}