package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectCardImportBuilder {

    private Integer number;
    private String repository;

    private GitHubProjectCardImportBuilder() {}

    public static GitHubProjectCardImportBuilder builder() {
        return new GitHubProjectCardImportBuilder();
    }

    public static GitHubProjectCardImportBuilder builder(final GitHubProjectCardImport from) {
        return new GitHubProjectCardImportBuilder()
                .number(from.number())
                .repository(from.repository());
    }

    public GitHubProjectCardImportBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubProjectCardImportBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubProjectCardImport build() {
        return new GitHubProjectCardImport(number, repository);
    }
}
