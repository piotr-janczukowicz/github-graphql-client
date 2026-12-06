package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubMetadataSelectorImpl implements GitHubMetadataSelector {

    private final Cursor cursor;

    GitHubMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String gitHubServicesSha() {
        return cursor.requiredScalar("gitHubServicesSha", LeafType.STRING);
    }

    @Override
    public List<String> gitIpAddresses() {
        return cursor.scalarList("gitIpAddresses", LeafType.STRING);
    }

    @Override
    public List<String> githubEnterpriseImporterIpAddresses() {
        return cursor.scalarList("githubEnterpriseImporterIpAddresses", LeafType.STRING);
    }

    @Override
    public List<String> hookIpAddresses() {
        return cursor.scalarList("hookIpAddresses", LeafType.STRING);
    }

    @Override
    public List<String> importerIpAddresses() {
        return cursor.scalarList("importerIpAddresses", LeafType.STRING);
    }

    @Override
    public boolean isPasswordAuthenticationVerifiable() {
        return cursor.requiredScalar("isPasswordAuthenticationVerifiable", LeafType.BOOLEAN);
    }

    @Override
    public List<String> pagesIpAddresses() {
        return cursor.scalarList("pagesIpAddresses", LeafType.STRING);
    }
}
