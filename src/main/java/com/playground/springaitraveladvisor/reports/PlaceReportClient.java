package com.playground.springaitraveladvisor.reports;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PlaceReportClient {

	private final RestClient reportsRestClient;

	public PlaceReportClient(RestClient reportsRestClient) {
		this.reportsRestClient = reportsRestClient;
	}

	public PlaceReport fetchReport(String placeId) {
		return reportsRestClient.get()
				.uri("/places/{placeId}/report", placeId)
				.retrieve()
				.body(PlaceReport.class);
	}
}
