package org.example.cli.Commands;

import java.util.concurrent.Callable;

import org.example.config.AppConfig;
import org.example.config.ConfigClass;

import com.fasterxml.jackson.databind.ObjectMapper;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "Config", aliases = {
    "config" }, mixinStandardHelpOptions = true, description = "Manage the configuration of this system's installation of Kenku Agent.", subcommands = {
        ConfigurationSetup.class,
        ConfigurationRead.class,
        ConfigurationUpdate.class,
    })
/**
 * ConfigurationCommands
 */
public class ConfigurationCommands implements Callable<Integer> {

  @Override
  public Integer call() throws Exception {
    // Reading the configuration is the default operation for the parent command.
    return ConfigurationCommandSupport.print(new AppConfig());
  }
}

/** Creates (or resets) the configuration file with the default settings. */
@Command(name = "setup", aliases = { "Setup",
    "create" }, mixinStandardHelpOptions = true, description = "Create the configuration file with default settings.")
class ConfigurationSetup implements Callable<Integer> {
  @Override
  public Integer call() throws Exception {
    AppConfig config = new AppConfig();
    int result = config.resetConfig();
    if (result == 0) {
      System.out.println("Configuration created.");
    }
    return result;
  }
}

/** Displays the current configuration. */
@Command(name = "read", aliases = { "Read", "get",
    "Get" }, mixinStandardHelpOptions = true, description = "Read the current configuration.")
class ConfigurationRead implements Callable<Integer> {
  @Override
  public Integer call() throws Exception {
    return ConfigurationCommandSupport.print(new AppConfig());
  }
}

/** Updates one field in the persisted configuration. */
@Command(name = "set", aliases = { "set",
    "Set" }, mixinStandardHelpOptions = true, description = "Update a configuration field.")
class ConfigurationUpdate implements Callable<Integer> {

  @Parameters(index = "0", arity = "0..1", description = "The configuration field to update.")
  private String positionalField;

  @Parameters(index = "1", arity = "0..1", description = "The new value for the field.")
  private String positionalValue;

  @Override
  public Integer call() throws Exception {

    int result = new AppConfig().setConfigValue(positionalField, positionalValue);
    if (result == 0) {
      System.out.println("Configuration updated.");
    } else {
      System.err.println("Unable to update configuration field: " + positionalField);
    }
    return result;
  }
}

/** Shared output logic for configuration commands. */
final class ConfigurationCommandSupport {
  static int print(AppConfig config) {
    try {
      ConfigClass settings = config.getConfig();
      String output = new ObjectMapper()
          .writerWithDefaultPrettyPrinter()
          .writeValueAsString(settings);
      System.out.println(output);
      return 0;
    } catch (Exception exception) {
      System.err.println("Unable to read configuration: " + exception.getMessage());
      return 1;
    }
  }
}
