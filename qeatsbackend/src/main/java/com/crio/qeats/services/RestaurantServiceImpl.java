
/*
 *
 *  * Copyright (c) Crio.Do 2019. All rights reserved
 *
 */

package com.crio.qeats.services;

import com.crio.qeats.dto.Restaurant;
import com.crio.qeats.exchanges.GetRestaurantsRequest;
import com.crio.qeats.exchanges.GetRestaurantsResponse;
import com.crio.qeats.models.RestaurantEntity;
import com.crio.qeats.repositoryservices.RestaurantRepositoryService;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class RestaurantServiceImpl implements RestaurantService {

  private RestaurantRepositoryService restaurantRepositoryService;
  private final Double peakHoursServingRadiusInKms = 3.0;
  private final Double normalHoursServingRadiusInKms = 5.0;



  // TODO: CRIO_TASK_MODULE_RESTAURANTSAPI - Implement findAllRestaurantsCloseby.
  // Check RestaurantService.java file for the interface contract.
  @Override
  public GetRestaurantsResponse findAllRestaurantsCloseBy(
      GetRestaurantsRequest getRestaurantsRequest, LocalTime currentTime) {

        double servingRadius = isPeakHour(currentTime)? peakHoursServingRadiusInKms : normalHoursServingRadiusInKms;
      //  List<RestaurantEntity> allResturants = restaurantRepository.findAll();
        List<Restaurant> restaurants = restaurantRepositoryService.findAllRestaurantsCloseBy(
          getRestaurantsRequest.getLatitude(),getRestaurantsRequest.getLongitude(), currentTime, servingRadius);
        GetRestaurantsResponse response = new GetRestaurantsResponse(restaurants); 
        return response;    
  }


  // private boolean isPeakHour(LocalTime currentTime) {
  //   return (isBetween(currentTime, LocalTime.of(8, 0), LocalTime.of(10, 0)) ||
  //   isBetween(currentTime, LocalTime.of(13, 0), LocalTime.of(14, 0)) ||
  //   isBetween(currentTime, LocalTime.of(19, 0), LocalTime.of(21, 0)));
  // }




  boolean isPeakHour(LocalTime t) {
    LocalTime eigthtam = LocalTime.of(8, 0);
    LocalTime tenam = LocalTime.of(10, 0);
    LocalTime onepm = LocalTime.of(13, 0);
    LocalTime twopm = LocalTime.of(14, 0);
    LocalTime sevenpm = LocalTime.of(19, 0);
    LocalTime ninepm = LocalTime.of(21, 0);

    return (t.isAfter(eigthtam) && t.isBefore(tenam)) || (t.isAfter(onepm) && t.isBefore(twopm))
        || (t.isAfter(sevenpm) && t.isBefore(ninepm))||t.equals(eigthtam)||t.equals(tenam)||t.equals(onepm)||t.equals(twopm)||t.equals(sevenpm)||t.equals(ninepm);
  }

//   private boolean isBetween(LocalTime currentTime, LocalTime start, LocalTime end) {
//     return !currentTime.isBefore(start) && currentTime.isBefore(end);
// }

/* 
private boolean isOpenNow(RestaurantEntity restaurant, LocalTime currentTime) {
  LocalTime openingTime = LocalTime.parse(restaurant.getOpensAt()); // if it's a String
  LocalTime closingTime = LocalTime.parse(restaurant.getClosesAt());

  return !currentTime.isBefore(openingTime) && !currentTime.isAfter(closingTime);
}
*/
/* 
private boolean isWithRadius(Double lat1, Double lon1, Double lat2, Double lon2, double radiusInKm) {
  final int EARTH_RADIUS = 6371; // Approx Earth radius in KM

  double latDistance = Math.toRadians(lat2 - lat1);
  double lonDistance = Math.toRadians(lon2 - lon1);

  double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
           + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
           * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

  double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
  double distance = EARTH_RADIUS * c;

  return distance <= radiusInKm;
}

*/




}

