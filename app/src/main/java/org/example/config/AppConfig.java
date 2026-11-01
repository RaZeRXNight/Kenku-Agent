package org.example.config;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * AppConfig
 *
 * Utilizes Path Class from java.nio.file
 * Uses FileSystem to resolve file locations.
 */
public class AppConfig extends BaseAppConfig {

  /**
   * Attempts to set a Configuration Value, based on the passed Record Value.
   * 
   * @return Returns a zero if successful, or non-zero if unsuccessful.
   */
  public int setConfigValue(String field, String value) {
    try {
      if (field == null || value == null || field.isBlank() || value.isBlank()) {
        return 1;
      }

      ConfigClass config = getConfig();
      switch (field) {
        case "name" -> config.setName(value);
        case "model" -> config.setModel(value);
        case "version" -> config.setVersion(value);
        case "db_conn" -> config.setDb_conn(value);
        case "providerStreaming" -> {
          if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
            return 1;
          }
          config.setProviderStreaming(Boolean.valueOf(value));
        }
        default -> {
          return 1;
        }
      }

      return writeConfig(config);
    } catch (Exception e) {
      return 1;
    }
  }

  /**
   * @return returns the config value
   */
  public ConfigClass getConfig() throws FileNotFoundException {
    try {
      ConfigClass config = readConfig();
      return config;
    } catch (Exception e) {
      throw new FileNotFoundException("Unable to Load Configuration Settings.");
    }
  }

  /**
   * Deletes the persisted configuration file.
   *
   * @return zero when the file was deleted (or was already absent), otherwise
   *         non-zero
   */
  public int deleteConfig() {
    return super.deleteConfig();
  }

}
