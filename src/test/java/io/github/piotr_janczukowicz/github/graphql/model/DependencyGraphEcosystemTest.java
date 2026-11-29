package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DependencyGraphEcosystemTest extends AbstractClosedStringEnumTest<DependencyGraphEcosystem> {

    DependencyGraphEcosystemTest() {
        super(
                DependencyGraphEcosystem.class,
                DependencyGraphEcosystem::of,
                DependencyGraphEcosystem::value,
                "unknown-value");
    }
}
