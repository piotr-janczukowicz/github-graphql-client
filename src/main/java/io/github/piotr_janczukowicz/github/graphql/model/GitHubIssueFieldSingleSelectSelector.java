package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldSingleSelectSelector {

    Instant createdAt();

    GitHubIssueFieldDataType dataType();

    @Nullable String description();

    @Nullable BigInteger fullDatabaseId();

    String id();

    String name();

    <R extends @Nullable Object> List<R> options(Function<GitHubIssueFieldSingleSelectOptionSelector, R> selection);

    GitHubIssueFieldVisibility visibility();
}
