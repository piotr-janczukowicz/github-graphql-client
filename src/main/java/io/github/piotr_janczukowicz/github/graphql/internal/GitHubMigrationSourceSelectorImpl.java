package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubMigrationSourceSelectorImpl implements GitHubMigrationSourceSelector {

    private final Cursor cursor;

    GitHubMigrationSourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public GitHubMigrationSourceType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitHubMigrationSourceType::of, GitHubMigrationSourceType.AZURE_DEVOPS));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
