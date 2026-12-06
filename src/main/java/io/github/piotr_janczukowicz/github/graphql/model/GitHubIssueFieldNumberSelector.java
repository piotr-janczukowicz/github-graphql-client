package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldNumberSelector {

    Instant createdAt();

    GitHubIssueFieldDataType dataType();

    @Nullable String description();

    @Nullable BigInteger fullDatabaseId();

    String id();

    String name();

    GitHubIssueFieldVisibility visibility();
}
