
package com.hannakypet.autenticacion;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AuthService {

    private static final int ITERACIONES = 210000;
    private static final int LONGITUD_SALT = 32;
    private static final int LONGITUD_HASH = 256;

    private static final SecureRandom RANDOM = new SecureRandom();

    public record Credencial(String hash, String salt, int iteraciones) {}

    // Genera un salt aleatorio y deriva el hash de la contraseña.
    public static Credencial generarHash(String contrasena) {
        byte[] salt = new byte[LONGITUD_SALT];
        RANDOM.nextBytes(salt);

        String saltHex = HexFormat.of().formatHex(salt);
        String hash = derivarHash(contrasena, salt, ITERACIONES);

        return new Credencial(hash, saltHex, ITERACIONES);
    }

    // Comprueba una contraseña utilizando los datos almacenados.
    public static boolean verificarContrasena(
            String contrasena,
            String hashAlmacenado,
            String saltAlmacenado,
            int iteraciones) {

        try {
            byte[] salt = HexFormat.of().parseHex(saltAlmacenado);

            String hashCalculado =
                    derivarHash(contrasena, salt, iteraciones);

            return MessageDigest.isEqual(
                    HexFormat.of().parseHex(hashAlmacenado),
                    HexFormat.of().parseHex(hashCalculado)
            );

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private static String derivarHash(
            String contrasena,
            byte[] salt,
            int iteraciones) {

        PBEKeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                iteraciones,
                LONGITUD_HASH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No fue posible procesar la contraseña.", e
            );
        } finally {
            spec.clearPassword();
        }
    }
}
