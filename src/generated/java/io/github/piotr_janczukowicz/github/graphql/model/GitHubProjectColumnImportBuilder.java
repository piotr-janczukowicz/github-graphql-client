package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectColumnImportBuilder {

    private String columnName;
    private List<GitHubProjectCardImport> issues;
    private Integer position;

    private GitHubProjectColumnImportBuilder() {}

    public static GitHubProjectColumnImportBuilder builder() {
        return new GitHubProjectColumnImportBuilder();
    }

    public static GitHubProjectColumnImportBuilder builder(final GitHubProjectColumnImport from) {
        return new GitHubProjectColumnImportBuilder()
                .columnName(from.columnName())
                .issues(from.issues())
                .position(from.position());
    }

    public GitHubProjectColumnImportBuilder columnName(final String columnName) {
        this.columnName = columnName;
        return this;
    }

    public GitHubProjectColumnImportBuilder issues(final List<GitHubProjectCardImport> issues) {
        this.issues = issues;
        return this;
    }

    public GitHubProjectColumnImportBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubProjectColumnImport build() {
        return new GitHubProjectColumnImport(columnName, issues, position);
    }
}
