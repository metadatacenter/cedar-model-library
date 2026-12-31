package org.metadatacenter.model;

import org.jspecify.annotations.Nullable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Comparator;
import java.util.Objects;

public class ResourceVersion implements Comparable<ResourceVersion> {

  private String value;
  private boolean valid;
  // Set by validate when the value is a valid version, and absent otherwise.
  private @Nullable Integer major;
  private @Nullable Integer minor;
  private @Nullable Integer patch;

  public static ResourceVersion ZERO_ZERO_ONE = ResourceVersion.forValue("0.0.1");

  private ResourceVersion(String value) {
    this.value = value;
    validate();
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @JsonCreator
  public static ResourceVersion forValue(String value) {
    return ResourceVersion.forValueWithValidation(value);
  }

  public void validate() {
    valid = false;
    if (value != null && value.matches("(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)")) {
      String[] split = value.split("\\.");
      if (split.length == 3) {
        major = getInteger(split[0]);
        minor = getInteger(split[1]);
        patch = getInteger(split[2]);
        if (major != null && minor != null && patch != null) {
          if (major > 0 || minor > 0 || patch > 0) {
            valid = true;
          }
        }
      }
    }
  }

  public boolean isValid() {
    return valid;
  }

  /** The major number of a valid version, and null for one that is not valid. */
  public @Nullable Integer getMajor() {
    return valid ? major : null;
  }

  /** The minor number of a valid version, and null for one that is not valid. */
  public @Nullable Integer getMinor() {
    return valid ? minor : null;
  }

  /** The patch number of a valid version, and null for one that is not valid. */
  public @Nullable Integer getPatch() {
    return valid ? patch : null;
  }

  /**
   * The version as a string that sorts as the version does, for an index that orders and ranges over
   * text: each part zero-padded to the ten digits the largest int needs, joined by dots. So
   * {@code 1.10.0} is {@code 0000000001.0000000010.0000000000} and sorts after {@code 1.9.9}, which a
   * plain string comparison of the versions does not do. Null for a version that is not valid.
   */
  public @Nullable String sortableKey() {
    Integer major = this.major;
    Integer minor = this.minor;
    Integer patch = this.patch;
    if (!valid || major == null || minor == null || patch == null) {
      return null;
    }
    return String.format(java.util.Locale.ROOT, "%010d.%010d.%010d", major, minor, patch);
  }

  public static ResourceVersion forValueWithValidation(String value) {
    return new ResourceVersion(value);
  }

  private static @Nullable Integer getInteger(String s) {
    try {
      return Integer.parseInt(s);
    } catch (NumberFormatException e) {
      return null;
    }
  }

  @Override
  public int compareTo(ResourceVersion o) {
    if (o == null) {
      return 1;
    }
    if (this.valid != o.valid) {
      return this.valid ? 1 : -1;
    }
    if (!this.valid) {
      return Comparator.nullsFirst(String::compareTo).compare(this.value, o.value);
    }
    int majorComparison = Integer.compare(part(this.major), part(o.major));
    if (majorComparison != 0) {
      return majorComparison;
    }
    int minorComparison = Integer.compare(part(this.minor), part(o.minor));
    if (minorComparison != 0) {
      return minorComparison;
    }
    return Integer.compare(part(this.patch), part(o.patch));
  }

  /** A part of a valid version, which validate sets for every part. */
  private static int part(@Nullable Integer part) {
    if (part == null) {
      throw new IllegalStateException("A valid version has all three parts");
    }
    return part;
  }

  public boolean isBefore(ResourceVersion o) {
    return this.compareTo(o) < 0;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof ResourceVersion other)) {
      return false;
    }
    return this.valid == other.valid && Objects.equals(this.value, other.value) &&
        Objects.equals(this.major, other.major) && Objects.equals(this.minor, other.minor) &&
        Objects.equals(this.patch, other.patch);
  }

  @Override
  public int hashCode() {
    return Objects.hash(value, valid, major, minor, patch);
  }

  public ResourceVersion nextPatchVersion() {
    Integer major = this.major;
    Integer minor = this.minor;
    Integer patch = this.patch;
    if (!this.isValid() || major == null || minor == null || patch == null) {
      return ResourceVersion.ZERO_ZERO_ONE;
    }

    // Each part of a version is an int, so the largest patch number has no successor. Adding one would
    // wrap to a negative number and hand back a version no reader accepts.
    if (patch == Integer.MAX_VALUE) {
      throw new IllegalStateException("Version " + this.value + " has no next patch version: its patch number"
          + " is the largest a version may hold");
    }
    int nextPatch = patch + 1;
    return ResourceVersion.forValueWithValidation(
        major + "." + minor + "." + nextPatch
    );
  }
}
