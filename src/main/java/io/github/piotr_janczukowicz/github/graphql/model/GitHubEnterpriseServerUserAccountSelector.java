package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseServerUserAccountSelector {

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> emails(
            Paging paging,
            GitHubEnterpriseServerUserAccountEmailsFilter filter,
            Function<GitHubEnterpriseServerUserAccountEmailSelector, R> selection);

    <R extends @Nullable Object> Connection<R> emails(
            Paging paging, Function<GitHubEnterpriseServerUserAccountEmailSelector, R> selection);

    <R extends @Nullable Object> R enterpriseServerInstallation(
            Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    String id();

    boolean isSiteAdmin();

    String login();

    @Nullable String profileName();

    Instant remoteCreatedAt();

    int remoteUserId();

    Instant updatedAt();
}
