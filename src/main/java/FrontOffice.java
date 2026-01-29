public class FrontOffice {

    // Instance variables
    private int nextConfirmationNumber;

    public FrontOffice() {
        // TODO
        nextConfirmationNumber = 5001;
    }

    public String finalizeTrip(Trip trip, TripRoster roster) {
        // TODO
        double requiredTotal;
        double collected;
        if(roster.getCount() == 0){
            return "Empty Roster";
        }else if(roster.allStudentsPaid(trip.getCostPerStudent()) == false){
            return "Unpaid Balance";
        }else{
            requiredTotal = trip.getCostPerStudent() * roster.getCount();
            collected = roster.getTotalPaid();
            String returnString = "Confirmation " + nextConfirmationNumber + ", " + trip.getDestination() + ", students " + roster.getCount() + ", required $" + requiredTotal + ", collected $" + collected;
            roster.clear();
            nextConfirmationNumber ++;
            return returnString;
        }
    }
}
