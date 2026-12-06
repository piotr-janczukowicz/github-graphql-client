package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubChangeUserStatusInputBuilder {

    private String clientMutationId;
    private String emoji;
    private Instant expiresAt;
    private Boolean limitedAvailability;
    private String message;
    private String organizationId;

    private GitHubChangeUserStatusInputBuilder() {}

    public static GitHubChangeUserStatusInputBuilder builder() {
        return new GitHubChangeUserStatusInputBuilder();
    }

    public static GitHubChangeUserStatusInputBuilder builder(final GitHubChangeUserStatusInput from) {
        return new GitHubChangeUserStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .emoji(from.emoji())
                .expiresAt(from.expiresAt())
                .limitedAvailability(from.limitedAvailability())
                .message(from.message())
                .organizationId(from.organizationId());
    }

    public GitHubChangeUserStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubChangeUserStatusInputBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitHubChangeUserStatusInputBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubChangeUserStatusInputBuilder limitedAvailability(final Boolean limitedAvailability) {
        this.limitedAvailability = limitedAvailability;
        return this;
    }

    public GitHubChangeUserStatusInputBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubChangeUserStatusInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubChangeUserStatusInput build() {
        return new GitHubChangeUserStatusInput(clientMutationId, emoji, expiresAt, limitedAvailability, message, organizationId);
    }
}
