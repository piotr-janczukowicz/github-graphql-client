package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;

public interface MemberFeatureRequestNotificationSelector {

    String body();

    String id();

    String title();

    Instant updatedAt();
}
