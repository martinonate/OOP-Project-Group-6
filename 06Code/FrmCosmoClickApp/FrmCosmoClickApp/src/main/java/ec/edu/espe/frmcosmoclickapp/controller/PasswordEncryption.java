package ec.edu.espe.frmcosmoclickapp.controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class PasswordEncryption {
    
    private PasswordEncryption() {
    }

    public static String encrypt(String password) {
      try {
          MessageDigest digest = MessageDigest.getInstance("SHA-256");
          byte[] bytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
          StringBuilder result = new StringBuilder();
          for (byte b : bytes) {
              result.append(String.format("%02x", b));
          }
          return result.toString();
      } catch (NoSuchAlgorithmException ex) {
          throw new IllegalStateException("SHA-256 no está disponible", ex);
      }
    }
}
