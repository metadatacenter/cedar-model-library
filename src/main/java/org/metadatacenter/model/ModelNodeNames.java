package org.metadatacenter.model;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModelNodeNames
{

  private ModelNodeNames()
  {
  }

  public static final String MODEL_VERSION = "1.6.0";

  // The model version of a standalone value constraint, of a field that binds one, and of every element
  // and template that encloses such a field. Every other artifact keeps MODEL_VERSION.
  public static final String VALUE_CONSTRAINT_MODEL_VERSION = "1.7.0";

  /*
   * JSON-LD Keywords
   */
  public static final String JSON_LD_CONTEXT = "@context";
  public static final String JSON_LD_ID = "@id";
  public static final String JSON_LD_TYPE = "@type";
  public static final String JSON_LD_VALUE = "@value";
  public static final String JSON_LD_GRAPH = "@graph";
  public static final String JSON_LD_BASE = "@base";
  public static final String JSON_LD_CONTAINER = "@container";
  public static final String JSON_LD_INDEX = "@index";
  public static final String JSON_LD_LANGUAGE = "@language";
  public static final String JSON_LD_LIST = "@list";
  public static final String JSON_LD_NEST = "@nest";
  public static final String JSON_LD_NONE = "@none";
  public static final String JSON_LD_PREFIX = "@prefix";
  public static final String JSON_LD_REVERSE = "@reverse";
  public static final String JSON_LD_VERSION = "@version";
  public static final String JSON_LD_VOCAB = "@vocab";

  public static final Set<String> JSON_LD_KEYWORDS = Stream.of(JSON_LD_CONTEXT, JSON_LD_ID, JSON_LD_TYPE, JSON_LD_VALUE,
      JSON_LD_GRAPH, JSON_LD_BASE, JSON_LD_CONTAINER, JSON_LD_INDEX, JSON_LD_LANGUAGE, JSON_LD_LIST, JSON_LD_NEST,
      JSON_LD_NONE, JSON_LD_PREFIX, JSON_LD_REVERSE, JSON_LD_VERSION, JSON_LD_VOCAB)
    .collect(Collectors.toUnmodifiableSet());

  /*
   * JSON Schema Keywords
   */
  public static final String JSON_SCHEMA_SCHEMA = "$schema";
  public static final String JSON_SCHEMA_SCHEMA_IRI = "http://json-schema.org/draft-04/schema#";
  public static final String JSON_SCHEMA_REF = "$ref";
  public static final String JSON_SCHEMA_TYPE = "type";
  public static final String JSON_SCHEMA_ARRAY = "array";
  public static final String JSON_SCHEMA_OBJECT = "object";
  public static final String JSON_SCHEMA_TITLE = "title";
  public static final String JSON_SCHEMA_DESCRIPTION = "description";
  public static final String JSON_SCHEMA_PROPERTIES = "properties";
  public static final String JSON_SCHEMA_FORMAT = "format";
  public static final String JSON_SCHEMA_FORMAT_URI = "uri";
  public static final String JSON_SCHEMA_FORMAT_DATE_TIME = "date-time";
  public static final String JSON_SCHEMA_STRING = "string";
  public static final String JSON_SCHEMA_NULL = "null";
  public static final String JSON_SCHEMA_ENUM = "enum";
  public static final String JSON_SCHEMA_ONE_OF = "oneOf";
  public static final String JSON_SCHEMA_ITEMS = "items";
  public static final String JSON_SCHEMA_UNIQUE_ITEMS = "uniqueItems";
  public static final String JSON_SCHEMA_MIN_ITEMS = "minItems";
  public static final String JSON_SCHEMA_MAX_ITEMS = "maxItems";
  public static final String JSON_SCHEMA_MIN_LENGTH = "minLength";
  public static final String JSON_SCHEMA_MAX_LENGTH = "maxLength";
  public static final String JSON_SCHEMA_MINIMUM = "minimum";
  public static final String JSON_SCHEMA_REQUIRED = "required";
  public static final String JSON_SCHEMA_PATTERN_PROPERTIES = "patternProperties";
  public static final String JSON_SCHEMA_ADDITIONAL_PROPERTIES = "additionalProperties";

  public static final Set<String> JSON_SCHEMA_KEYWORDS = Stream.of(JSON_SCHEMA_SCHEMA, JSON_SCHEMA_SCHEMA_IRI,
    JSON_SCHEMA_REF, JSON_SCHEMA_TYPE, JSON_SCHEMA_ARRAY, JSON_SCHEMA_OBJECT, JSON_SCHEMA_TITLE,
    JSON_SCHEMA_DESCRIPTION, JSON_SCHEMA_PROPERTIES, JSON_SCHEMA_FORMAT, JSON_SCHEMA_FORMAT_URI,
    JSON_SCHEMA_FORMAT_DATE_TIME, JSON_SCHEMA_STRING, JSON_SCHEMA_NULL, JSON_SCHEMA_ENUM, JSON_SCHEMA_ONE_OF,
    JSON_SCHEMA_ITEMS, JSON_SCHEMA_UNIQUE_ITEMS, JSON_SCHEMA_MIN_ITEMS, JSON_SCHEMA_MAX_ITEMS, JSON_SCHEMA_MIN_LENGTH,
    JSON_SCHEMA_MAX_LENGTH, JSON_SCHEMA_MINIMUM, JSON_SCHEMA_REQUIRED, JSON_SCHEMA_PATTERN_PROPERTIES,
    JSON_SCHEMA_ADDITIONAL_PROPERTIES).collect(Collectors.toUnmodifiableSet());

  /*
   * CEDAR Artifact Keywords
   */

  // CEDAR model keywords that can occur at the top level of all (schema and instance) artifacts
  public static final String SCHEMA_ORG_NAME = "schema:name";
  public static final String SCHEMA_ORG_DESCRIPTION = "schema:description";
  public static final String SCHEMA_ORG_IDENTIFIER = "schema:identifier";
  public static final String PAV_CREATED_ON = "pav:createdOn";
  public static final String PAV_CREATED_BY = "pav:createdBy";
  public static final String PAV_LAST_UPDATED_ON = "pav:lastUpdatedOn";
  public static final String PAV_DERIVED_FROM = "pav:derivedFrom";
  public static final String OSLC_MODIFIED_BY = "oslc:modifiedBy";

  public static final String SCHEMA_ORG_TITLE = "schema:title";

  public static final Set<String> ARTIFACT_KEYWORDS = Stream.concat(JSON_LD_KEYWORDS.stream(),
    Stream.of(SCHEMA_ORG_NAME, SCHEMA_ORG_DESCRIPTION, SCHEMA_ORG_IDENTIFIER, PAV_CREATED_ON, PAV_CREATED_BY,
      PAV_LAST_UPDATED_ON, PAV_DERIVED_FROM, OSLC_MODIFIED_BY)).collect(Collectors.toUnmodifiableSet());

  // CEDAR model keywords that can occur at the top level of all schema artifacts
  public static final String SCHEMA_ORG_SCHEMA_VERSION = "schema:schemaVersion";
  public static final String PAV_VERSION = "pav:version";
  public static final String PAV_PREVIOUS_VERSION = "pav:previousVersion";
  public static final String BIBO_STATUS = "bibo:status";
  public static final String UI = "_ui";

  public static final Set<String> SCHEMA_ARTIFACT_KEYWORDS = Stream.concat(
      Stream.concat(ARTIFACT_KEYWORDS.stream(), JSON_SCHEMA_KEYWORDS.stream()),
      Stream.of(SCHEMA_ORG_SCHEMA_VERSION, SCHEMA_ORG_TITLE, PAV_VERSION, PAV_PREVIOUS_VERSION, BIBO_STATUS, UI))
    .collect(Collectors.toUnmodifiableSet());

  public static final Set<String> TEMPLATE_SCHEMA_ARTIFACT_KEYWORDS = SCHEMA_ARTIFACT_KEYWORDS;

  public static final Set<String> ELEMENT_SCHEMA_ARTIFACT_KEYWORDS = SCHEMA_ARTIFACT_KEYWORDS;

  // CEDAR model keywords that can occur at the top level of field schema artifacts
  public static final String VALUE_CONSTRAINTS = "_valueConstraints";

  public static final Set<String> FIELD_SCHEMA_ARTIFACT_KEYWORDS = Stream.concat(SCHEMA_ARTIFACT_KEYWORDS.stream(),
    Stream.of(VALUE_CONSTRAINTS)).collect(Collectors.toUnmodifiableSet());

  // A field that binds a standalone value constraint records the exact revision it uses here, beside its
  // ordinary _valueConstraints, which carry the effective rules. The reference holds exactly an "id" and a
  // scalar "version". It occurs only at VALUE_CONSTRAINT_MODEL_VERSION, so it is deliberately not one of
  // FIELD_SCHEMA_ARTIFACT_KEYWORDS: a reader of the current model must not accept it as ordinary.
  public static final String VALUE_CONSTRAINT_REF = "_valueConstraintRef";
  public static final String VALUE_CONSTRAINT_REF_ID = "id";
  public static final String VALUE_CONSTRAINT_REF_VERSION = "version";

  public static final Set<String> VALUE_CONSTRAINT_REF_KEYWORDS = Stream.of(VALUE_CONSTRAINT_REF_ID,
    VALUE_CONSTRAINT_REF_VERSION).collect(Collectors.toUnmodifiableSet());

  public static final Set<String> BOUND_FIELD_SCHEMA_ARTIFACT_KEYWORDS = Stream.concat(
    FIELD_SCHEMA_ARTIFACT_KEYWORDS.stream(), Stream.of(VALUE_CONSTRAINT_REF)).collect(Collectors.toUnmodifiableSet());

  // CEDAR model keywords that can occur at the top level of a standalone value constraint. A value
  // constraint has the schema-artifact envelope and lifecycle, and no JSON Schema keywords and no _ui.
  public static final Set<String> VALUE_CONSTRAINT_SCHEMA_ARTIFACT_KEYWORDS = Stream.concat(
      ARTIFACT_KEYWORDS.stream(),
      Stream.of(SCHEMA_ORG_SCHEMA_VERSION, PAV_VERSION, PAV_PREVIOUS_VERSION, BIBO_STATUS, VALUE_CONSTRAINTS))
    .collect(Collectors.toUnmodifiableSet());

  // CEDAR model keywords that can occur at the top level of template instance artifacts
  public static final String SCHEMA_IS_BASED_ON = "schema:isBasedOn";

  // The annotations block (_annotations = ANNOTATIONS, declared below) is read separately, not as
  // a child instance value, so it is a reserved instance-level keyword. Inlined as a literal here
  // to avoid a static-initialization order dependency on the ANNOTATIONS constant.
  public static final Set<String> INSTANCE_ARTIFACT_KEYWORDS = Stream.concat(
    ARTIFACT_KEYWORDS.stream(), Stream.of("_annotations")).collect(Collectors.toUnmodifiableSet());

  public static final Set<String> TEMPLATE_INSTANCE_ARTIFACT_KEYWORDS = Stream.concat(
    INSTANCE_ARTIFACT_KEYWORDS.stream(), Stream.of(SCHEMA_IS_BASED_ON)).collect(Collectors.toUnmodifiableSet());

  public static final Set<String> ELEMENT_INSTANCE_ARTIFACT_KEYWORDS = INSTANCE_ARTIFACT_KEYWORDS;

  // Fixed entries of a template / element schema artifact's JSON Schema "required" array, in
  // rendering order. The renderer appends the artifact's (non-static, non-attribute-value) child
  // keys after these.
  public static final List<String> TEMPLATE_SCHEMA_ARTIFACT_JSON_SCHEMA_REQUIRED = List.of(JSON_LD_CONTEXT, JSON_LD_ID,
    SCHEMA_IS_BASED_ON, SCHEMA_ORG_NAME, SCHEMA_ORG_DESCRIPTION, PAV_CREATED_ON, PAV_CREATED_BY, PAV_LAST_UPDATED_ON,
    OSLC_MODIFIED_BY);

  public static final List<String> ELEMENT_SCHEMA_ARTIFACT_JSON_SCHEMA_REQUIRED = List.of(JSON_LD_CONTEXT, JSON_LD_ID);

  // Keywords that can occur in a field instance artifact
  public static final String RDFS_LABEL = "rdfs:label";
  public static final String SKOS_NOTATION = "skos:notation";
  public static final String SKOS_PREFLABEL = "skos:prefLabel";
  public static final String SKOS_ALTLABEL = "skos:altLabel";

  public static final Set<String> FIELD_INSTANCE_ARTIFACT_KEYWORDS = Stream.concat(INSTANCE_ARTIFACT_KEYWORDS.stream(),
      Stream.of(JSON_LD_ID, JSON_LD_VALUE, RDFS_LABEL, SKOS_NOTATION, SKOS_PREFLABEL, SKOS_ALTLABEL))
    .collect(Collectors.toUnmodifiableSet());

  // CEDAR keywords that can occur in a template and element schema artifact's _UI object;
  public static final String UI_PROPERTY_LABELS = "propertyLabels";
  public static final String UI_PROPERTY_DESCRIPTIONS = "propertyDescriptions";
  public static final String UI_ORDER = "order";

  public static final Set<String> TEMPLATE_SCHEMA_UI_KEYWORDS = Stream.of(UI_ORDER, UI_PROPERTY_LABELS,
    UI_PROPERTY_DESCRIPTIONS).collect(Collectors.toUnmodifiableSet());

  public static final Set<String> ELEMENT_SCHEMA_UI_KEYWORDS = Stream.of(UI_ORDER, UI_PROPERTY_LABELS,
    UI_PROPERTY_DESCRIPTIONS).collect(Collectors.toUnmodifiableSet());

  // CEDAR keywords that can occur in a field schema artifact's _UI object;
  public static final String UI_VALUE_RECOMMENDATION_ENABLED = "valueRecommendationEnabled";
  public static final String UI_RECOMMENDED_VALUE = "recommendedValue";
  public static final String UI_CONTINUE_PREVIOUS_LINE = "continuePreviousLine";
  public static final String UI_FIELD_INPUT_TYPE = "inputType";
  public static final String UI_HIDDEN = "hidden";
  public static final String UI_INPUT_TIME_FORMAT = "inputTimeFormat";
  public static final String UI_TEMPORAL_GRANULARITY = "temporalGranularity";
  public static final String UI_TIMEZONE_ENABLED = "timezoneEnabled";
  public static final String UI_CONTENT = "_content";
  public static final String UI_SIZE = "_size";
  public static final String UI_WIDTH = "width";
  public static final String UI_HEIGHT = "height";
  public static final String UI_HEADER = "header";
  public static final String UI_FOOTER = "footer";

  public static final Set<String> FIELD_SCHEMA_UI_KEYWORDS = Stream.of(UI_VALUE_RECOMMENDATION_ENABLED,
    UI_RECOMMENDED_VALUE, UI_CONTINUE_PREVIOUS_LINE, UI_FIELD_INPUT_TYPE, UI_HIDDEN, UI_INPUT_TIME_FORMAT,
    UI_TEMPORAL_GRANULARITY, UI_TIMEZONE_ENABLED).collect(Collectors.toUnmodifiableSet());

  // CEDAR field input types
  public static final String FIELD_INPUT_TYPE_TEXTFIELD = "textfield";
  public static final String FIELD_INPUT_TYPE_TEXTAREA = "textarea";
  public static final String FIELD_INPUT_TYPE_RADIO = "radio";
  public static final String FIELD_INPUT_TYPE_CHECKBOX = "checkbox";
  public static final String FIELD_INPUT_TYPE_TEMPORAL = "temporal";
  public static final String FIELD_INPUT_TYPE_DURATION = "duration";
  public static final String FIELD_INPUT_TYPE_BOOLEAN = "boolean";
  public static final String FIELD_INPUT_TYPE_EMAIL = "email";
  public static final String FIELD_INPUT_TYPE_LIST = "list";
  public static final String FIELD_INPUT_TYPE_NUMERIC = "numeric";
  public static final String FIELD_INPUT_TYPE_PHONE_NUMBER = "phone-number";
  public static final String FIELD_INPUT_TYPE_PAGE_BREAK = "page-break";
  public static final String FIELD_INPUT_TYPE_SECTION_BREAK = "section-break";
  public static final String FIELD_INPUT_TYPE_RICH_TEXT = "richtext";
  public static final String FIELD_INPUT_TYPE_IMAGE = "image";
  public static final String FIELD_INPUT_TYPE_LINK = "link";
  public static final String FIELD_INPUT_TYPE_EXT_ROR = "ext-ror";
  public static final String FIELD_INPUT_TYPE_EXT_ORCID = "ext-orcid";
  public static final String FIELD_INPUT_TYPE_EXT_PFAS = "ext-pfas";
  public static final String FIELD_INPUT_TYPE_EXT_RRID = "ext-rrid";
  public static final String FIELD_INPUT_TYPE_EXT_PUBMED = "ext-pubmed";
  public static final String FIELD_INPUT_TYPE_EXT_NIH_GRANT_ID = "ext-nih-grant-id";
  public static final String FIELD_INPUT_TYPE_EXT_DOI = "ext-doi";
  public static final String FIELD_INPUT_TYPE_YOUTUBE = "youtube";
  public static final String FIELD_INPUT_TYPE_ATTRIBUTE_VALUE = "attribute-value";

  public static final Set<String> INPUT_TYPES = Stream.of(FIELD_INPUT_TYPE_TEXTFIELD, FIELD_INPUT_TYPE_TEXTAREA,
    FIELD_INPUT_TYPE_RADIO, FIELD_INPUT_TYPE_CHECKBOX, FIELD_INPUT_TYPE_TEMPORAL, FIELD_INPUT_TYPE_DURATION, FIELD_INPUT_TYPE_BOOLEAN, FIELD_INPUT_TYPE_EMAIL,
    FIELD_INPUT_TYPE_LIST, FIELD_INPUT_TYPE_NUMERIC, FIELD_INPUT_TYPE_PHONE_NUMBER, FIELD_INPUT_TYPE_PAGE_BREAK,
    FIELD_INPUT_TYPE_SECTION_BREAK, FIELD_INPUT_TYPE_RICH_TEXT, FIELD_INPUT_TYPE_IMAGE, FIELD_INPUT_TYPE_LINK,
    FIELD_INPUT_TYPE_EXT_ROR, FIELD_INPUT_TYPE_EXT_ORCID, FIELD_INPUT_TYPE_EXT_PFAS, FIELD_INPUT_TYPE_EXT_RRID,
    FIELD_INPUT_TYPE_EXT_NIH_GRANT_ID, FIELD_INPUT_TYPE_EXT_PUBMED, FIELD_INPUT_TYPE_EXT_DOI, FIELD_INPUT_TYPE_YOUTUBE,
    FIELD_INPUT_TYPE_ATTRIBUTE_VALUE).collect(Collectors.toUnmodifiableSet());

  // CEDAR keywords that can occur in a field schema artifact's _valueConstraints object
  public static final String VALUE_CONSTRAINTS_ONTOLOGIES = "ontologies";
  public static final String VALUE_CONSTRAINTS_VALUE_SETS = "valueSets";
  public static final String VALUE_CONSTRAINTS_CLASSES = "classes";
  public static final String VALUE_CONSTRAINTS_BRANCHES = "branches";
  public static final String VALUE_CONSTRAINTS_LITERALS = "literals";
  public static final String VALUE_CONSTRAINTS_MULTIPLE_CHOICE = "multipleChoice";
  public static final String VALUE_CONSTRAINTS_DEFAULT_VALUE = "defaultValue";
  public static final String VALUE_CONSTRAINTS_TERM_URI = "termUri";
  public static final String VALUE_CONSTRAINTS_DEFAULT_VALUE_TERM_URI = "termUri";
  public static final String VALUE_CONSTRAINTS_URI = "uri";
  public static final String VALUE_CONSTRAINTS_LABEL = "label";
  public static final String VALUE_CONSTRAINTS_PREFLABEL = "prefLabel";
  public static final String VALUE_CONSTRAINTS_TYPE = "type";
  public static final String VALUE_CONSTRAINTS_TYPE_ONTOLOGY_CLASS = "OntologyClass";
  public static final String VALUE_CONSTRAINTS_TYPE_VALUE = "Value";
  public static final String VALUE_CONSTRAINTS_NAME = "name";
  public static final String VALUE_CONSTRAINTS_SOURCE = "source";
  public static final String VALUE_CONSTRAINTS_SOURCE_URI = "sourceUri";
  public static final String VALUE_CONSTRAINTS_ACRONYM = "acronym";
  public static final String VALUE_CONSTRAINTS_NUM_TERMS = "numTerms";
  public static final String VALUE_CONSTRAINTS_MAX_DEPTH = "maxDepth";
  public static final String VALUE_CONSTRAINTS_VS_COLLECTION = "vsCollection";
  // Source-explicit, version-pinned value constraints (additive; see VERSIONING-ROADMAP "The Model" §6). All
  // optional: an entry without them means the BioPortal source, latest version, acronym-derived iri.
  public static final String VALUE_CONSTRAINTS_IRI = "iri";
  public static final String VALUE_CONSTRAINTS_SOURCE_SYSTEM = "sourceSystem";
  public static final String VALUE_CONSTRAINTS_VERSION = "version";
  public static final String VALUE_CONSTRAINTS_VERSION_ID = "id";
  public static final String VALUE_CONSTRAINTS_VERSION_EFFECTIVE_DATE = "effectiveDate";
  public static final String VALUE_CONSTRAINTS_VERSION_DECLARED_VERSION = "declaredVersion";
  public static final String VALUE_CONSTRAINTS_EXCLUSIONS = "exclusions";
  public static final String VALUE_CONSTRAINTS_REQUIRED_VALUE = "requiredValue";
  public static final String VALUE_CONSTRAINTS_RECOMMENDED_VALUE = "recommendedValue";
  public static final String VALUE_CONSTRAINTS_REGEX = "regex";
  public static final String VALUE_CONSTRAINTS_SELECTED_BY_DEFAULT = "selectedByDefault";
  public static final String VALUE_CONSTRAINTS_MIN_STRING_LENGTH = "minLength";
  public static final String VALUE_CONSTRAINTS_MAX_STRING_LENGTH = "maxLength";
  public static final String VALUE_CONSTRAINTS_MIN_NUMBER_VALUE = "minValue";
  public static final String VALUE_CONSTRAINTS_MAX_NUMBER_VALUE = "maxValue";
  public static final String VALUE_CONSTRAINTS_DECIMAL_PLACE = "decimalPlace";
  public static final String VALUE_CONSTRAINTS_NUMBER_TYPE = "numberType";
  public static final String VALUE_CONSTRAINTS_UNIT_OF_MEASURE = "unitOfMeasure";
  public static final String VALUE_CONSTRAINTS_TEMPORAL_TYPE = "temporalType";
  public static final String VALUE_CONSTRAINTS_TIMEZONE_ENABLED = "timezoneEnabled";
  public static final String VALUE_CONSTRAINTS_TEMPORAL_GRANULARITY = "temporalGranularity";
  public static final String VALUE_CONSTRAINTS_GRANULARITY = "granularity";
  public static final String VALUE_CONSTRAINTS_FINEST_GRANULARITY = "finestGranularity";
  public static final String VALUE_CONSTRAINTS_COARSEST_GRANULARITY = "coarsestGranularity";
  public static final String VALUE_CONSTRAINTS_DURATION_TYPE = "durationType";
  public static final String VALUE_CONSTRAINTS_BOOLEAN_TYPE = "booleanType";
  public static final String VALUE_CONSTRAINTS_ACTIONS = "actions";
  public static final String VALUE_CONSTRAINTS_ACTION = "action";
  public static final String VALUE_CONSTRAINTS_ACTION_MOVE = "move";
  public static final String VALUE_CONSTRAINTS_ACTION_DELETE = "delete";
  public static final String VALUE_CONSTRAINTS_ACTION_TO = "to";
  // Hierarchy semantics of a branch entry. An absent operator means "is-a": the base term and every
  // term below it. "descendant-of" excludes the base term, and "descendant-leaf" admits only leaves
  // below it. Absent means the default, so a document that predates the operator reads unchanged.
  public static final String VALUE_CONSTRAINTS_OPERATOR = "operator";
  public static final String VALUE_CONSTRAINTS_OPERATOR_IS_A = "is-a";
  public static final String VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_OF = "descendant-of";
  public static final String VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_LEAF = "descendant-leaf";
  public static final Set<String> VALUE_CONSTRAINTS_OPERATORS = Stream.of(VALUE_CONSTRAINTS_OPERATOR_IS_A,
    VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_OF, VALUE_CONSTRAINTS_OPERATOR_DESCENDANT_LEAF)
    .collect(Collectors.toUnmodifiableSet());
  // Whether a coded constraint admits inactive (retired or deprecated) terms. Absent means false.
  public static final String VALUE_CONSTRAINTS_INCLUDE_INACTIVE = "includeInactive";

  public static final Set<String> VALUE_CONSTRAINTS_KEYWORDS = Stream.of(VALUE_CONSTRAINTS_ONTOLOGIES,
    VALUE_CONSTRAINTS_VALUE_SETS, VALUE_CONSTRAINTS_CLASSES, VALUE_CONSTRAINTS_BRANCHES, VALUE_CONSTRAINTS_LITERALS,
    VALUE_CONSTRAINTS_MULTIPLE_CHOICE, VALUE_CONSTRAINTS_DEFAULT_VALUE, VALUE_CONSTRAINTS_URI,
    VALUE_CONSTRAINTS_IRI, VALUE_CONSTRAINTS_SOURCE_SYSTEM, VALUE_CONSTRAINTS_VERSION,
    VALUE_CONSTRAINTS_NUM_TERMS, VALUE_CONSTRAINTS_MAX_DEPTH, VALUE_CONSTRAINTS_VS_COLLECTION, VALUE_CONSTRAINTS_SOURCE,
    VALUE_CONSTRAINTS_SOURCE_URI, VALUE_CONSTRAINTS_TERM_URI, VALUE_CONSTRAINTS_DEFAULT_VALUE_TERM_URI,
    VALUE_CONSTRAINTS_LABEL, VALUE_CONSTRAINTS_PREFLABEL, VALUE_CONSTRAINTS_TYPE, VALUE_CONSTRAINTS_TYPE_ONTOLOGY_CLASS,
    VALUE_CONSTRAINTS_TYPE_VALUE, VALUE_CONSTRAINTS_NAME, VALUE_CONSTRAINTS_ACRONYM, VALUE_CONSTRAINTS_EXCLUSIONS,
    VALUE_CONSTRAINTS_REQUIRED_VALUE, VALUE_CONSTRAINTS_RECOMMENDED_VALUE, VALUE_CONSTRAINTS_SELECTED_BY_DEFAULT,
    VALUE_CONSTRAINTS_MIN_STRING_LENGTH, VALUE_CONSTRAINTS_MAX_STRING_LENGTH, VALUE_CONSTRAINTS_MIN_NUMBER_VALUE,
    VALUE_CONSTRAINTS_MAX_NUMBER_VALUE, VALUE_CONSTRAINTS_DECIMAL_PLACE, VALUE_CONSTRAINTS_NUMBER_TYPE,
    VALUE_CONSTRAINTS_UNIT_OF_MEASURE, VALUE_CONSTRAINTS_TEMPORAL_TYPE,
    VALUE_CONSTRAINTS_TIMEZONE_ENABLED, VALUE_CONSTRAINTS_TEMPORAL_GRANULARITY,
    VALUE_CONSTRAINTS_FINEST_GRANULARITY, VALUE_CONSTRAINTS_COARSEST_GRANULARITY,
    VALUE_CONSTRAINTS_DURATION_TYPE, VALUE_CONSTRAINTS_BOOLEAN_TYPE, VALUE_CONSTRAINTS_ACTIONS,
    VALUE_CONSTRAINTS_ACTION, VALUE_CONSTRAINTS_ACTION_MOVE, VALUE_CONSTRAINTS_ACTION_DELETE,
    VALUE_CONSTRAINTS_ACTION_TO, VALUE_CONSTRAINTS_OPERATOR, VALUE_CONSTRAINTS_INCLUDE_INACTIVE)
    .collect(Collectors.toUnmodifiableSet());

  // Keys of a standalone value constraint's _valueConstraints. A definition uses the YAML rule keys, so
  // its numeric keys differ from the field's: "unit" and "decimalPlaces" rather than "unitOfMeasure" and
  // "decimalPlace", and "datatype" rather than "numberType". Coded rules are a "values" list of typed
  // entries. These keys are not VALUE_CONSTRAINTS_KEYWORDS, which describe a field.
  public static final String VALUE_CONSTRAINTS_DATATYPE = "datatype";
  public static final String VALUE_CONSTRAINTS_UNIT = "unit";
  public static final String VALUE_CONSTRAINTS_DECIMAL_PLACES = "decimalPlaces";
  public static final String VALUE_CONSTRAINTS_VALUES = "values";
  // Operands subtracted from the union of a coded definition's values. A standalone definition states
  // it beside "values". It replaces the per-source VALUE_CONSTRAINTS_EXCLUSIONS on a definition, which
  // only an inline field's ontology and value-set entries keep.
  public static final String VALUE_CONSTRAINTS_EXCLUDE = "exclude";

  // The operand types of a coded definition's "values" and "exclude". Four are atomic. An intersection
  // lists at least two atomic operands under "of" and never nests another intersection. A reference
  // names one exact published value-constraint revision by its "id" and "version". A bound field's
  // snapshot keeps each reference and adds the referenced revision's rules under "resolved".
  public static final String VALUE_CONSTRAINTS_OPERAND_ONTOLOGY = "ontology";
  public static final String VALUE_CONSTRAINTS_OPERAND_CLASS = "class";
  public static final String VALUE_CONSTRAINTS_OPERAND_BRANCH = "branch";
  public static final String VALUE_CONSTRAINTS_OPERAND_REFERENCE = "reference";
  public static final String VALUE_CONSTRAINTS_OPERAND_INTERSECTION = "intersection";
  public static final String VALUE_CONSTRAINTS_OF = "of";
  public static final String VALUE_CONSTRAINTS_RESOLVED = "resolved";
  public static final Set<String> VALUE_CONSTRAINTS_ATOMIC_OPERAND_TYPES = Stream.of(
    VALUE_CONSTRAINTS_OPERAND_ONTOLOGY, VALUE_CONSTRAINTS_OPERAND_CLASS, VALUE_CONSTRAINTS_OPERAND_BRANCH,
    VALUE_CONSTRAINTS_OPERAND_REFERENCE).collect(Collectors.toUnmodifiableSet());
  public static final Set<String> VALUE_CONSTRAINTS_OPERAND_TYPES = Stream.concat(
    VALUE_CONSTRAINTS_ATOMIC_OPERAND_TYPES.stream(), Stream.of(VALUE_CONSTRAINTS_OPERAND_INTERSECTION))
    .collect(Collectors.toUnmodifiableSet());

  public static final String VALUE_CONSTRAINTS_DATATYPE_STRING = "xsd:string";
  public static final String VALUE_CONSTRAINTS_DATATYPE_IRI = "iri";

  // The flat rule keys a standalone definition may hold, for every supported datatype together.
  public static final Set<String> VALUE_CONSTRAINT_DEFINITION_KEYWORDS = Stream.of(VALUE_CONSTRAINTS_DATATYPE,
    VALUE_CONSTRAINTS_MIN_STRING_LENGTH, VALUE_CONSTRAINTS_MAX_STRING_LENGTH, VALUE_CONSTRAINTS_REGEX,
    VALUE_CONSTRAINTS_MIN_NUMBER_VALUE, VALUE_CONSTRAINTS_MAX_NUMBER_VALUE, VALUE_CONSTRAINTS_DECIMAL_PLACES,
    VALUE_CONSTRAINTS_GRANULARITY, VALUE_CONSTRAINTS_TIMEZONE_ENABLED,
    VALUE_CONSTRAINTS_COARSEST_GRANULARITY, VALUE_CONSTRAINTS_FINEST_GRANULARITY,
    VALUE_CONSTRAINTS_UNIT, VALUE_CONSTRAINTS_VALUES, VALUE_CONSTRAINTS_EXCLUDE, VALUE_CONSTRAINTS_INCLUDE_INACTIVE)
    .collect(Collectors.toUnmodifiableSet());

  public static final String SCHEMA = "schema";
  public static final String BIBO = "bibo";
  public static final String PAV = "pav";
  public static final String OSLC = "oslc";
  public static final String XSD = "xsd";
  public static final String SKOS = "skos";
  public static final String RDFS = "rdfs";

  public static final String PAV_IRI = "http://purl.org/pav/";
  public static final String SCHEMA_IRI = "http://schema.org/";
  public static final String OSLC_IRI = "http://open-services.net/ns/core#";
  public static final String BIBO_IRI = "http://purl.org/ontology/bibo/";
  public static final String XSD_IRI = "http://www.w3.org/2001/XMLSchema#";
  public static final String SKOS_IRI = "http://www.w3.org/2004/02/skos/core#";
  public static final String RDFS_IRI = "http://www.w3.org/2000/01/rdf-schema#";

  public static final LinkedHashMap<String, URI> PARENT_SCHEMA_ARTIFACT_CONTEXT_PREFIX_MAPPINGS = Stream.of(
    Map.entry(XSD, URI.create(XSD_IRI)), Map.entry(PAV, URI.create(PAV_IRI)), Map.entry(BIBO, URI.create(BIBO_IRI)),
    Map.entry(OSLC, URI.create(OSLC_IRI)), Map.entry(SCHEMA, URI.create(SCHEMA_IRI))).collect(
    Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

  public static final LinkedHashMap<String, URI> FIELD_SCHEMA_ARTIFACT_CONTEXT_PREFIX_MAPPINGS = Stream.of(
    Map.entry(XSD, URI.create(XSD_IRI)), Map.entry(PAV, URI.create(PAV_IRI)), Map.entry(BIBO, URI.create(BIBO_IRI)),
    Map.entry(OSLC, URI.create(OSLC_IRI)), Map.entry(SCHEMA, URI.create(SCHEMA_IRI)),
    Map.entry(SKOS, URI.create(SKOS_IRI))).collect(
    Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

  public static final LinkedHashMap<String, URI> STATIC_FIELD_SCHEMA_ARTIFACT_CONTEXT_PREFIX_MAPPINGS = Stream.of(
    Map.entry(SCHEMA, URI.create(SCHEMA_IRI)), Map.entry(PAV, URI.create(PAV_IRI)),
    Map.entry(BIBO, URI.create(BIBO_IRI)), Map.entry(OSLC, URI.create(OSLC_IRI))).collect(
    Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

  public static final LinkedHashMap<String, URI> INSTANCE_ARTIFACT_CONTEXT_PREFIX_MAPPINGS = Stream.of(
    Map.entry(RDFS, URI.create(RDFS_IRI)), Map.entry(XSD, URI.create(XSD_IRI)),
    Map.entry(PAV, URI.create(PAV_IRI)), Map.entry(SCHEMA, URI.create(SCHEMA_IRI)),
    Map.entry(OSLC, URI.create(OSLC_IRI)), Map.entry(SKOS, URI.create(SKOS_IRI))).collect(
    Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

  public static final Set<String> ARTIFACT_CONTEXT_PREFIXES = Stream.of(SCHEMA, OSLC, BIBO, XSD, PAV, SKOS, RDFS)
    .collect(Collectors.toCollection(LinkedHashSet::new));

  public static final Set<String> ARTIFACT_CONTEXT_FIELDS = Stream.of(SCHEMA_ORG_NAME, SCHEMA_ORG_DESCRIPTION,
    SCHEMA_IS_BASED_ON, PAV_DERIVED_FROM, PAV_CREATED_BY, OSLC_MODIFIED_BY, PAV_CREATED_ON, PAV_LAST_UPDATED_ON,
    RDFS_LABEL, SKOS_NOTATION, SKOS_ALTLABEL).collect(Collectors.toCollection(LinkedHashSet::new));

  public static final Set<String> ARTIFACT_CONTEXT_ENTRIES = Stream.concat(ARTIFACT_CONTEXT_PREFIXES.stream(),
    ARTIFACT_CONTEXT_FIELDS.stream()).collect(Collectors.toCollection(LinkedHashSet::new));

  public static final String TEMPLATE_SCHEMA_ARTIFACT_TYPE_IRI = "https://schema.metadatacenter.org/core/Template";
  public static final String ELEMENT_SCHEMA_ARTIFACT_TYPE_IRI = "https://schema.metadatacenter.org/core/TemplateElement";
  public static final String FIELD_SCHEMA_ARTIFACT_TYPE_IRI = "https://schema.metadatacenter.org/core/TemplateField";
  public static final String STATIC_FIELD_SCHEMA_ARTIFACT_TYPE_IRI = "https://schema.metadatacenter.org/core/StaticTemplateField";

  public static final URI TEMPLATE_SCHEMA_ARTIFACT_TYPE_URI = URI.create(
    "https://schema.metadatacenter.org/core/Template");
  public static final URI ELEMENT_SCHEMA_ARTIFACT_TYPE_URI = URI.create(
    "https://schema.metadatacenter.org/core/TemplateElement");
  public static final URI FIELD_SCHEMA_ARTIFACT_TYPE_URI = URI.create(
    "https://schema.metadatacenter.org/core/TemplateField");
  public static final URI STATIC_FIELD_SCHEMA_ARTIFACT_TYPE_URI = URI.create(
    "https://schema.metadatacenter.org/core/StaticTemplateField");

  public static final Set<String> SCHEMA_ARTIFACT_TYPE_IRIS = Stream.of(TEMPLATE_SCHEMA_ARTIFACT_TYPE_IRI,
      ELEMENT_SCHEMA_ARTIFACT_TYPE_IRI, FIELD_SCHEMA_ARTIFACT_TYPE_IRI, STATIC_FIELD_SCHEMA_ARTIFACT_TYPE_IRI)
    .collect(Collectors.toUnmodifiableSet());

  // A standalone value constraint. It is deliberately not one of SCHEMA_ARTIFACT_TYPE_IRIS: those are the
  // types a template or element can contain, and a field refers to a value constraint without containing it.
  public static final String VALUE_CONSTRAINT_SCHEMA_ARTIFACT_TYPE_IRI =
    "https://schema.metadatacenter.org/core/ValueConstraint";
  public static final URI VALUE_CONSTRAINT_SCHEMA_ARTIFACT_TYPE_URI = URI.create(
    VALUE_CONSTRAINT_SCHEMA_ARTIFACT_TYPE_IRI);

  public static final String ANNOTATIONS = "_annotations";
  public static final String DATACITE_DOI_URI = "https://datacite.com/doi";
  public static final String XSD_DURATION = "xsd:duration";
  public static final String XSD_BOOLEAN = "xsd:boolean";
  public static final String XSD_DATE = "xsd:date";
  public static final String XSD_TIME = "xsd:time";
  public static final String XSD_DATETIME = "xsd:dateTime";
}
