package com.example.inshorts.components;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.inshorts.model.Articles;

@Component
public class TrendingScoreCalculator {

    public static double computeScore(List<UserEvent> events, Articles article, double userLat, double userLon) {
        double views = events.stream().filter(e -> e.getEventType().equals("view")).count();
        double clicks = events.stream().filter(e -> e.getEventType().equals("click")).count();
        double shares = events.stream().filter(e -> e.getEventType().equals("share")).count();

        // weights
        double score = (1.0 * views + 2.0 * clicks + 3.0 * shares);

        // recency factor (decay by hours)
        double recencyFactor = events.stream()
                .mapToDouble(e -> {
                    long hours = java.time.Duration.between(e.getTimestamp(), LocalDateTime.now()).toHours();
                    return Math.exp(-0.1 * hours); // exponential decay
                }).average().orElse(1.0);

        // geo factor (inverse distance)
        double distance = haversine(userLat, userLon, article.getLat(), article.getLon());
        double geoFactor = 1 / (1 + distance); // closer = higher

        return score * recencyFactor * geoFactor;
    }

    private static double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                   Math.sin(dLon/2) * Math.sin(dLon/2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
    }
}
