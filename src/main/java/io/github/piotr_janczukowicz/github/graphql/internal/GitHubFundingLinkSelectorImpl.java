package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingLinkSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingPlatform;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubFundingLinkSelectorImpl implements GitHubFundingLinkSelector {

    private final Cursor cursor;

    GitHubFundingLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubFundingPlatform platform() {
        return cursor.requiredScalar(
                "platform", LeafType.ofEnum(GitHubFundingPlatform::of, GitHubFundingPlatform.BUY_ME_A_COFFEE));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
