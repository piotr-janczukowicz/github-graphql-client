package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountEmailsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseServerUserAccountSelectorImpl implements GitHubEnterpriseServerUserAccountSelector {

    private final Cursor cursor;

    GitHubEnterpriseServerUserAccountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> emails(
            final Paging paging,
            final GitHubEnterpriseServerUserAccountEmailsFilter filter,
            final Function<GitHubEnterpriseServerUserAccountEmailSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "emails",
                child -> selection.apply(new GitHubEnterpriseServerUserAccountEmailSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseServerUserAccountEmailOrder",
                        filter.orderBy(),
                        GitHubEnterpriseServerUserAccountEmailOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> emails(
            final Paging paging, final Function<GitHubEnterpriseServerUserAccountEmailSelector, R> selection) {
        return emails(
                paging,
                GitHubEnterpriseServerUserAccountEmailsFilterBuilder.builder().build(),
                selection);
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
    public boolean isSiteAdmin() {
        return cursor.requiredScalar("isSiteAdmin", LeafType.BOOLEAN);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
    }

    @Override
    public @Nullable String profileName() {
        return cursor.scalar("profileName", LeafType.STRING);
    }

    @Override
    public Instant remoteCreatedAt() {
        return cursor.requiredScalar("remoteCreatedAt", LeafType.INSTANT);
    }

    @Override
    public int remoteUserId() {
        return cursor.requiredScalar("remoteUserId", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
