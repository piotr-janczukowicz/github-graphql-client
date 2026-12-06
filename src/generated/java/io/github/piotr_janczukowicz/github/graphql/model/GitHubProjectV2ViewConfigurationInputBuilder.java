package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectV2ViewConfigurationInputBuilder {

    private List<String> visibleFieldIds;

    private GitHubProjectV2ViewConfigurationInputBuilder() {}

    public static GitHubProjectV2ViewConfigurationInputBuilder builder() {
        return new GitHubProjectV2ViewConfigurationInputBuilder();
    }

    public static GitHubProjectV2ViewConfigurationInputBuilder builder(final GitHubProjectV2ViewConfigurationInput from) {
        return new GitHubProjectV2ViewConfigurationInputBuilder()
                .visibleFieldIds(from.visibleFieldIds());
    }

    public GitHubProjectV2ViewConfigurationInputBuilder visibleFieldIds(final List<String> visibleFieldIds) {
        this.visibleFieldIds = visibleFieldIds;
        return this;
    }

    public GitHubProjectV2ViewConfigurationInput build() {
        return new GitHubProjectV2ViewConfigurationInput(visibleFieldIds);
    }
}
