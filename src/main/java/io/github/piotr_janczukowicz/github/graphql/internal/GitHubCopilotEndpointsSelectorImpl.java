package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotEndpointsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCopilotEndpointsSelectorImpl implements GitHubCopilotEndpointsSelector {

    private final Cursor cursor;

    GitHubCopilotEndpointsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String api() {
        return cursor.requiredScalar("api", LeafType.STRING);
    }

    @Override
    public @Nullable String exp() {
        return cursor.scalar("exp", LeafType.STRING);
    }

    @Override
    public String originTracker() {
        return cursor.requiredScalar("originTracker", LeafType.STRING);
    }

    @Override
    public String proxy() {
        return cursor.requiredScalar("proxy", LeafType.STRING);
    }

    @Override
    public String telemetry() {
        return cursor.requiredScalar("telemetry", LeafType.STRING);
    }
}
