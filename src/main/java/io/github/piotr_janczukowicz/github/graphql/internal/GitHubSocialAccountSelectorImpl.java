package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountProvider;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSocialAccountSelectorImpl implements GitHubSocialAccountSelector {

    private final Cursor cursor;

    GitHubSocialAccountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String displayName() {
        return cursor.requiredScalar("displayName", LeafType.STRING);
    }

    @Override
    public GitHubSocialAccountProvider provider() {
        return cursor.requiredScalar(
                "provider", LeafType.ofEnum(GitHubSocialAccountProvider::of, GitHubSocialAccountProvider.BLUESKY));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
