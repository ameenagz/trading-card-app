package com.trading_card_app.dto;

import com.trading_card_app.model.Role;
import com.trading_card_app.model.User;

// What the API sends back about a user. It has no password on purpose.
public record UserResponse(
        Long id,
        String username,
        String firstName,
        String lastName,
        String businessName,
        Role role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getFirstName(),
                user.getLastName(), user.getBusinessName(), user.getRole());
    }
}
