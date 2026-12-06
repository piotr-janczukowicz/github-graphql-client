package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLicenseSelectorImpl implements GitHubLicenseSelector {

    private final Cursor cursor;

    GitHubLicenseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> conditions(final Function<GitHubLicenseRuleSelector, R> selection) {
        return cursor.requiredList("conditions", child -> selection.apply(new GitHubLicenseRuleSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public boolean featured() {
        return cursor.requiredScalar("featured", LeafType.BOOLEAN);
    }

    @Override
    public boolean hidden() {
        return cursor.requiredScalar("hidden", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String implementation() {
        return cursor.scalar("implementation", LeafType.STRING);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> limitations(final Function<GitHubLicenseRuleSelector, R> selection) {
        return cursor.requiredList("limitations", child -> selection.apply(new GitHubLicenseRuleSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String nickname() {
        return cursor.scalar("nickname", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> permissions(final Function<GitHubLicenseRuleSelector, R> selection) {
        return cursor.requiredList("permissions", child -> selection.apply(new GitHubLicenseRuleSelectorImpl(child)));
    }

    @Override
    public boolean pseudoLicense() {
        return cursor.requiredScalar("pseudoLicense", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String spdxId() {
        return cursor.scalar("spdxId", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
