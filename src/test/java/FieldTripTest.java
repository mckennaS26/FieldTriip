import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FieldTripTest {

    // -----------------------
    // Student
    // -----------------------
    @Test
    public void student_constructor_setsName_andStartsPaidAtZero() {
        Student s = new Student("Brian");
        assertEquals("Brian", s.getName());
        assertEquals(0.0, s.getPaid(), 0.0001);
    }

    @Test
    public void student_addPayment_accumulates() {
        Student s = new Student("A");
        s.addPayment(5.0);
        s.addPayment(2.5);
        assertEquals(7.5, s.getPaid(), 0.0001);
    }

    // -----------------------
    // Trip
    // -----------------------
    @Test
    public void trip_constructor_and_getters_work() {
        Trip trip = new Trip("Yosemite", 10.0, 12);
        assertEquals("Yosemite", trip.getDestination());
        assertEquals(10.0, trip.getCostPerStudent(), 0.0001);
        assertEquals(12, trip.getCapacity());
    }

    // -----------------------
    // Payment
    // -----------------------
    @Test
    public void payment_constructor_and_getters_work() {
        Payment p = new Payment("Alex", 7.5);
        assertEquals("Alex", p.getStudentName());
        assertEquals(7.5, p.getAmount(), 0.0001);
    }

    // -----------------------
    // TripRoster: constructor / getCount
    // -----------------------
    @Test
    public void tripRoster_startsEmpty() {
        TripRoster roster = new TripRoster(3);
        assertEquals(0, roster.getCount());
        assertEquals(0.0, roster.getTotalPaid(), 0.0001);
        assertNull(roster.findStudent("Nobody"));
    }

    // -----------------------
    // TripRoster: addStudent
    // -----------------------
    @Test
    public void addStudent_invalidName_null_blank_or_spaces() {
        TripRoster roster = new TripRoster(3);

        assertEquals("Invalid Name", roster.addStudent(null));
        assertEquals("Invalid Name", roster.addStudent(""));
        assertEquals("Invalid Name", roster.addStudent("   "));
        assertEquals(0, roster.getCount());
    }

    @Test
    public void addStudent_success_addsStudent_and_findStudentReturnsNonNull() {
        TripRoster roster = new TripRoster(3);

        assertEquals("Added Alex", roster.addStudent("Alex"));
        assertEquals(1, roster.getCount());
        assertNotNull(roster.findStudent("Alex"));
        assertEquals("Alex", roster.findStudent("Alex").getName());
        assertEquals(0.0, roster.findStudent("Alex").getPaid(), 0.0001);
    }

    @Test
    public void addStudent_duplicateRejected_doesNotChangeCount() {
        TripRoster roster = new TripRoster(3);

        assertEquals("Added Alex", roster.addStudent("Alex"));
        assertEquals("Duplicate Student", roster.addStudent("Alex"));
        assertEquals(1, roster.getCount());
    }

    @Test
    public void addStudent_capacityEnforced_doesNotAddBeyondCapacity() {
        TripRoster roster = new TripRoster(1);

        assertEquals("Added A", roster.addStudent("A"));
        assertEquals("Roster Full", roster.addStudent("B"));

        assertEquals(1, roster.getCount());
        assertNotNull(roster.findStudent("A"));
        assertNull(roster.findStudent("B"));
    }

    // -----------------------
    // TripRoster: findStudent
    // -----------------------
    @Test
    public void findStudent_returnsNull_whenNotFound() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        assertNull(roster.findStudent("B"));
    }

    @Test
    public void findStudent_withNullName_returnsNull() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        assertNull(roster.findStudent(null));
    }

    // -----------------------
    // TripRoster: removeStudent
    // -----------------------
    @Test
    public void removeStudent_notFound_whenEmptyRoster() {
        TripRoster roster = new TripRoster(2);
        assertEquals("Student Not Found", roster.removeStudent("A"));
        assertEquals(0, roster.getCount());
    }

    @Test
    public void removeStudent_removesFirst_middle_last_safely() {
        TripRoster roster = new TripRoster(5);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // remove first
        assertEquals("Removed A", roster.removeStudent("A"));
        assertEquals(2, roster.getCount());
        assertNull(roster.findStudent("A"));
        assertNotNull(roster.findStudent("B"));
        assertNotNull(roster.findStudent("C"));

        // remove middle (now B is first, C is last)
        assertEquals("Removed B", roster.removeStudent("B"));
        assertEquals(1, roster.getCount());
        assertNull(roster.findStudent("B"));
        assertNotNull(roster.findStudent("C"));

        // remove last remaining
        assertEquals("Removed C", roster.removeStudent("C"));
        assertEquals(0, roster.getCount());
        assertNull(roster.findStudent("C"));
    }

    @Test
    public void removeStudent_notFound_doesNotChangeRoster() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");

        assertEquals("Student Not Found", roster.removeStudent("C"));
        assertEquals(2, roster.getCount());
        assertNotNull(roster.findStudent("A"));
        assertNotNull(roster.findStudent("B"));
    }

    // -----------------------
    // TripRoster: applyPayment / totals
    // -----------------------
    @Test
    public void applyPayment_invalidAmountRejected_andDoesNotChangeTotals() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", 0)));
        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", -5)));

        assertEquals(0.0, roster.findStudent("Brian").getPaid(), 0.0001);
        assertEquals(0.0, roster.getTotalPaid(), 0.0001);
    }

    @Test
    public void applyPayment_studentNotFound_doesNotChangeExistingStudents() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.applyPayment(new Payment("A", 5.0));

        double beforeTotal = roster.getTotalPaid();

        assertEquals("Student Not Found", roster.applyPayment(new Payment("Ghost", 5.0)));

        assertEquals(beforeTotal, roster.getTotalPaid(), 0.0001);
        assertEquals(5.0, roster.findStudent("A").getPaid(), 0.0001);
    }

    @Test
    public void applyPayment_success_updatesStudent_andReturnsExactMessage() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Paid Brian $5.0, total $5.0", roster.applyPayment(new Payment("Brian", 5.0)));
        assertEquals("Paid Brian $2.5, total $7.5", roster.applyPayment(new Payment("Brian", 2.5)));

        assertEquals(7.5, roster.findStudent("Brian").getPaid(), 0.0001);
        assertEquals(7.5, roster.getTotalPaid(), 0.0001);
    }

    @Test
    public void getTotalPaid_sumsAcrossAllStudents() {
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
    public void allStudentsPaid_false_ifAnyStudentUnderpaid_evenIfTotalIsEnough() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // Total paid will be 30, but only A paid; B and C are 0
        roster.applyPayment(new Payment("A", 30.0));

        assertFalse(roster.allStudentsPaid(10.0));
    }

    @Test
    public void allStudentsPaid_true_whenEachStudentPaidAtLeastCost_boundaryEquals() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 10.0));
        roster.applyPayment(new Payment("B", 10.0));

        assertTrue(roster.allStudentsPaid(10.0));
    }

    @Test
    public void allStudentsPaid_true_whenOverpaidIsAllowed() {
        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 12.0));
        roster.applyPayment(new Payment("B", 10.0));

        assertTrue(roster.allStudentsPaid(10.0));
    }

    // -----------------------
    // TripRoster: clear
    // -----------------------
    @Test
    public void clear_emptiesRoster_andResetsTotalPaid() {
        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.applyPayment(new Payment("A", 5.0));

        assertEquals(2, roster.getCount());
        assertEquals(5.0, roster.getTotalPaid(), 0.0001);

        roster.clear();

        assertEquals(0, roster.getCount());
        assertEquals(0.0, roster.getTotalPaid(), 0.0001);
        assertNull(roster.findStudent("A"));
        assertNull(roster.findStudent("B"));
    }

    // -----------------------
    // FrontOffice: finalizeTrip
    // -----------------------
    @Test
    public void finalizeTrip_emptyRoster_doesNotIncrementConfirmation() {
        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        assertEquals("Empty Roster", office.finalizeTrip(trip, roster));

        // Now make it succeed; should still be 5001
        roster.addStudent("A");
        roster.applyPayment(new Payment("A", 10.0));

        assertEquals("Confirmation 5001, Yosemite, students 1, required $10.0, collected $10.0",
                office.finalizeTrip(trip, roster));
    }

    @Test
    public void finalizeTrip_unpaidBalance_doesNotClearRoster_andDoesNotIncrementConfirmation() {
        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 10.0)); // B unpaid

        assertEquals("Unpaid Balance", office.finalizeTrip(trip, roster));
        assertEquals(2, roster.getCount(), "Roster should NOT clear on failure");

        // Pay B and succeed; should still be 5001
        roster.applyPayment(new Payment("B", 10.0));

        assertEquals("Confirmation 5001, Yosemite, students 2, required $20.0, collected $20.0",
                office.finalizeTrip(trip, roster));
    }

    @Test
    public void finalizeTrip_success_clearsRoster_andIncrementsConfirmation() {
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

        assertEquals(0, roster.getCount(), "Roster should clear on success");

        // Next successful finalize should be 5002
        roster.addStudent("Z");
        roster.applyPayment(new Payment("Z", 10.0));

        assertEquals("Confirmation 5002, Yosemite, students 1, required $10.0, collected $10.0",
                office.finalizeTrip(trip, roster));
    }

    @Test
    public void finalizeTrip_formatsRequiredAndCollectedWithNonIntegerCost() {
        Trip trip = new Trip("Science Museum", 12.5, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 12.5));
        roster.applyPayment(new Payment("B", 15.0)); // overpay allowed, still "paid enough"

        // required = 25.0, collected = 27.5
        assertEquals("Confirmation 5001, Science Museum, students 2, required $25.0, collected $27.5",
                office.finalizeTrip(trip, roster));
    }
}
