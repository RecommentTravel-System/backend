package org.example.wayveesystem.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TrafficStatsResponse {
    long todayVisits;
    long todayUniqueVisitors;
    long totalVisits;
    long totalUniqueVisitors;
    long uniqueVisitors; // alias for totalUniqueVisitors (FE compatibility)
    String period;
    String topDevice;

    List<DailyPoint> dailyTraffic;
    List<PagePoint> topPages;
    List<DevicePoint> deviceBreakdown;
    Map<String, Long> deviceCounts; // { "Desktop": 1234, "Mobile": 567, "Tablet": 89 }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DailyPoint {
        String date;            // "YYYY-MM-DD"
        long visits;            // total page views on this day
        long uniqueVisitors;    // unique IPs on this day
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PagePoint {
        String path;
        String pageTitle;
        long visits;
        long count; // alias for visits (FE compatibility)
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DevicePoint {
        String deviceType;      // "DESKTOP", "MOBILE", "TABLET"
        long count;
        double percentage;
    }
}
