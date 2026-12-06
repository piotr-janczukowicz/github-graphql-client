package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubProjectV2IterationFieldConfigurationInputBuilder {

    private Integer duration;
    private List<GitHubProjectV2Iteration> iterations;
    private LocalDate startDate;

    private GitHubProjectV2IterationFieldConfigurationInputBuilder() {}

    public static GitHubProjectV2IterationFieldConfigurationInputBuilder builder() {
        return new GitHubProjectV2IterationFieldConfigurationInputBuilder();
    }

    public static GitHubProjectV2IterationFieldConfigurationInputBuilder builder(final GitHubProjectV2IterationFieldConfigurationInput from) {
        return new GitHubProjectV2IterationFieldConfigurationInputBuilder()
                .duration(from.duration())
                .iterations(from.iterations())
                .startDate(from.startDate());
    }

    public GitHubProjectV2IterationFieldConfigurationInputBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectV2IterationFieldConfigurationInputBuilder iterations(final List<GitHubProjectV2Iteration> iterations) {
        this.iterations = iterations;
        return this;
    }

    public GitHubProjectV2IterationFieldConfigurationInputBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectV2IterationFieldConfigurationInput build() {
        return new GitHubProjectV2IterationFieldConfigurationInput(duration, iterations, startDate);
    }
}
