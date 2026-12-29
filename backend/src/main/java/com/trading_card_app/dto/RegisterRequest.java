package com.trading_card_app.dto;

import com.trading_card_app.model.Role;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 30, message = "Username must be 3 to 30 characters")
        @Pattern(regexp = "[A-Za-z0-9_.-]*", message = "Username can only use letters, numbers, dots, dashes and underscores")
        String username,

        // BCrypt only accepts up to 72 bytes, so only plain ASCII characters are allowed
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 72, message = "Password must be 8 to 72 characters")
        @Pattern(regexp = "[ -~]*", message = "Password can only use English letters, numbers and symbols")
        String password,

        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name can be at most 50 characters")
        String firstName,

        @Size(max = 50, message = "Last name can be at most 50 characters")
        String lastName,

        @Size(max = 100, message = "Business name can be at most 100 characters")
        String businessName,

        @NotNull(message = "Role is required")
        Role role) {

    // Nobody can make themselves an admin through the public form
    @AssertTrue(message = "Role must be REGULAR or BUSINESS")
    public boolean isRoleAllowed() {
        return role != Role.ADMIN;
    }

    @AssertTrue(message = "Business name is required for a business account")
    public boolean isBusinessNamePresent() {
        return role != Role.BUSINESS || (businessName != null && !businessName.isBlank());
    }
}
