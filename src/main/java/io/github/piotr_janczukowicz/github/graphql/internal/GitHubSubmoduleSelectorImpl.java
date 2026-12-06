package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubSubmoduleSelectorImpl implements GitHubSubmoduleSelector {

    private final Cursor cursor;

    GitHubSubmoduleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String branch() {
        return cursor.scalar("branch", LeafType.STRING);
    }

    @Override
    public String gitUrl() {
        return cursor.requiredScalar("gitUrl", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String nameRaw() {
        return cursor.requiredScalar("nameRaw", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String pathRaw() {
        return cursor.requiredScalar("pathRaw", LeafType.STRING);
    }

    @Override
    public @Nullable String subprojectCommitOid() {
        return cursor.scalar("subprojectCommitOid", LeafType.STRING);
    }
}
