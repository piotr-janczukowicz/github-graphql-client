package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSyncState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseServerUserAccountsUploadSelectorImpl
        implements GitHubEnterpriseServerUserAccountsUploadSelector {

    private final Cursor cursor;

    GitHubEnterpriseServerUserAccountsUploadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.requiredObject("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R enterpriseServerInstallation(
            final Function<GitHubEnterpriseServerInstallationSelector, R> selection) {
        return cursor.requiredObject(
                "enterpriseServerInstallation",
                child -> selection.apply(new GitHubEnterpriseServerInstallationSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitHubEnterpriseServerUserAccountsUploadSyncState syncState() {
        return cursor.requiredScalar(
                "syncState",
                LeafType.ofEnum(
                        GitHubEnterpriseServerUserAccountsUploadSyncState::of,
                        GitHubEnterpriseServerUserAccountsUploadSyncState.FAILURE));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
