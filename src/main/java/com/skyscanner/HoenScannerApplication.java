package com.skyscanner;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Environment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void run(final HoenScannerConfiguration configuration, final Environment environment) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        try {
            // JSON files load karna
            List<SearchResult> carResults = Arrays.asList(
                    mapper.readValue(getClass().getClassLoader().getResource("rental_cars.json"), SearchResult[].class)
            );
            List<SearchResult> hotelResults = Arrays.asList(
                    mapper.readValue(getClass().getClassLoader().getResource("hotels.json"), SearchResult[].class)
            );

            // Data ko combine karna
            List<SearchResult> searchResults = new ArrayList<>();
            searchResults.addAll(carResults);
            searchResults.addAll(hotelResults);

            // Debugging ke liye count print karna
            System.out.println("DEBUG: Successfully loaded " + searchResults.size() + " items.");

            // Resource register karna
            environment.jersey().register(new SearchResource(searchResults));

        } catch (Exception e) {
            System.err.println("ERROR: Files load nahi ho saki! Kya files 'src/main/resources' folder mein hain?");
            e.printStackTrace();
        }
    }
}

