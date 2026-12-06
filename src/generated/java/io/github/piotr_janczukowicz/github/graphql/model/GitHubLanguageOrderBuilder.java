package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLanguageOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubLanguageOrderField field;

    private GitHubLanguageOrderBuilder() {}

    public static GitHubLanguageOrderBuilder builder() {
        return new GitHubLanguageOrderBuilder();
    }

    public static GitHubLanguageOrderBuilder builder(final GitHubLanguageOrder from) {
        return new GitHubLanguageOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubLanguageOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubLanguageOrderBuilder field(final GitHubLanguageOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubLanguageOrder build() {
        return new GitHubLanguageOrder(direction, field);
    }
}
