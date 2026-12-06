package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubExternalIdentitySelector {

    String guid();

    String id();

    <R extends @Nullable Object> @Nullable R organizationInvitation(
            Function<GitHubOrganizationInvitationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R samlIdentity(
            Function<GitHubExternalIdentitySamlAttributesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R scimIdentity(
            Function<GitHubExternalIdentityScimAttributesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
