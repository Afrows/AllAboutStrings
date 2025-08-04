public class StringMethods {

    public static void main(String[] args) {

        String birthDate = "25/11/1982";
        int startingIndex = birthDate.indexOf("1982");
        System.out.println("startingIndex = " + startingIndex);
        System.out.println("Birth year = " + birthDate.substring(startingIndex));
        // substring returns the value from the starting index

        System.out.println("Month = " + birthDate.substring(3, 5));
        // you can override the index to have an endpoint

        String newDate = String.join("/", "25", "11", "1982");
        System.out.println("newDate = " + newDate);
        // connects all the elements to one String

        newDate = "25";
        newDate = newDate.concat("/");
        newDate = newDate.concat("11");
        newDate = newDate.concat("/");
        newDate = newDate.concat("1982");
        System.out.println("newDate = " + newDate);
        // same as join but more tedious

        newDate = "25" + "/" + "11" + "/" + "1982";
        System.out.println("newDate = " + newDate);

        newDate = "25".concat("/").concat("11").concat("/")
                .concat("1982");
        System.out.println("newDate = " + newDate);
        // This is called method chaining

        System.out.println(newDate.replace('/', '-'));
        // replaces the / with a -

        System.out.println(newDate.replace("2", "00"));
        // Can replace a string value with another string

        System.out.println(newDate.replaceFirst("/", "-"));
        // Only replaces the first instance
        System.out.println(newDate.replaceAll("/", "---"));
        // Replaces all occurrences

        System.out.println("ABC\n".repeat(3));
        // repeats the string to an x amount of time
        System.out.println("-".repeat(20));

        System.out.println("ABC\n".repeat(3).indent(8));
        // Indents 8 spaces each line
        System.out.println("-".repeat(20));

        System.out.println("    ABC\n".repeat(3).indent(-2));
        // Can also removes the indent
        System.out.println("-".repeat(20));
    }
}
