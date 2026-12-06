package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGpgSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGitSignatureSelectorImplTest {

    private static final String RESPONSE = "{" + "\"email\":\"x\"" + "," + "\"isValid\":true" + ","
            + "\"payload\":\"x\"" + "," + "\"signature\":\"x\"" + "," + "\"signer\":{\"anyPinnableItems\": true}" + ","
            + "\"state\":\"BAD_CERT\"" + "," + "\"verifiedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"wasSignedByGitHub\":true" + "," + "\"__typename\":\"GpgSignature\"" + "}";

    private static List<Object> readWithArguments(final GitHubGitSignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.email());
        values.add(selector.isValid());
        values.add(selector.payload());
        values.add(selector.signature());
        values.add(selector.signer(GitHubUserSelector::anyPinnableItems));
        values.add(selector.state());
        values.add(selector.verifiedAt());
        values.add(selector.wasSignedByGitHub());
        values.add(selector.on(GitHubGpgSignatureSelector.class, GitHubGpgSignatureSelector::email));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubGitSignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubGitSignatureSelectorImpl::new, GitHubGitSignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        "x",
                        "x",
                        true,
                        GitHubGitSignatureState.BAD_CERT,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x");
    }
}
