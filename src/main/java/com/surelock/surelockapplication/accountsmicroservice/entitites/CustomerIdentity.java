package com.surelock.surelockapplication.accountsmicroservice.entitites;

import java.util.UUID;

public interface CustomerIdentity {
    UUID getId();
    String getName();
    String getCustomerName();
}
