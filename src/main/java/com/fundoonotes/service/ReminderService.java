package com.fundoonotes.service;

import com.fundoonotes.dto.request.ReminderRequestDto;
import com.fundoonotes.dto.response.ReminderResponseDto;

import java.util.List;

/**
 * Service interface for reminder operations.
 */
public interface ReminderService {

    ReminderResponseDto createReminder(ReminderRequestDto dto, String token);

    List<ReminderResponseDto> getReminders(String token);
}
