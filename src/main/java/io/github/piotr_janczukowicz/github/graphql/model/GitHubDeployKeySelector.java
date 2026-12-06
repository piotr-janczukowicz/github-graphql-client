package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;

public interface GitHubDeployKeySelector {

    Instant createdAt();

    boolean enabled();

    String id();

    String key();

    boolean readOnly();

    String title();

    boolean verified();
}
