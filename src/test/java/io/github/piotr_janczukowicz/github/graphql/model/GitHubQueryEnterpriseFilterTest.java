package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubQueryEnterpriseFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenInvitationTokenIsACredential() {
        final GitHubQueryEnterpriseFilter value = GitHubQueryEnterpriseFilterBuilder.builder(
                        ModelCatalogFixtures.queryEnterpriseFilter())
                .invitationToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("invitationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.invitationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
