package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryPackageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSecurityAdvisoryPackageSelectorImpl implements GitHubSecurityAdvisoryPackageSelector {

    private final Cursor cursor;

    GitHubSecurityAdvisoryPackageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubSecurityAdvisoryEcosystem ecosystem() {
        return cursor.requiredScalar(
                "ecosystem",
                LeafType.ofEnum(GitHubSecurityAdvisoryEcosystem::of, GitHubSecurityAdvisoryEcosystem.ACTIONS));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
