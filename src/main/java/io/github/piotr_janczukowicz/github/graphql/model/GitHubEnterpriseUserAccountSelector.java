package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseUserAccountSelector {

    String avatarUrl(GitHubEnterpriseUserAccountAvatarUrlFilter filter);

    String avatarUrl();

    Instant createdAt();

    <R extends @Nullable Object> R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseInstallations(
            Paging paging,
            GitHubEnterpriseUserAccountEnterpriseInstallationsFilter filter,
            Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseInstallations(
            Paging paging, Function<GitHubEnterpriseServerInstallationSelector, R> selection);

    String id();

    String login();

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging,
            GitHubEnterpriseUserAccountOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitHubOrganizationSelector, R> selection);

    String resourcePath();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
