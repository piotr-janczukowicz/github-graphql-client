package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.DeploymentSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CreateDeploymentPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autoMerged\":true" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"deployment\":{\"commitOid\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final CreateDeploymentPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoMerged());
        values.add(selector.clientMutationId());
        values.add(selector.deployment(DeploymentSelector::commitOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CreateDeploymentPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CreateDeploymentPayloadSelectorImpl::new,
                CreateDeploymentPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x");
    }
}
