package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeScanningToolSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubCodeScanningToolSelectorImpl implements GitHubCodeScanningToolSelector {

    private final Cursor cursor;

    GitHubCodeScanningToolSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String alertsThreshold() {
        return cursor.requiredScalar("alertsThreshold", LeafType.STRING);
    }

    @Override
    public String securityAlertsThreshold() {
        return cursor.requiredScalar("securityAlertsThreshold", LeafType.STRING);
    }

    @Override
    public String tool() {
        return cursor.requiredScalar("tool", LeafType.STRING);
    }
}
