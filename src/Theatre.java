import java.io.*;

public class Theatre {
    private Seat[][] theatreChairs;      //We are declaring a 2D array called theatreChairs that stores objects of the Seat class. //type seat so basially roe+col

    public Seat getSeatByIndex(int row, int col) {  //this method is a seat type so aceprs rows+cols
        return theatreChairs[row][col];   //theatreheairs variable acceprs 2D rows+cols
    }

    // Constructor: initialize all seats (10x10 by default)
    public Theatre(int rows, int cols) {
        theatreChairs = new Seat[rows][cols]; //just telling like there are this no of rows and cols in the theatre like the no of seats total
        //object creation


        for (int i = 0; i < rows; i++) {
            char rowLetter = (char) ('A' + i); // A, B, C...
            for (int j = 0; j < cols; j++) {
                theatreChairs[i][j] = new Seat(rowLetter, j + 1);
            }
        }
        loadSeats();
    } //a1 all seats

    public int getBookedCount() {
        int count = 0;
        for (Seat[] row : theatreChairs)
            for (Seat s : row)
                if (s.isBooked()) count++;
        return count;
    }

    public int getAvailableCount() {
        int total = theatreChairs.length * theatreChairs[0].length;
        return total - getBookedCount();
    }


    // View seating layout
    public void viewSeatingLayout() {
        int bookedCount = 0;
        int availableCount = 0;

        System.out.println("\n🎭 SEATING LAYOUT 🎭");
        for (Seat[] row : theatreChairs) {   //int row from seats array )for every riw in the seats array) Seat[] row = { A1, A2, A3 };
            for (Seat seat : row) {  // Seat seat=A1 from th Seat class
                System.out.print(seat + " ");
                if (seat.isBooked()) bookedCount++;
                else availableCount++;
            }
            System.out.println();
        }

        System.out.println("\nSummary:");
        System.out.println("✅ Seats booked: " + bookedCount);
        System.out.println("🟢 Seats available: " + availableCount);
    }

    // Book a seat by label (e.g. "A5")
    public void bookSeat(String label) {
        Seat seat = findSeat(label);
        if (seat == null) {
            System.out.println("❌ Invalid seat: " + label);
            return;
        }
        if (seat.bookSeat()) {
            System.out.println("✅ Seat " + label + " booked successfully!");
            saveSeats();
        } else {
            System.out.println("❌ Seat already booked!");
        }
    }

    // Cancel a seat by label
    public void cancelBooking(String label) {
        Seat seat = findSeat(label);
        if (seat == null) {
            System.out.println("❌ Invalid seat: " + label);
            return;
        }
        if (seat.cancelBooking()) {
            System.out.println("✅ Seat " + label + " cancelled successfully!");
            saveSeats();
        } else {
            System.out.println("❌ Seat was not booked.");
        }
    }

    // Helper: find seat by label
    private Seat findSeat(String label) {
        try {
            char rowChar = label.charAt(0);  // e.g. 'A'
            int col = Integer.parseInt(label.substring(1)); // e.g. "5" → 5
            int rowIndex = rowChar - 'A';
            int colIndex = col - 1;

            if (rowIndex >= 0 && rowIndex < theatreChairs.length &&
                    colIndex >= 0 && colIndex <theatreChairs[rowIndex].length) {
                return theatreChairs[rowIndex][colIndex];
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }

    private void saveSeats() {
        try (FileWriter writer = new FileWriter("seats.txt")) {
            for (Seat[] row : theatreChairs) {
                for (Seat seat : row) {
                    writer.write(seat.getRow() + "," + seat.getColumn() + "," + seat.isBooked() + "\n");
                }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving seats: " + e.getMessage());
        }
    }

    private void loadSeats() {
        // Step 1: Open the file
        File file = new File("seats.txt");

        // If the file doesn't exist (first time running), just stop here
        if (!file.exists()) {
            return;
        }

        try {
            // Step 2: Read the file line by line
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) { //until no line read
                // Example line: A,1,true

                // Step 3: Break the line into parts
                String[] parts = line.split(",");
                char rowLetter = parts[0].charAt(0);      // 'A'
                int columnNumber = Integer.parseInt(parts[1]); // 1
                boolean isBooked = Boolean.parseBoolean(parts[2]); // true/false

                // Step 4: Find the correct seat in the 2D array
                int rowIndex = rowLetter - 'A'; // A → 0, B → 1, etc. //converts the rows char into index
                int colIndex = columnNumber - 1;
                Seat seat = theatreChairs[rowIndex][colIndex];

                // Step 5: If booked = true, mark the seat as booked
                if (isBooked) {
                    seat.bookSeat();  //Call the bookSeat() method on this specific seat object
                }
            }

            // Step 6: Close the reader
            reader.close();

        } catch (IOException e) {
            System.out.println("⚠️ Could not load seats: " + e.getMessage());
        }
    }

}


