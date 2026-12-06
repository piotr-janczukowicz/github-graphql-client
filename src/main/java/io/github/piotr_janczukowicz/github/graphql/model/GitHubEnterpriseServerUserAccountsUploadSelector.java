package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseServerUserAccountsUploadSelector {

    Instant createdAt();

    <R extends @Nullable Object> R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> R enterpriseServerInstallation(
            Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    String id();

    String name();

    GitHubEnterpriseServerUserAccountsUploadSyncState syncState();

    Instant updatedAt();
}
