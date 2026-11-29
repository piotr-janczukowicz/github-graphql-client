package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.AuditEntryActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.OauthApplicationCreateAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.OauthApplicationCreateAuditEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.OperationType;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.UserSelector;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class OauthApplicationCreateAuditEntrySelectorImpl implements OauthApplicationCreateAuditEntrySelector {

    private final Cursor cursor;

    OauthApplicationCreateAuditEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public String action() {
        return cursor.getRequired("action", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> @Nullable R actor(final Function<AuditEntryActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new AuditEntryActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String actorIp() {
        return cursor.get("actorIp", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> @Nullable R actorLocation(final Function<ActorLocationSelector, R> selection) {
        return cursor.object("actorLocation", child -> selection.apply(new ActorLocationSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String actorLogin() {
        return cursor.get("actorLogin", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String actorResourcePath() {
        return cursor.get("actorResourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String actorUrl() {
        return cursor.get("actorUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String applicationUrl() {
        return cursor.get("applicationUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String callbackUrl() {
        return cursor.get("callbackUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationName() {
        return cursor.get("oauthApplicationName", ScalarType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationResourcePath() {
        return cursor.get("oauthApplicationResourcePath", ScalarType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationUrl() {
        return cursor.get("oauthApplicationUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable OperationType operationType() {
        return cursor.get("operationType", ScalarType.enumeration(OperationType::of, OperationType.ACCESS));
    }

    @Deprecated
    @Override
    public <R> @Nullable R organization(final Function<OrganizationSelector, R> selection) {
        return cursor.object("organization", child -> selection.apply(new OrganizationSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String organizationName() {
        return cursor.get("organizationName", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String organizationResourcePath() {
        return cursor.get("organizationResourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String organizationUrl() {
        return cursor.get("organizationUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable Integer rateLimit() {
        return cursor.get("rateLimit", ScalarType.INT);
    }

    @Deprecated
    @Override
    public @Nullable OauthApplicationCreateAuditEntryState state() {
        return cursor.get(
                "state",
                ScalarType.enumeration(
                        OauthApplicationCreateAuditEntryState::of, OauthApplicationCreateAuditEntryState.ACTIVE));
    }

    @Deprecated
    @Override
    public <R> @Nullable R user(final Function<UserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new UserSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String userLogin() {
        return cursor.get("userLogin", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String userResourcePath() {
        return cursor.get("userResourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String userUrl() {
        return cursor.get("userUrl", ScalarType.STRING);
    }
}
