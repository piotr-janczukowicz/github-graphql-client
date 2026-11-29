package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.AuditEntryActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.OperationType;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRestoreMemberAuditEntryMembershipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.OrgRestoreMemberAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.UserSelector;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class OrgRestoreMemberAuditEntrySelectorImpl implements OrgRestoreMemberAuditEntrySelector {

    private final Cursor cursor;

    OrgRestoreMemberAuditEntrySelectorImpl(final Cursor cursor) {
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
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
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
    public @Nullable Integer restoredCustomEmailRoutingsCount() {
        return cursor.get("restoredCustomEmailRoutingsCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public @Nullable Integer restoredIssueAssignmentsCount() {
        return cursor.get("restoredIssueAssignmentsCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public <R> List<R> restoredMemberships(final Function<OrgRestoreMemberAuditEntryMembershipSelector, R> selection) {
        return cursor.list(
                "restoredMemberships",
                child -> selection.apply(new OrgRestoreMemberAuditEntryMembershipSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable Integer restoredMembershipsCount() {
        return cursor.get("restoredMembershipsCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public @Nullable Integer restoredRepositoriesCount() {
        return cursor.get("restoredRepositoriesCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public @Nullable Integer restoredRepositoryStarsCount() {
        return cursor.get("restoredRepositoryStarsCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public @Nullable Integer restoredRepositoryWatchesCount() {
        return cursor.get("restoredRepositoryWatchesCount", ScalarType.INT);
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
