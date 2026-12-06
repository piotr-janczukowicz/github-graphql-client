package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGpgSignatureSelectorImplTest {

    private static final String RESPONSE = "{" + "\"email\":\"x\"" + "," + "\"isValid\":true" + "," + "\"keyId\":\"x\""
            + "," + "\"payload\":\"x\"" + "," + "\"signature\":\"x\"" + "," + "\"signer\":{\"anyPinnableItems\": true}"
            + "," + "\"state\":\"BAD_CERT\"" + "," + "\"verifiedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"wasSignedByGitHub\":true" + "}";

    private static List<Object> readWithArguments(final GitHubGpgSignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.email());
        values.add(selector.isValid());
        values.add(selector.keyId());
        values.add(selector.payload());
        values.add(selector.signature());
        values.add(selector.signer(GitHubUserSelector::anyPinnableItems));
        values.add(selector.state());
        values.add(selector.verifiedAt());
        values.add(selector.wasSignedByGitHub());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubGpgSignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGpgSignatureSelectorImpl::new, GitHubGpgSignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        GitHubGitSignatureState.BAD_CERT,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
