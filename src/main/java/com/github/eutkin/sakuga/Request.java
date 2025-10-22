package com.github.eutkin.sakuga;


import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Introspected
@Serdeable.Deserializable
public record Request(

        @NotBlank(message = "Transaction ID is required")
        @Pattern(regexp = "^T\\d{6}$", message = "Transaction ID must match pattern T100000")
        String transaction_id,

        @NotNull(message = "Timestamp is required")
        LocalDateTime timestamp,

        @NotBlank(message = "Sender account is required")
        @Pattern(regexp = "^ACC\\d{6}$", message = "Sender account must match pattern ACC877572")
        String sender_account,

        @NotBlank(message = "Receiver account is required")
        @Pattern(regexp = "^ACC\\d{6}$", message = "Receiver account must match pattern ACC388389")
        String receiver_account,

        @Positive(message = "Amount must be positive")
        double amount,

        @NotBlank(message = "Transaction type is required")
        @Pattern(regexp = "^(withdrawal|deposit|transfer|payment)$",
                message = "Transaction type must be one of: withdrawal, deposit, transfer, payment")
        String transaction_type,

        @NotBlank(message = "Merchant category is required")
        @Pattern(regexp = "^(utilities|online|other|entertainment|travel|grocery)$",
                message = "Merchant category must be one of: utilities, online, other, entertainment, travel, grocery")
        String merchant_category,

        @NotBlank(message = "Location is required")
        String location,

        @NotBlank(message = "Device used is required")
        String device_used,

        @NotBlank(message = "Payment channel is required")
        @Pattern(regexp = "^(card|ACH|wire_transfer|UPI)$",
                message = "Payment channel must be one of: card, ACH, wire_transfer, UPI")
        String payment_channel,

        @NotBlank(message = "IP address is required")
        @Pattern(regexp = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$",
                message = "Invalid IP address format")
        String ip_address,

        @NotBlank(message = "Device hash is required")
        @Pattern(regexp = "^[A-Z0-9]{8}$", message = "Device hash must be 8 characters [A-Z0-9]")
        String device_hash
) {
}
