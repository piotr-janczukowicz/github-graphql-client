package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldMilestoneValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemFieldMilestoneValueSelectorImpl
        implements GitHubProjectV2ItemFieldMilestoneValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemFieldMilestoneValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitHubMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitHubMilestoneSelectorImpl(child)));
    }
}
