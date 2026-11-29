package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CreateRepositoryCustomPropertyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"repositoryCustomProperty\":{\"allowedValues\": [\"x\"]}" + "}";

    private static List<Object> readWithArguments(final CreateRepositoryCustomPropertyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.repositoryCustomProperty(RepositoryCustomPropertySelector::allowedValues));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CreateRepositoryCustomPropertyPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CreateRepositoryCustomPropertyPayloadSelectorImpl::new,
                CreateRepositoryCustomPropertyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"));
    }
}
