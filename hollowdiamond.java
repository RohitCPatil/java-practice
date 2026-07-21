public class hollowdiamond {
    public static void main(String[] args) {

        int n = 5;

        // Upper Half
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print first star
            System.out.print("*");

            // Print second star (except first row)
            if (i > 1) {

                // Print inner spaces
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Half
        for (int i = n - 1; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print first star
            System.out.print("*");

            // Print second star (except first row)
            if (i > 1) {

                // Print inner spaces
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }
}