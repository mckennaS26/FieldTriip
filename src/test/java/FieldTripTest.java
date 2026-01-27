import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FieldTripTest {

    // -----------------------
    // TripRoster: addStudent
    // -----------------------
    @Test
    public void addStudent_invalidName_nullOrBlank() {
        TripRoster roster = new TripRoster(2);
        assertEquals("Invalid Name", roster.addStudent(null));
        assertEquals("Invalid Name", roster.addStudent("   "));
        assertEquals(0, roster.getCount());
    }

    @Test
    public void addStudent_duplicateRejected() {
        TripRoster roster = new TripRoster(3);
        assertEquals("Added Alex", roster.addStudent("Alex"));
        assertEquals("Duplicate Student", roster.addStudent("Alex"));
        assertEquals(1, roster.getCount());
    }

    @Test
    public void addStudent_capacityEnforced() {
        TripRoster roster = new TripRoster(1);
        assertEquals("Added A", roster.addStudent("A"));
        assertEquals("Roster Full", roster.addStudent("B"));
        assertEquals(1, roster.getCount());
    }

    // -----------------------
    // TripRoster: find/remove
    // -----------------------
    @Test
    public void findStudent_returnsStudentOrNull() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");
        assertNotNull(roster.findStudent("Brian"));
        assertNull(roster.findStudent("Nope"));
    }

    @Test
    public void removeStudent_notFoundOrSuccess() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");

        assertEquals("Student Not Found", roster.removeStudent("C"));
        assertEquals("Removed B", roster.removeStudent("B"));
        assertEquals(1, roster.getCount());
        assertNull(roster.findStudent("B"));
    }

    // -----------------------
    // TripRoster: applyPayment
    // -----------------------
    @Test
    public void applyPayment_invalidAmountRejected() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", 0)));
        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", -5)));

        assertEquals(0.0, roster.findStudent("Brian").getPaid(), 0.0001);
    }

    @Test
    public void applyPayment_studentNotFound() {
        TripRoster roster = new TripRoster(2);
        assertEquals("Student Not Found", roster.applyPayment(new Payment("Ghost", 5)));
    }

    @Test
    public void applyPayment_accumulatesPaidTotal() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Paid Brian $5.0, total $5.0", roster.applyPayment(new Payment("Brian", 5.0)));
        assertEquals("Paid Brian $2.5, total $7.5", roster.applyPayment(new Payment("Brian", 2.5)));
        assertEquals(7.5, roster.findStudent("Brian").getPaid(), 0.0001);
    }

    @Test
    public void getTotalPaid_sumsAllStudents() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.applyPayment(new Payment("A", 3.0));
        roster.applyPayment(new Payment("B", 7.0));

        assertEquals(10.0, roster.getTotalPaid(), 0.0001);
    }

    // -----------------------
    // TripRoster: allStudentsPaid
    // -----------------------
    @Test
    public void allStudentsPaid_checksEachStudentIndividually() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // A overpays, B and C underpay → should be FALSE
        roster.applyPayment(new Payment("A", 30.0));
        assertFalse(roster.allStudentsPaid(10.0));
    }

    // -----------------------
    // FrontOffice: finalizeTrip
    // -----------------------
    @Test
    public void finalizeTrip_emptyRoster() {
        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        assertEquals("Empty Roster", office.finalizeTrip(trip, roster));
    }

    @Test
    public void finalizeTrip_unpaidBalance_ifAnyStudentUnderpaid_evenIfTotalEnough() {
        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // total paid is 30, but only A paid
        roster.applyPayment(new Payment("A", 30.0));

        assertEquals("Unpaid Balance", office.finalizeTrip(trip, roster));
        assertEquals(3, roster.getCount(), "Roster should NOT clear on failure");
    }

    @Test
    public void finalizeTrip_success_clearsRoster_and_incrementsConfirmationOnlyOnSuccess() {
        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        roster.applyPayment(new Payment("A", 10.0));
        roster.applyPayment(new Payment("B", 10.0));
        roster.applyPayment(new Payment("C", 10.0));

        assertEquals("Confirmation 5001, Yosemite, students 3, required $30.0, collected $30.0",
                office.finalizeTrip(trip, roster));

        assertEquals(0, roster.getCount());

        // prove confirmation increments after success
        roster.addStudent("Z");
        roster.applyPayment(new Payment("Z", 10.0));

        assertEquals("Confirmation 5002, Yosemite, students 1, required $10.0, collected $10.0",
                office.finalizeTrip(trip, roster));
    }
}
