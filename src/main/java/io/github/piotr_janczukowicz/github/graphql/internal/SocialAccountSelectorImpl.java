package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.SocialAccountProvider;
import io.github.piotr_janczukowicz.github.graphql.model.SocialAccountSelector;

final class SocialAccountSelectorImpl implements SocialAccountSelector {

    private final Cursor cursor;

    SocialAccountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String displayName() {
        return cursor.getRequired("displayName", ScalarType.STRING);
    }

    @Override
    public SocialAccountProvider provider() {
        return cursor.getRequired(
                "provider", ScalarType.enumeration(SocialAccountProvider::of, SocialAccountProvider.BLUESKY));
    }

    @Override
    public String url() {
        return cursor.getRequired("url", ScalarType.STRING);
    }
}
