package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCommentCannotUpdateReasonTest extends AbstractOpenStringEnumTest<GitHubCommentCannotUpdateReason> {

    GitHubCommentCannotUpdateReasonTest() {
        super(
                GitHubCommentCannotUpdateReason.class,
                GitHubCommentCannotUpdateReason::of,
                GitHubCommentCannotUpdateReason::value,
                "unknown-value",
                GitHubCommentCannotUpdateReason.UNRECOGNIZED);
    }
}
