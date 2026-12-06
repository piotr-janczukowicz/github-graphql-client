package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRegenerateVerifiableDomainTokenPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"verificationToken\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubRegenerateVerifiableDomainTokenPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.verificationToken());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRegenerateVerifiableDomainTokenPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRegenerateVerifiableDomainTokenPayloadSelectorImpl::new,
                GitHubRegenerateVerifiableDomainTokenPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
