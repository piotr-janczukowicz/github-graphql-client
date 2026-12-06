package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseServerUserAccountEmailSelectorImpl
        implements GitHubEnterpriseServerUserAccountEmailSelector {

    private final Cursor cursor;

    GitHubEnterpriseServerUserAccountEmailSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String email() {
        return cursor.requiredScalar("email", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isPrimary() {
        return cursor.requiredScalar("isPrimary", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userAccount(
            final Function<GitHubEnterpriseServerUserAccountSelector, R> selection) {
        return cursor.requiredObject(
                "userAccount", child -> selection.apply(new GitHubEnterpriseServerUserAccountSelectorImpl(child)));
    }
}
