package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ActorTypeTest extends AbstractClosedStringEnumTest<ActorType> {

    ActorTypeTest() {
        super(ActorType.class, ActorType::of, ActorType::value, "unknown-value");
    }
}
