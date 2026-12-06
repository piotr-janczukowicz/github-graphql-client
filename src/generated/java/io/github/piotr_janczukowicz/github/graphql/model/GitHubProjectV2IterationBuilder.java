package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubProjectV2IterationBuilder {

    private Integer duration;
    private String id;
    private LocalDate startDate;
    private String title;

    private GitHubProjectV2IterationBuilder() {}

    public static GitHubProjectV2IterationBuilder builder() {
        return new GitHubProjectV2IterationBuilder();
    }

    public static GitHubProjectV2IterationBuilder builder(final GitHubProjectV2Iteration from) {
        return new GitHubProjectV2IterationBuilder()
                .duration(from.duration())
                .id(from.id())
                .startDate(from.startDate())
                .title(from.title());
    }

    public GitHubProjectV2IterationBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectV2IterationBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubProjectV2IterationBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectV2IterationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubProjectV2Iteration build() {
        return new GitHubProjectV2Iteration(duration, id, startDate, title);
    }
}
