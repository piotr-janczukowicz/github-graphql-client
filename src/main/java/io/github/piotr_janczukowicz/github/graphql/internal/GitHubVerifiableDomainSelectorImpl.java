package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubVerifiableDomainSelectorImpl implements GitHubVerifiableDomainSelector {

    private final Cursor cursor;

    GitHubVerifiableDomainSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String dnsHostName() {
        return cursor.scalar("dnsHostName", LeafType.STRING);
    }

    @Override
    public String domain() {
        return cursor.requiredScalar("domain", LeafType.STRING);
    }

    @Override
    public boolean hasFoundHostName() {
        return cursor.requiredScalar("hasFoundHostName", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasFoundVerificationToken() {
        return cursor.requiredScalar("hasFoundVerificationToken", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isApproved() {
        return cursor.requiredScalar("isApproved", LeafType.BOOLEAN);
    }

    @Override
    public boolean isRequiredForPolicyEnforcement() {
        return cursor.requiredScalar("isRequiredForPolicyEnforcement", LeafType.BOOLEAN);
    }

    @Override
    public boolean isVerified() {
        return cursor.requiredScalar("isVerified", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubVerifiableDomainOwnerSelector, R> selection) {
        return cursor.requiredObject(
                "owner", child -> selection.apply(new GitHubVerifiableDomainOwnerSelectorImpl(child)));
    }

    @Override
    public String punycodeEncodedDomain() {
        return cursor.requiredScalar("punycodeEncodedDomain", LeafType.STRING);
    }

    @Override
    public @Nullable Instant tokenExpirationTime() {
        return cursor.scalar("tokenExpirationTime", LeafType.INSTANT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String verificationToken() {
        return cursor.scalar("verificationToken", LeafType.STRING);
    }
}
