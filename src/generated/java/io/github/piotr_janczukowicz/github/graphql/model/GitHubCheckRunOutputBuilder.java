package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckRunOutputBuilder {

    private List<GitHubCheckAnnotationData> annotations;
    private List<GitHubCheckRunOutputImage> images;
    private String summary;
    private String text;
    private String title;

    private GitHubCheckRunOutputBuilder() {}

    public static GitHubCheckRunOutputBuilder builder() {
        return new GitHubCheckRunOutputBuilder();
    }

    public static GitHubCheckRunOutputBuilder builder(final GitHubCheckRunOutput from) {
        return new GitHubCheckRunOutputBuilder()
                .annotations(from.annotations())
                .images(from.images())
                .summary(from.summary())
                .text(from.text())
                .title(from.title());
    }

    public GitHubCheckRunOutputBuilder annotations(final List<GitHubCheckAnnotationData> annotations) {
        this.annotations = annotations;
        return this;
    }

    public GitHubCheckRunOutputBuilder images(final List<GitHubCheckRunOutputImage> images) {
        this.images = images;
        return this;
    }

    public GitHubCheckRunOutputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubCheckRunOutputBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCheckRunOutputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCheckRunOutput build() {
        return new GitHubCheckRunOutput(annotations, images, summary, text, title);
    }
}
