package com.event.gateway.service;

import java.util.List;

import com.event.gateway.dto.EventRequest;
import com.event.gateway.entity.Event;

public interface EventService {

    Event createEvent(EventRequest request);

    Event getEvent(String id);

    List<Event> getEventsByAccount(String accountId);
}