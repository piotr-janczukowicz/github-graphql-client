package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RegenerateVerifiableDomainTokenPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"verificationToken\":\"x\"" + "}";

    private static List<Object> readWithArguments(final RegenerateVerifiableDomainTokenPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.verificationToken());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RegenerateVerifiableDomainTokenPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RegenerateVerifiableDomainTokenPayloadSelectorImpl::new,
                RegenerateVerifiableDomainTokenPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
