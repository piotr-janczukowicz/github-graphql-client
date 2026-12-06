package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckAnnotationRangeBuilder {

    private Integer endColumn;
    private Integer endLine;
    private Integer startColumn;
    private Integer startLine;

    private GitHubCheckAnnotationRangeBuilder() {}

    public static GitHubCheckAnnotationRangeBuilder builder() {
        return new GitHubCheckAnnotationRangeBuilder();
    }

    public static GitHubCheckAnnotationRangeBuilder builder(final GitHubCheckAnnotationRange from) {
        return new GitHubCheckAnnotationRangeBuilder()
                .endColumn(from.endColumn())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .startLine(from.startLine());
    }

    public GitHubCheckAnnotationRangeBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubCheckAnnotationRangeBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubCheckAnnotationRangeBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubCheckAnnotationRangeBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCheckAnnotationRange build() {
        return new GitHubCheckAnnotationRange(endColumn, endLine, startColumn, startLine);
    }
}
