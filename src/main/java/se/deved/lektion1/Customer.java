package se.deved.lektion1;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@EqualsAndHashCode
@ToString
@Data
public class Customer {

    private final Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String dateOfBirth;

    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    private String accountStatus;
    private boolean emailVerified;
    private boolean phoneVerified;
    private int loyaltyPoints;
    private String membershipTier;

    private String preferredLanguage;
    private String preferredCurrency;
    private boolean marketingEmailsEnabled;
    private boolean smsNotificationsEnabled;

    private Long createdAt;
    private Long lastLoginAt;
    private Long updatedAt;
    private String createdBy;
    private String modifiedBy;

    private String notes;
    private int totalOrders;
    private double lifetimeValue;
    private String customerSegment;
    private boolean isActive;
}
