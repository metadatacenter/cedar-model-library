package org.metadatacenter.model;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The shared names of standalone value constraints and of a field's binding to one. The Java and
 * TypeScript model libraries, the validator and the services all read and write these names, so each
 * one is part of the wire contract. The names an ordinary 1.6.0 document uses must not change.
 */
class ValueConstraintModelNamesTest {

  @Test
  void booleanTypeIsFieldLocal() {
    assertEquals("boolean", ModelNodeNames.FIELD_INPUT_TYPE_BOOLEAN);
    assertTrue(ModelNodeNames.INPUT_TYPES.contains("boolean"));
    assertEquals("xsd:boolean", ModelNodeNames.XSD_BOOLEAN);
    assertEquals("booleanType", ModelNodeNames.VALUE_CONSTRAINTS_BOOLEAN_TYPE);
    assertTrue(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.contains("booleanType"));
    assertFalse(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains("booleanType"));
  }

  @Test
  void durationAndTemporalFieldsUseProjectedKeys() {
    assertTrue(ModelNodeNames.INPUT_TYPES.contains("duration"));
    assertEquals("xsd:duration", ModelNodeNames.XSD_DURATION);
    assertTrue(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.containsAll(Set.of("durationType", "temporalGranularity",
        "timezoneEnabled", "coarsestGranularity", "finestGranularity")));
    assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.contains("granularity"));
    assertFalse(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains("durationType"));
  }

  /**
   * A branch entry's hierarchy operator and a coded constraint's inactive-term flag are optional on both
   * an inline field and a standalone definition. The operator's tokens are the only accepted values.
   */
  @Test
  void hierarchyOperatorAndInactiveFlagUseStableNames() {
    assertEquals("operator", ModelNodeNames.VALUE_CONSTRAINTS_OPERATOR);
    assertEquals("includeInactive", ModelNodeNames.VALUE_CONSTRAINTS_INCLUDE_INACTIVE);
    assertEquals("is-a", ModelNodeNames.VALUE_CONSTRAINTS_OPERATOR_IS_A);
    assertEquals("descendant-of", ModelNodeNames.VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_OF);
    assertEquals("descendant-leaf", ModelNodeNames.VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_LEAF);
    assertEquals(Set.of("is-a", "descendant-of", "descendant-leaf"), ModelNodeNames.VALUE_CONSTRAINTS_OPERATORS);
    for (String rejected : Set.of("child-of", "descendent-of", "descendent-leaf"))
      assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_OPERATORS.contains(rejected), rejected);
    assertTrue(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.containsAll(Set.of("operator", "includeInactive")));
    assertTrue(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains("includeInactive"));
    assertFalse(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains("operator"),
        "an operator belongs to a branch entry, not to the rules");
  }

  @Test
  void theOrdinaryModelVersionIsUnchanged() {
    assertEquals("1.6.0", ModelNodeNames.MODEL_VERSION);
  }

  @Test
  void aValueConstraintAndItsBindingUseTheExtendedModelVersion() {
    assertEquals("1.7.0", ModelNodeNames.VALUE_CONSTRAINT_MODEL_VERSION);
    ResourceVersion ordinary = ResourceVersion.forValue(ModelNodeNames.MODEL_VERSION);
    ResourceVersion extended = ResourceVersion.forValue(ModelNodeNames.VALUE_CONSTRAINT_MODEL_VERSION);
    assertTrue(extended.isValid());
    assertTrue(ordinary.isBefore(extended), "the extended model follows the ordinary one");
  }

  @Test
  void aBindingIsAnIdAndAVersionUnderTheReferenceKey() {
    assertEquals("_valueConstraintRef", ModelNodeNames.VALUE_CONSTRAINT_REF);
    assertEquals(Set.of("id", "version"), ModelNodeNames.VALUE_CONSTRAINT_REF_KEYWORDS);
    assertEquals("/_valueConstraintRef", ModelPaths.VALUE_CONSTRAINT_REF);
    assertEquals("/_valueConstraintRef/id", ModelPaths.VALUE_CONSTRAINT_REF_ID);
    assertEquals("/_valueConstraintRef/version", ModelPaths.VALUE_CONSTRAINT_REF_VERSION);
  }

  @Test
  void aValueConstraintHasItsOwnJsonLdType() {
    assertEquals("https://schema.metadatacenter.org/core/ValueConstraint",
        ModelNodeNames.VALUE_CONSTRAINT_SCHEMA_ARTIFACT_TYPE_IRI);
    assertEquals(URI.create("https://schema.metadatacenter.org/core/ValueConstraint"),
        ModelNodeNames.VALUE_CONSTRAINT_SCHEMA_ARTIFACT_TYPE_URI);
  }

  /**
   * The schema-artifact types are the types a template or an element can contain. A field refers to a
   * value constraint and does not contain one, so a reader that walks children by type must not find it.
   */
  @Test
  void aValueConstraintIsNotATypeAContainerHolds() {
    assertEquals(Set.of(
            "https://schema.metadatacenter.org/core/Template",
            "https://schema.metadatacenter.org/core/TemplateElement",
            "https://schema.metadatacenter.org/core/TemplateField",
            "https://schema.metadatacenter.org/core/StaticTemplateField"),
        ModelNodeNames.SCHEMA_ARTIFACT_TYPE_IRIS);
  }

  /** An ordinary field's keywords and its constraint keywords are unchanged, so 1.6.0 documents read as before. */
  @Test
  void ordinaryFieldKeywordsDoNotIncludeTheBindingOrTheDefinitionKeys() {
    assertFalse(ModelNodeNames.FIELD_SCHEMA_ARTIFACT_KEYWORDS.contains(ModelNodeNames.VALUE_CONSTRAINT_REF));
    assertFalse(ModelNodeNames.SCHEMA_ARTIFACT_KEYWORDS.contains(ModelNodeNames.VALUE_CONSTRAINT_REF));
    for (String key : Set.of("datatype", "unit", "decimalPlaces", "exclude")) {
      assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.contains(key), key);
    }
  }

  @Test
  void aBoundFieldAddsOnlyTheReferenceToTheFieldKeywords() {
    assertTrue(ModelNodeNames.BOUND_FIELD_SCHEMA_ARTIFACT_KEYWORDS.containsAll(
        ModelNodeNames.FIELD_SCHEMA_ARTIFACT_KEYWORDS));
    assertTrue(ModelNodeNames.BOUND_FIELD_SCHEMA_ARTIFACT_KEYWORDS.contains(ModelNodeNames.VALUE_CONSTRAINT_REF));
    assertEquals(ModelNodeNames.FIELD_SCHEMA_ARTIFACT_KEYWORDS.size() + 1,
        ModelNodeNames.BOUND_FIELD_SCHEMA_ARTIFACT_KEYWORDS.size());
  }

  /** A definition carries the schema-artifact envelope and its rules, and nothing a field renders. */
  @Test
  void aDefinitionHasTheEnvelopeAndNoFieldPresentation() {
    Set<String> keywords = ModelNodeNames.VALUE_CONSTRAINT_SCHEMA_ARTIFACT_KEYWORDS;

    for (String key : Set.of("@id", "@type", "@context", "schema:name", "schema:description", "pav:createdOn",
        "pav:createdBy", "pav:lastUpdatedOn", "oslc:modifiedBy", "pav:version", "pav:previousVersion",
        "bibo:status", "schema:schemaVersion", "_valueConstraints")) {
      assertTrue(keywords.contains(key), key);
    }
    for (String key : Set.of("_ui", "properties", "required", "type", "title", "description",
        "additionalProperties", "$schema", "_valueConstraintRef")) {
      assertFalse(keywords.contains(key), key);
    }
  }

  /**
   * A definition's rules use the YAML keys, including a coded definition's top-level exclusion.
   * Field-local settings such as requiredness, multiple choice and a default belong to a field.
   */
  @Test
  void aDefinitionsRuleKeysAreTheYamlRuleKeys() {
    assertEquals(Set.of("datatype", "minLength", "maxLength", "regex", "minValue", "maxValue", "decimalPlaces",
        "unit", "values", "exclude", "granularity", "timezoneEnabled", "coarsestGranularity", "finestGranularity",
        "includeInactive"), ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS);
    for (String key : Set.of("requiredValue", "recommendedValue", "multipleChoice", "defaultValue",
        "selectedByDefault", "numberType", "unitOfMeasure", "decimalPlace", "exclusions", "actions")) {
      assertFalse(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains(key), key);
    }
    assertEquals("exclude", ModelNodeNames.VALUE_CONSTRAINTS_EXCLUDE);
    assertEquals("exclusions", ModelNodeNames.VALUE_CONSTRAINTS_EXCLUSIONS,
        "the legacy per-source list keeps its own name");
    assertEquals("xsd:string", ModelNodeNames.VALUE_CONSTRAINTS_DATATYPE_STRING);
    assertEquals("iri", ModelNodeNames.VALUE_CONSTRAINTS_DATATYPE_IRI);
  }

  /**
   * A coded definition's operands are four atomic kinds and a one-level intersection of them. A bound
   * field's snapshot keeps each reference and adds the referenced rules under "resolved".
   */
  @Test
  void compositionOperandsUseStableNames() {
    assertEquals("values", ModelNodeNames.VALUE_CONSTRAINTS_VALUES);
    assertEquals("exclude", ModelNodeNames.VALUE_CONSTRAINTS_EXCLUDE);
    assertEquals("of", ModelNodeNames.VALUE_CONSTRAINTS_OF);
    assertEquals("resolved", ModelNodeNames.VALUE_CONSTRAINTS_RESOLVED);
    assertEquals("reference", ModelNodeNames.VALUE_CONSTRAINTS_OPERAND_REFERENCE);
    assertEquals("intersection", ModelNodeNames.VALUE_CONSTRAINTS_OPERAND_INTERSECTION);
    assertEquals(Set.of("ontology", "class", "branch", "reference"),
        ModelNodeNames.VALUE_CONSTRAINTS_ATOMIC_OPERAND_TYPES);
    assertEquals(Set.of("ontology", "class", "branch", "reference", "intersection"),
        ModelNodeNames.VALUE_CONSTRAINTS_OPERAND_TYPES);
    assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_ATOMIC_OPERAND_TYPES.contains("intersection"),
        "an intersection never nests inside another");
    assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_OPERAND_TYPES.contains("valueSet"),
        "a definition has no value-set operand");
    for (String key : Set.of("of", "resolved", "reference", "intersection")) {
      assertFalse(ModelNodeNames.VALUE_CONSTRAINT_DEFINITION_KEYWORDS.contains(key), key);
      assertFalse(ModelNodeNames.VALUE_CONSTRAINTS_KEYWORDS.contains(key), key);
    }
  }
}
