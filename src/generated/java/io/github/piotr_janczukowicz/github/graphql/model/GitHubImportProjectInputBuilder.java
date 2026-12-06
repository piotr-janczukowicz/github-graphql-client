package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubImportProjectInputBuilder {

    private String body;
    private String clientMutationId;
    private List<GitHubProjectColumnImport> columnImports;
    private String name;
    private String ownerName;
    private Boolean isPublic;

    private GitHubImportProjectInputBuilder() {}

    public static GitHubImportProjectInputBuilder builder() {
        return new GitHubImportProjectInputBuilder();
    }

    public static GitHubImportProjectInputBuilder builder(final GitHubImportProjectInput from) {
        return new GitHubImportProjectInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .columnImports(from.columnImports())
                .name(from.name())
                .ownerName(from.ownerName())
                .isPublic(from.isPublic());
    }

    public GitHubImportProjectInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubImportProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubImportProjectInputBuilder columnImports(final List<GitHubProjectColumnImport> columnImports) {
        this.columnImports = columnImports;
        return this;
    }

    public GitHubImportProjectInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubImportProjectInputBuilder ownerName(final String ownerName) {
        this.ownerName = ownerName;
        return this;
    }

    public GitHubImportProjectInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubImportProjectInput build() {
        return new GitHubImportProjectInput(body, clientMutationId, columnImports, name, ownerName, isPublic);
    }
}
