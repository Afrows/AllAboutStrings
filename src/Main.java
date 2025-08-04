public class Main {

    public static void main(String[] args) {

        printInformation("Hello World");
        printInformation("");
        printInformation("\t  \n");

        String helloWorld = "Hello World";
        System.out.printf("index of r = %d %n", helloWorld.indexOf('r'));
        System.out.printf("index of r = %d %n", helloWorld.indexOf("World"));
        // indexOf gives me the position of the letter or word
        // Note that the index starts from 0

        System.out.printf("index of l = %d %n", helloWorld.indexOf('l'));
        System.out.printf("index of l = %d %n", helloWorld.lastIndexOf('l'));
        // If there is multiple of the same letter
        // You can use lastIndexOf to get the position of the last time the letter was used

        System.out.printf("index of l = %d %n", helloWorld.indexOf('l',
                3));
        System.out.printf("index of l = %d %n", helloWorld.lastIndexOf('l',
                8));
        // You can also find the position of the letter after a certain index

        String helloWorldLower = helloWorld.toLowerCase();

        if (helloWorld.equals(helloWorldLower)) {
            System.out.println("Value matches exactly");
        }
        // equals is to see if two strings matches exactly

        if (helloWorld.equalsIgnoreCase(helloWorldLower)) {
            System.out.println("Value match ignoring case");
        }
        // equalsIgnoreCase is the same as equals
        // but it ignores any differences with cases

        if (helloWorld.startsWith("Hello")) {
            System.out.println("String starts with Hello");
        }
        // Checks if the strings starts with parameter

        if (helloWorld.endsWith("World")) {
            System.out.println("String ends with World");
        }
        // Checks if the strings ends with the parameter

        if (helloWorld.contains("World")) {
            System.out.println("String contains World");
        }
        // Checks if the String contains the word in the parameter

        if (helloWorld.contentEquals("Hello World")) {
            System.out.println("Value matches exactly");
        }
        // Checks if the string has the exact same sequence of characters
    }

    public static void printInformation(String string) {

        int length = string.length();
        System.out.printf("Length = %d %n", length);
        // Number of index

        if (string.isEmpty()) {
            System.out.println("String is Empty");
            return;
        }
        // Returns empty if there is only white space

        if (string.isBlank()) {
            System.out.println("String is Blank");
        }
        // Returns blank if there is just indents and whitespace

        System.out.printf("first char = %c %n", string.charAt(0));
        // Prints the first char in the String
        // Changing the number changes the position

        System.out.printf("Last char = %c %n", string.charAt(length - 1));
        // The Last char is always the length minus 1
    }
}