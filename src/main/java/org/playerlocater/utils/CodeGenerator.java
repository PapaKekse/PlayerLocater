package org.playerlocater.utils;

import org.bukkit.Bukkit;
import org.playerlocater.Main;

import java.util.Random;

public class CodeGenerator {

   // public static String createCode(int length) {
   //     String code = generate(length);

   //     while (Main.getInstance().groups.contains("Groups." + code)) {
   //         if (Main.getInstance().groups.getInt("groups_created") < 14776336) {
   //             code = generate(length);
   //         } else {
   //                 Bukkit.getLogger().warning("Error: Maximum number of groups reached");
   //             break;
   //         }
   //     }

   //     return code;
   // }

    //generate the Code
    private static String generate(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        // Create a StringBuilder to store the generated code
        StringBuilder code = new StringBuilder();

        // Create a Random object to generate random numbers
        Random random = new Random();

        // Generate the code by randomly selecting characters from the defined set
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            char randomChar = characters.charAt(index);
            code.append(randomChar);
        }
        return code.toString();
    }

}
