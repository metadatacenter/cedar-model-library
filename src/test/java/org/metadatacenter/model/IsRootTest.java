package org.metadatacenter.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class IsRootTest {
  @ParameterizedTest
  @ValueSource(booleans = {true, false})
  void rootFlagRoundTripsAsAJsonBoolean(boolean root) throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    IsRoot flag = IsRoot.forValue(root);
    assertSame(root ? IsRoot.TRUE : IsRoot.FALSE, flag);
    assertEquals(root, flag.getValue());
    String json = mapper.writeValueAsString(flag);
    assertEquals(Boolean.toString(root), json);
    assertSame(flag, mapper.readValue(json, IsRoot.class));
  }
}
