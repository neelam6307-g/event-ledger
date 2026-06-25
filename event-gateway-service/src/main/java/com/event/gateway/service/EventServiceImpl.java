package com.event.gateway.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.MDC;
import org.springframework.stereotype.Service;

import com.event.gateway.client.AccountClient;
import com.event.gateway.dto.EventRequest;
import com.event.gateway.dto.TransactionRequest;
import com.event.gateway.entity.Event;
import com.event.gateway.repository.EventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class EventServiceImpl implements EventService {
	
	private static final Logger log =
            LoggerFactory.getLogger(EventServiceImpl.class);

    private final EventRepository eventRepository;
    private final AccountClient accountClient;

    public EventServiceImpl(EventRepository eventRepository,
                            AccountClient accountClient) {
        this.eventRepository = eventRepository;
        this.accountClient = accountClient;
    }

    @Override
    public Event createEvent(EventRequest request) {
        // Idempotency check
        Optional<Event> existing = eventRepository.findById(request.getEventId());
        if (existing.isPresent()) {
            return existing.get();
        }

        // Save event locally
        Event event = new Event();
        event.setEventId(request.getEventId());
        event.setAccountId(request.getAccountId());
        event.setType(request.getType());
        event.setAmount(request.getAmount());
        event.setCurrency(request.getCurrency());
        event.setEventTimestamp(request.getEventTimestamp());

        Event savedEvent = eventRepository.save(event);

        // Build transaction request
        TransactionRequest tx = new TransactionRequest();
        tx.setEventId(savedEvent.getEventId());
        tx.setType(savedEvent.getType());
        tx.setAmount(savedEvent.getAmount());

        // Call Account Service through Circuit Breaker
        applyTransactionWithCircuitBreaker(savedEvent.getAccountId(), tx);

        return savedEvent;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallbackApplyTransaction")
    public void applyTransactionWithCircuitBreaker(String accountId, TransactionRequest tx) {

        log.info("Gateway traceId={}", MDC.get("traceId"));

        accountClient.applyTransaction(accountId, tx);
    }

    // Fallback when Account Service is down
    public void fallbackApplyTransaction(String accountId, TransactionRequest tx, Throwable ex) {
        throw new RuntimeException("Account Service is unavailable. Please try again later.");
    }

    @Override
    public Event getEvent(String id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    @Override
    public List<Event> getEventsByAccount(String accountId) {
        return eventRepository.findByAccountIdOrderByEventTimestampAsc(accountId);
    }
}
