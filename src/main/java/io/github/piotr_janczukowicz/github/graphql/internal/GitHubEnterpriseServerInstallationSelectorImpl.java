package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsUploadsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerUserAccountsUploadSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseServerInstallationSelectorImpl implements GitHubEnterpriseServerInstallationSelector {

    private final Cursor cursor;

    GitHubEnterpriseServerInstallationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String customerName() {
        return cursor.requiredScalar("customerName", LeafType.STRING);
    }

    @Override
    public String hostName() {
        return cursor.requiredScalar("hostName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isConnected() {
        return cursor.requiredScalar("isConnected", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAccounts(
            final Paging paging,
            final GitHubEnterpriseServerInstallationUserAccountsFilter filter,
            final Function<GitHubEnterpriseServerUserAccountSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "userAccounts",
                child -> selection.apply(new GitHubEnterpriseServerUserAccountSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseServerUserAccountOrder",
                        filter.orderBy(),
                        GitHubEnterpriseServerUserAccountOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAccounts(
            final Paging paging, final Function<GitHubEnterpriseServerUserAccountSelector, R> selection) {
        return userAccounts(
                paging,
                GitHubEnterpriseServerInstallationUserAccountsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAccountsUploads(
            final Paging paging,
            final GitHubEnterpriseServerInstallationUserAccountsUploadsFilter filter,
            final Function<GitHubEnterpriseServerUserAccountsUploadSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "userAccountsUploads",
                child -> selection.apply(new GitHubEnterpriseServerUserAccountsUploadSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseServerUserAccountsUploadOrder",
                        filter.orderBy(),
                        GitHubEnterpriseServerUserAccountsUploadOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userAccountsUploads(
            final Paging paging, final Function<GitHubEnterpriseServerUserAccountsUploadSelector, R> selection) {
        return userAccountsUploads(
                paging,
                GitHubEnterpriseServerInstallationUserAccountsUploadsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
