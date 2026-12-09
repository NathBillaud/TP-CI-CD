package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Arrange / Act / Assert, one behaviour per test — the shape the labs extend. */
class VersionTest {

  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");

    assertEquals(1, version.major());
    assertEquals(4, version.minor());
    assertEquals(2, version.patch());
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();

    assertEquals("1.5.0", next.toString());
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0);
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
  }

    @Test
  @DisplayName("un changement majeur remet le mineur et le correctif à zéro")
  void next_major_remet_mineur_et_correctif_a_zero() {
    Version next = Version.parse("1.4.2").nextMajor();

    assertEquals("2.0.0", next.toString());
  }

    @Test
  @DisplayName("la version 0.0.0 est acceptée")
  void parse_accepte_la_version_zero() {
    Version zero = Version.parse("0.0.0");

    assertEquals(0, zero.major());
    assertEquals(0, zero.minor());
    assertEquals(0, zero.patch());
  }

  @Test
  @DisplayName("2.0.0 est plus récent que 1.99.99")
  void compare_le_majeur_l_emporte_sur_le_mineur() {
    assertTrue(Version.parse("2.0.0").compareTo(Version.parse("1.99.99")) > 0);
  }
  
    @Test
  @DisplayName("nextPatch only moves the patch")
  void next_patch_only_moves_the_patch() {
    assertEquals(new Version(1, 4, 3), new Version(1, 4, 2).nextPatch());
  }
}