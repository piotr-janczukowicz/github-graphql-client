package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDismissalRestrictionInputBuilder {

    private List<String> allowedActors;
    private Boolean enabled;

    private GitHubDismissalRestrictionInputBuilder() {}

    public static GitHubDismissalRestrictionInputBuilder builder() {
        return new GitHubDismissalRestrictionInputBuilder();
    }

    public static GitHubDismissalRestrictionInputBuilder builder(final GitHubDismissalRestrictionInput from) {
        return new GitHubDismissalRestrictionInputBuilder()
                .allowedActors(from.allowedActors())
                .enabled(from.enabled());
    }

    public GitHubDismissalRestrictionInputBuilder allowedActors(final List<String> allowedActors) {
        this.allowedActors = allowedActors;
        return this;
    }

    public GitHubDismissalRestrictionInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubDismissalRestrictionInput build() {
        return new GitHubDismissalRestrictionInput(allowedActors, enabled);
    }
}
