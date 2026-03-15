public class Seat {
    private char row;
    private int column;
    private boolean isBooked;

    public Seat(char row,int column){
        this.row = row;
        this.column = column;
        this.isBooked = false;
    }

    public char getRow(){
        return row;
    }
    public int getColumn(){
        return column;
    }
    public boolean isBooked(){
        return isBooked;
    }

//    public void setRow(char row){
//        this.row=row;
//    }
//    public void setColumn(int column){
//        this.column=column;
//    }
//    public void setIsBooked(boolean isBooked){
//        this.isBooked=isBooked;
//    }


    public boolean bookSeat(){
        if (isBooked != true){
            isBooked=true;
            return true;
        }else{
            return false;
        }
    }

    public boolean cancelBooking(){
        if (isBooked == true){
            isBooked=false;
            return true;
        }else{
            return false;
        }
    }
    // Display seat label like A5
    public String getLabel() {
        return row + String.valueOf(column);
    }

    public String toString() {
        return "[" + getLabel() + (isBooked ? "X" : "O") + "]";
    }

}

