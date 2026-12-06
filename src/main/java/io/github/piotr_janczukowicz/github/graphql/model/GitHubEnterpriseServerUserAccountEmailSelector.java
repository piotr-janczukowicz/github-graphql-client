package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseServerUserAccountEmailSelector {

    Instant createdAt();

    String email();

    String id();

    boolean isPrimary();

    Instant updatedAt();

    <R extends @Nullable Object> R userAccount(Function<GitHubEnterpriseServerUserAccountSelector, R> selection);
}
