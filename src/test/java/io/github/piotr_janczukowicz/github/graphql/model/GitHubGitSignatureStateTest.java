package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGitSignatureStateTest extends AbstractOpenStringEnumTest<GitHubGitSignatureState> {

    GitHubGitSignatureStateTest() {
        super(
                GitHubGitSignatureState.class,
                GitHubGitSignatureState::of,
                GitHubGitSignatureState::value,
                "unknown-value",
                GitHubGitSignatureState.UNRECOGNIZED);
    }
}
