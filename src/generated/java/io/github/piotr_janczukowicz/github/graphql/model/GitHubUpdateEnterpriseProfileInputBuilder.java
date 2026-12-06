package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseProfileInputBuilder {

    private String clientMutationId;
    private String description;
    private String enterpriseId;
    private String location;
    private String name;
    private String securityContactEmail;
    private String websiteUrl;

    private GitHubUpdateEnterpriseProfileInputBuilder() {}

    public static GitHubUpdateEnterpriseProfileInputBuilder builder() {
        return new GitHubUpdateEnterpriseProfileInputBuilder();
    }

    public static GitHubUpdateEnterpriseProfileInputBuilder builder(final GitHubUpdateEnterpriseProfileInput from) {
        return new GitHubUpdateEnterpriseProfileInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .enterpriseId(from.enterpriseId())
                .location(from.location())
                .name(from.name())
                .securityContactEmail(from.securityContactEmail())
                .websiteUrl(from.websiteUrl());
    }

    public GitHubUpdateEnterpriseProfileInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder securityContactEmail(final String securityContactEmail) {
        this.securityContactEmail = securityContactEmail;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInputBuilder websiteUrl(final String websiteUrl) {
        this.websiteUrl = websiteUrl;
        return this;
    }

    public GitHubUpdateEnterpriseProfileInput build() {
        return new GitHubUpdateEnterpriseProfileInput(clientMutationId, description, enterpriseId, location, name, securityContactEmail, websiteUrl);
    }
}
