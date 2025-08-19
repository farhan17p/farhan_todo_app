package com.codewithfarhan.farhan_todo_app.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class DateTimeMapperHelper {
    @Value("${local.time-zone}")
    private String localTimeZone;

    public String formatOffsetDateTime(OffsetDateTime dateTime) {
        if (dateTime == null) return null;
        var zone = ZoneId.of(localTimeZone);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
        return dateTime.atZoneSameInstant(zone).format(formatter);
    }
}

