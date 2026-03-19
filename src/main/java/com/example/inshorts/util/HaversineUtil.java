package com.example.inshorts.util;

/**
 * Calculates the distance between two points on Earth using the Haversine formula.
 *
 * @param lat1 Latitude of point 1 
 * @param lon1 Longitude of point 1 
 * @param lat2 Latitude of point 2 
 * @param lon2 Longitude of point 2 
 * @return Distance in kilometers
 */

public class HaversineUtil {
	
	private static final int EARTH_RADIUS_KM = 6371;
	
	public static double distance(double lat1, double long1, double lat2, double long2) {
		
		double latDistance = Math.toRadians(lat2-lat1);
		
		double longDistance = Math.toRadians(long2-long1);
		
		double a = Math.sin(latDistance/2)
				* Math.sin(latDistance/2)
				* Math.cos(Math.toRadians(lat1))
				* Math.cos(Math.toRadians(lat2))
				* Math.sin(longDistance/2)
				* Math.sin(longDistance/2);
		
		
		double c = 2* Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
		
		return EARTH_RADIUS_KM * c;
	}

}
