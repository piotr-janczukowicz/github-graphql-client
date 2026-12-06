package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecurityAdvisoryIdentifierFilterBuilder {

    private GitHubSecurityAdvisoryIdentifierType type;
    private String value;

    private GitHubSecurityAdvisoryIdentifierFilterBuilder() {}

    public static GitHubSecurityAdvisoryIdentifierFilterBuilder builder() {
        return new GitHubSecurityAdvisoryIdentifierFilterBuilder();
    }

    public static GitHubSecurityAdvisoryIdentifierFilterBuilder builder(final GitHubSecurityAdvisoryIdentifierFilter from) {
        return new GitHubSecurityAdvisoryIdentifierFilterBuilder()
                .type(from.type())
                .value(from.value());
    }

    public GitHubSecurityAdvisoryIdentifierFilterBuilder type(final GitHubSecurityAdvisoryIdentifierType type) {
        this.type = type;
        return this;
    }

    public GitHubSecurityAdvisoryIdentifierFilterBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubSecurityAdvisoryIdentifierFilter build() {
        return new GitHubSecurityAdvisoryIdentifierFilter(type, value);
    }
}
