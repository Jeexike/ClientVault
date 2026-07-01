package model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Client Tests")
class ClientTest {

    @Test
    @DisplayName("Validate Params")
    void testTrueParams() {

        assertThat(Client.isValidName("Розанов Дмитрий")).isFalse();
        assertThat(Client.isValidName("--~3")).isTrue();
        assertThat(Client.isValidSex("м")).isFalse();
        assertThat(Client.isValidSex("ж")).isFalse();
        assertThat(Client.isValidSex("д")).isTrue();
        assertThat(Client.isValidAge(19)).isFalse();
        assertThat(Client.isValidAge(-19)).isTrue();
        assertThat(Client.isValidAge(200)).isTrue();
        assertThat(Client.isValidAov(2500)).isFalse();
        assertThat(Client.isValidAov(-200)).isTrue();
    }
}
