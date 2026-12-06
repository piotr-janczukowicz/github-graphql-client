package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckAnnotationDataBuilder {

    private GitHubCheckAnnotationLevel annotationLevel;
    private GitHubCheckAnnotationRange location;
    private String message;
    private String path;
    private String rawDetails;
    private String title;

    private GitHubCheckAnnotationDataBuilder() {}

    public static GitHubCheckAnnotationDataBuilder builder() {
        return new GitHubCheckAnnotationDataBuilder();
    }

    public static GitHubCheckAnnotationDataBuilder builder(final GitHubCheckAnnotationData from) {
        return new GitHubCheckAnnotationDataBuilder()
                .annotationLevel(from.annotationLevel())
                .location(from.location())
                .message(from.message())
                .path(from.path())
                .rawDetails(from.rawDetails())
                .title(from.title());
    }

    public GitHubCheckAnnotationDataBuilder annotationLevel(final GitHubCheckAnnotationLevel annotationLevel) {
        this.annotationLevel = annotationLevel;
        return this;
    }

    public GitHubCheckAnnotationDataBuilder location(final GitHubCheckAnnotationRange location) {
        this.location = location;
        return this;
    }

    public GitHubCheckAnnotationDataBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCheckAnnotationDataBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCheckAnnotationDataBuilder rawDetails(final String rawDetails) {
        this.rawDetails = rawDetails;
        return this;
    }

    public GitHubCheckAnnotationDataBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCheckAnnotationData build() {
        return new GitHubCheckAnnotationData(annotationLevel, location, message, path, rawDetails, title);
    }
}
