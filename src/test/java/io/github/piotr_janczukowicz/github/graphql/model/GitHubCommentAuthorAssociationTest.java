package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCommentAuthorAssociationTest extends AbstractOpenStringEnumTest<GitHubCommentAuthorAssociation> {

    GitHubCommentAuthorAssociationTest() {
        super(
                GitHubCommentAuthorAssociation.class,
                GitHubCommentAuthorAssociation::of,
                GitHubCommentAuthorAssociation::value,
                "unknown-value",
                GitHubCommentAuthorAssociation.UNRECOGNIZED);
    }
}
