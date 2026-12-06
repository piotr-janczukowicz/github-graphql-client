package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunOutputImageBuilder {

    private String alt;
    private String caption;
    private String imageUrl;

    private GitHubCheckRunOutputImageBuilder() {}

    public static GitHubCheckRunOutputImageBuilder builder() {
        return new GitHubCheckRunOutputImageBuilder();
    }

    public static GitHubCheckRunOutputImageBuilder builder(final GitHubCheckRunOutputImage from) {
        return new GitHubCheckRunOutputImageBuilder()
                .alt(from.alt())
                .caption(from.caption())
                .imageUrl(from.imageUrl());
    }

    public GitHubCheckRunOutputImageBuilder alt(final String alt) {
        this.alt = alt;
        return this;
    }

    public GitHubCheckRunOutputImageBuilder caption(final String caption) {
        this.caption = caption;
        return this;
    }

    public GitHubCheckRunOutputImageBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubCheckRunOutputImage build() {
        return new GitHubCheckRunOutputImage(alt, caption, imageUrl);
    }
}
