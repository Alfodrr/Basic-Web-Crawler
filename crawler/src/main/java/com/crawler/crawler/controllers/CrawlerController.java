package com.crawler.crawler.controllers;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crawler.crawler.services.CrawlerService;

@RestController
@RequestMapping("/crawler")
public class CrawlerController {

	@Autowired
	private CrawlerService crawlerService;
	
	@GetMapping
	public String crawl(@RequestParam String url) throws IOException{
		return crawlerService.crawlWebsite(url);
	}
	
}
