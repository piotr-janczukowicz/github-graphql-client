package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateNotificationRestrictionSettingInputBuilder {

    private String clientMutationId;
    private String ownerId;
    private GitHubNotificationRestrictionSettingValue settingValue;

    private GitHubUpdateNotificationRestrictionSettingInputBuilder() {}

    public static GitHubUpdateNotificationRestrictionSettingInputBuilder builder() {
        return new GitHubUpdateNotificationRestrictionSettingInputBuilder();
    }

    public static GitHubUpdateNotificationRestrictionSettingInputBuilder builder(final GitHubUpdateNotificationRestrictionSettingInput from) {
        return new GitHubUpdateNotificationRestrictionSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateNotificationRestrictionSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateNotificationRestrictionSettingInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubUpdateNotificationRestrictionSettingInputBuilder settingValue(final GitHubNotificationRestrictionSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateNotificationRestrictionSettingInput build() {
        return new GitHubUpdateNotificationRestrictionSettingInput(clientMutationId, ownerId, settingValue);
    }
}
