package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefUpdateRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitHubRefUpdateRuleSelectorImpl implements GitHubRefUpdateRuleSelector {

    private final Cursor cursor;

    GitHubRefUpdateRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowsDeletions() {
        return cursor.requiredScalar("allowsDeletions", LeafType.BOOLEAN);
    }

    @Override
    public boolean allowsForcePushes() {
        return cursor.requiredScalar("allowsForcePushes", LeafType.BOOLEAN);
    }

    @Override
    public boolean blocksCreations() {
        return cursor.requiredScalar("blocksCreations", LeafType.BOOLEAN);
    }

    @Override
    public String pattern() {
        return cursor.requiredScalar("pattern", LeafType.STRING);
    }

    @Override
    public @Nullable Integer requiredApprovingReviewCount() {
        return cursor.scalar("requiredApprovingReviewCount", LeafType.INT);
    }

    @Override
    public List<String> requiredStatusCheckContexts() {
        return cursor.scalarList("requiredStatusCheckContexts", LeafType.STRING);
    }

    @Override
    public boolean requiresCodeOwnerReviews() {
        return cursor.requiredScalar("requiresCodeOwnerReviews", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresConversationResolution() {
        return cursor.requiredScalar("requiresConversationResolution", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresLinearHistory() {
        return cursor.requiredScalar("requiresLinearHistory", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresSignatures() {
        return cursor.requiredScalar("requiresSignatures", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerAllowedToDismissReviews() {
        return cursor.requiredScalar("viewerAllowedToDismissReviews", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanPush() {
        return cursor.requiredScalar("viewerCanPush", LeafType.BOOLEAN);
    }
}
