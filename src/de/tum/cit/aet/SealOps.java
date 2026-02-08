package de.tum.cit.aet;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

/**
 * Guidelines for the implementation:
 * - Part 1: You must use Java Streams (java.util.stream).
 * - Part 2: I/O operations are required.
 * - Part 3: Regular expressions (Regex) must be used.
 *
 * The Main class in the repository contains an empty main method,
 * intended for testing your code.
 */
public class SealOps {
    // Task 1: Filter messages by priority and return their content.

    /**
     * Filters messages based on the given priority threshold and returns their content.
     * **What to do:**
     * - Filter messages where priority **>= priorityThreshold**.
     * - Extract and return a list of message contents.
     *
     * @param messages         The list of messages to filter.
     * @param priorityThreshold The minimum priority required for a message to be included.
     * @return A list of message contents that meet the priority criteria.
     */
    public static List<String> filterImportantMessages(List<Message> messages, int priorityThreshold) {
        return messages.stream().filter(m -> m.getPriority() >= priorityThreshold).map(m -> m.getContent()).collect(Collectors.toList());
    }

    // Task 2: Sum the priorities of all messages.

    /**
     * Calculates the total sum of all message priorities.
     *
     * **What to do:**
     * - Extract priorities.
     * - Sum them using reduce.
     * - Return the total priority sum
     *
     * @param messages The list of messages to process.
     * @return The sum of all message priorities.
     */
    public static int sumMessagePriorities(List<Message> messages) {
       return messages.stream().mapToInt(m -> m.getPriority()).reduce(0, Integer::sum);
    }

    // Task 3: Compute total battle strength.

    /**
     * Computes the total battle strength by summing formation strength values.
     *
     * **What to do:**
     * - Extract **formationStrength** values.
     * - Sum them using **DoubleStream**.
     * - Return the total strength.
     *
     * @param formations The list of BattleFormations containing formation strength values.
     * @return The total battle strength as a double.
     */
    public static double calculateTotalStrength(List<BattleFormation> formations) {
        return formations.stream().mapToDouble(f -> f.getFormationStrength()).sum();
    }

    // Task 4: Compute average formation strength.

    /**
     * Computes the average formation strength from a list of units.
     *
     * **What to do:**
     *      * - Extract **formationStrength** values.
     *      * - Compute average using **DoubleStream**.
     *      * - Return the result or 0 if empty.
     *
     * @param formations The list of units containing formation strength values.
     * @return The average formation strength, or 0 if the list is empty.
     */
    public static double averageFormationStrength(List<BattleFormation> formations) {
       return formations.stream().mapToDouble(f -> f.getFormationStrength()).average().orElse(0.0);
    }

    // Task 5: Read a single message from a file.

    /**
     * Reads the first line from a file and parses it into a Message object.
     *
     * What to do:
     * - Read the **first line** from a file.
     * - Each line represents a **message in the format:**
     *   "ID;Sender;Priority;Content"
     * - If the file is empty or the format is incorrect, return null.
     * - Return a new Message if the format is correct.
     *
     * @param filePath The path of the file to read from.
     * @return A Message object if the format is correct, otherwise null.
     */
    public static Message readSingleMessageFromFile(String filePath) throws IOException {
        String line = Files.newBufferedReader(Paths.get(filePath)).readLine();
        if(line == null) {
            return null;
        }
        String[] content = line.split(",");
        if(content.length != 4) {
            return null;
        }
        String id = content[0];
        String sender = content[1];
        String priority = content[2];
        String string = content[3];
        return new Message(Long.parseLong(id), sender, Integer.parseInt(priority), string);
    }

    // Task 6: Write a single message to a file.

    /**
     * Writes a single message to a file in the format: "ID;Sender;Priority;Content".
     *
     * What to do:
     * - Write **one message** to the file in the format:
     *   "ID;Sender;Priority;Content"
     * - Overwrites any existing content in the file.
     *
     * @param message  The message to write.
     * @param filePath The path of the file where the message will be written.
     */
    public static void writeSingleMessageToFile(Message message, String filePath) throws IOException {
        //build line
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(message.getId()));
        sb.append(";");
        sb.append(message.getSender());
        sb.append(";");
        sb.append(String.valueOf(message.getPriority()));
        sb.append(",");
        sb.append(message.getContent());
        String line = sb.toString();

        

        FileWriter fileWriter = new FileWriter(filePath);
        fileWriter.write(line);
        fileWriter.close();
    }

    // Task 7: Validate a battle formation format using a regular expression.

    /**
     * Validates whether a battle formation string follows the expected format:
     * "Formation-<numberOfUnits>-<strength>".
     * Note: We are covering a whole line with a single regex.
     *
     * The validation rules are:
     * - The prefix must be "Formation-"
     * - numberOfUnits must be a positive integer.
     * - strength must be a decimal number (e.g., 10.5, 20.0).
     *
     * Example valid formations:
     * - "Formation-50-12.5"
     * - "Formation-7-99.0"
     *
     * Example invalid formations:
     * - "Formation--12.5" (Missing units)
     * - "Formation-20-" (Missing strength)
     * - "Army-10-20.0" (Wrong prefix)
     *
     * @param formation The battle formation string to validate.
     * @return true if the formation matches the expected format, otherwise false.
     */
    public static boolean validateSingleFormation(String formation) {
        // TODO: Fill in a correct regex and check for a valid Formation
        Pattern pattern = Pattern.compile("^Formation-/d-/d{2}./d{1}$");
        Matcher matcher = pattern.matcher(formation);
        return matcher.matches();
    }

    // Task 8: Validate a message format using a regular expression.

    /**
     * Validates whether a message follows the expected format: "Code-<priority>-<message>".
     * Note: We are covering a whole line with a single regex.
     *
     * The validation rules are:
     * - The prefix must be "Code-"
     * - priority must be a number between 1 and 9999.
     * - message must contain only letters (A-Z, a-z).
     *
     * Example valid messages:
     * - "Code-42-Victory"
     * - "Code-7-Alert"
     *
     * Example invalid messages:
     * - "Code--Victory" (Missing priority)
     * - "Code-99999-Win" (Priority out of range)
     * - "Message-42-Victory" (Wrong prefix)
     *
     * @param message The message string to validate.
     * @return true if the message matches the expected format, otherwise false.
     */
    public static boolean validateSingleMessage(String message) {
        // TODO: Fill in a correct regex and check for a valid Message
        Pattern pattern = Pattern.compile("^Code-[1-9999]-[A-Z, a - z]$");
        Matcher matcher = pattern.matcher(message);
        return matcher.matches();
    }
}