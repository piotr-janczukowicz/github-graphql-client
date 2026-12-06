package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2MultiSelectFieldOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionColor;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubProjectV2MultiSelectFieldOptionSelectorImpl implements GitHubProjectV2MultiSelectFieldOptionSelector {

    private final Cursor cursor;

    GitHubProjectV2MultiSelectFieldOptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubProjectV2SingleSelectFieldOptionColor color() {
        return cursor.requiredScalar(
                "color",
                LeafType.ofEnum(
                        GitHubProjectV2SingleSelectFieldOptionColor::of,
                        GitHubProjectV2SingleSelectFieldOptionColor.BLUE));
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String descriptionHTML() {
        return cursor.requiredScalar("descriptionHTML", LeafType.STRING);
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
    public String nameHTML() {
        return cursor.requiredScalar("nameHTML", LeafType.STRING);
    }
}
