package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseServerInstallationSelector {

    Instant createdAt();

    String customerName();

    String hostName();

    String id();

    boolean isConnected();

    Instant updatedAt();

    <R extends @Nullable Object> Connection<R> userAccounts(
            Paging paging,
            GitHubEnterpriseServerInstallationUserAccountsFilter filter,
            Function<GitHubEnterpriseServerUserAccountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> userAccounts(
            Paging paging, Function<GitHubEnterpriseServerUserAccountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> userAccountsUploads(
            Paging paging,
            GitHubEnterpriseServerInstallationUserAccountsUploadsFilter filter,
            Function<GitHubEnterpriseServerUserAccountsUploadSelector, R> selection);

    <R extends @Nullable Object> Connection<R> userAccountsUploads(
            Paging paging, Function<GitHubEnterpriseServerUserAccountsUploadSelector, R> selection);
}
