import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FieldTripTest {

    // ------------------------------------------------------------
    // Student
    // ------------------------------------------------------------

    @Test
    public void student_constructor_setsName_andStartsPaidAtZero() {
        System.out.println("\n=== Student: constructor + getters ===");

        Student s = new Student("Brian");

        assertEquals("Brian", s.getName(),
                "Student constructor should store the name, and getName() should return it.");

        assertEquals(0.0, s.getPaid(), 0.0001,
                "Student paid should start at 0.0.");
    }

    @Test
    public void student_addPayment_accumulates() {
        System.out.println("\n=== Student: addPayment ===");

        Student s = new Student("A");
        s.addPayment(5.0);
        s.addPayment(2.5);

        assertEquals(7.5, s.getPaid(), 0.0001,
                "addPayment should increase the running total (5.0 + 2.5 = 7.5).");
    }

    // ------------------------------------------------------------
    // Trip
    // ------------------------------------------------------------

    @Test
    public void trip_constructor_and_getters_work() {
        System.out.println("\n=== Trip: constructor + getters ===");

        Trip trip = new Trip("Yosemite", 10.0, 12);

        assertEquals("Yosemite", trip.getDestination(),
                "Trip destination should match the constructor parameter.");
        assertEquals(10.0, trip.getCostPerStudent(), 0.0001,
                "Trip costPerStudent should match the constructor parameter.");
        assertEquals(12, trip.getCapacity(),
                "Trip capacity should match the constructor parameter.");
    }

    // ------------------------------------------------------------
    // Payment
    // ------------------------------------------------------------

    @Test
    public void payment_constructor_and_getters_work() {
        System.out.println("\n=== Payment: constructor + getters ===");

        Payment p = new Payment("Alex", 7.5);

        assertEquals("Alex", p.getStudentName(),
                "Payment studentName should match the constructor parameter.");
        assertEquals(7.5, p.getAmount(), 0.0001,
                "Payment amount should match the constructor parameter.");
    }

    // ------------------------------------------------------------
    // TripRoster: constructor / getCount / getTotalPaid basics
    // ------------------------------------------------------------

    @Test
    public void tripRoster_startsEmpty() {
        System.out.println("\n=== TripRoster: starts empty ===");

        TripRoster roster = new TripRoster(3);

        assertEquals(0, roster.getCount(),
                "A new TripRoster should start with count = 0.");

        assertEquals(0.0, roster.getTotalPaid(), 0.0001,
                "A new TripRoster should have total paid = 0.0.");

        assertNull(roster.findStudent("Nobody"),
                "findStudent should return null if the student is not in the roster.");
    }

    // ------------------------------------------------------------
    // TripRoster: addStudent
    // ------------------------------------------------------------

    @Test
    public void addStudent_invalidName_null_blank_or_spaces() {
        System.out.println("\n=== TripRoster.addStudent: invalid names ===");

        TripRoster roster = new TripRoster(3);

        assertEquals("Invalid Name", roster.addStudent(null),
                "addStudent should return \"Invalid Name\" when name is null.");

        assertEquals("Invalid Name", roster.addStudent(""),
                "addStudent should return \"Invalid Name\" when name is blank (\"\").");

        assertEquals("Invalid Name", roster.addStudent("   "),
                "addStudent should return \"Invalid Name\" when name is only spaces (after trim).");

        assertEquals(0, roster.getCount(),
                "Roster count should not change when addStudent fails.");
    }

    @Test
    public void addStudent_success_addsStudent_and_findStudentReturnsNonNull() {
        System.out.println("\n=== TripRoster.addStudent: success ===");

        TripRoster roster = new TripRoster(3);

        assertEquals("Added Alex", roster.addStudent("Alex"),
                "Successful addStudent should return \"Added <name>\".");

        assertEquals(1, roster.getCount(),
                "Roster count should increase after a successful addStudent.");

        Student s = roster.findStudent("Alex");
        assertNotNull(s,
                "findStudent should return a Student object after the student has been added.");

        assertEquals("Alex", s.getName(),
                "The stored Student should have the correct name.");

        assertEquals(0.0, s.getPaid(), 0.0001,
                "New students should start with paid = 0.0.");
    }

    @Test
    public void addStudent_duplicateRejected_doesNotChangeCount() {
        System.out.println("\n=== TripRoster.addStudent: duplicates ===");

        TripRoster roster = new TripRoster(3);

        assertEquals("Added Alex", roster.addStudent("Alex"),
                "First add of a name should succeed.");

        assertEquals("Duplicate Student", roster.addStudent("Alex"),
                "Adding a student with the same name should return \"Duplicate Student\".");

        assertEquals(1, roster.getCount(),
                "Roster count should not increase when addStudent rejects a duplicate.");
    }

    @Test
    public void addStudent_capacityEnforced_doesNotAddBeyondCapacity() {
        System.out.println("\n=== TripRoster.addStudent: capacity ===");

        TripRoster roster = new TripRoster(1);

        assertEquals("Added A", roster.addStudent("A"),
                "First student should be added successfully when there is room.");

        assertEquals("Roster Full", roster.addStudent("B"),
                "When roster is at capacity, addStudent should return \"Roster Full\".");

        assertEquals(1, roster.getCount(),
                "Roster count should not increase when addStudent fails due to capacity.");

        assertNotNull(roster.findStudent("A"),
                "Existing student should still be present after a failed add.");

        assertNull(roster.findStudent("B"),
                "Rejected student should not appear in the roster.");
    }

    // ------------------------------------------------------------
    // TripRoster: findStudent
    // ------------------------------------------------------------

    @Test
    public void findStudent_returnsNull_whenNotFound() {
        System.out.println("\n=== TripRoster.findStudent: not found ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");

        assertNull(roster.findStudent("B"),
                "findStudent should return null when the name is not in the roster.");
    }

    @Test
    public void findStudent_withNullName_returnsNull() {
        System.out.println("\n=== TripRoster.findStudent: null input ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");

        assertNull(roster.findStudent(null),
                "findStudent should return null when the input name is null.");
    }

    // ------------------------------------------------------------
    // TripRoster: removeStudent
    // ------------------------------------------------------------

    @Test
    public void removeStudent_notFound_whenEmptyRoster() {
        System.out.println("\n=== TripRoster.removeStudent: empty roster ===");

        TripRoster roster = new TripRoster(2);

        assertEquals("Student Not Found", roster.removeStudent("A"),
                "Removing from an empty roster should return \"Student Not Found\".");

        assertEquals(0, roster.getCount(),
                "Roster count should remain 0 after a failed removal.");
    }

    @Test
    public void removeStudent_removesFirst_middle_last_safely() {
        System.out.println("\n=== TripRoster.removeStudent: remove first/middle/last ===");

        TripRoster roster = new TripRoster(5);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // remove first
        assertEquals("Removed A", roster.removeStudent("A"),
                "Removing an existing student should return \"Removed <name>\".");

        assertEquals(2, roster.getCount(),
                "Roster count should decrease after a successful removal.");

        assertNull(roster.findStudent("A"),
                "Removed student should no longer be found.");

        assertNotNull(roster.findStudent("B"),
                "Other students should remain after a removal.");

        assertNotNull(roster.findStudent("C"),
                "Other students should remain after a removal.");

        // remove middle (now B then C)
        assertEquals("Removed B", roster.removeStudent("B"),
                "Should be able to remove another existing student after list shifts.");

        assertEquals(1, roster.getCount(),
                "Roster count should decrease again after removal.");

        assertNull(roster.findStudent("B"),
                "Removed student should no longer be found.");

        assertNotNull(roster.findStudent("C"),
                "Remaining student should still be present.");

        // remove last remaining
        assertEquals("Removed C", roster.removeStudent("C"),
                "Should be able to remove the last student in the roster.");

        assertEquals(0, roster.getCount(),
                "Roster count should be 0 after removing all students.");

        assertNull(roster.findStudent("C"),
                "Removed student should no longer be found.");
    }

    @Test
    public void removeStudent_notFound_doesNotChangeRoster() {
        System.out.println("\n=== TripRoster.removeStudent: not found does not change roster ===");

        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");

        assertEquals("Student Not Found", roster.removeStudent("C"),
                "Removing a student that isn't present should return \"Student Not Found\".");

        assertEquals(2, roster.getCount(),
                "Roster count should not change when removal fails.");

        assertNotNull(roster.findStudent("A"),
                "Existing students should remain after a failed removal.");

        assertNotNull(roster.findStudent("B"),
                "Existing students should remain after a failed removal.");
    }

    // ------------------------------------------------------------
    // TripRoster: applyPayment / totals
    // ------------------------------------------------------------

    @Test
    public void applyPayment_invalidAmountRejected_andDoesNotChangeTotals() {
        System.out.println("\n=== TripRoster.applyPayment: invalid amount ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", 0)),
                "Payment amount 0 should be rejected with \"Invalid Payment\".");

        assertEquals("Invalid Payment", roster.applyPayment(new Payment("Brian", -5)),
                "Negative payment amounts should be rejected with \"Invalid Payment\".");

        assertEquals(0.0, roster.findStudent("Brian").getPaid(), 0.0001,
                "Invalid payments should not change the student's paid total.");

        assertEquals(0.0, roster.getTotalPaid(), 0.0001,
                "Invalid payments should not change roster total paid.");
    }

    @Test
    public void applyPayment_studentNotFound_doesNotChangeExistingStudents() {
        System.out.println("\n=== TripRoster.applyPayment: student not found ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.applyPayment(new Payment("A", 5.0));

        double beforeTotal = roster.getTotalPaid();

        assertEquals("Student Not Found", roster.applyPayment(new Payment("Ghost", 5.0)),
                "Payments for names not in the roster should return \"Student Not Found\".");

        assertEquals(beforeTotal, roster.getTotalPaid(), 0.0001,
                "A \"Student Not Found\" payment should not change total paid.");

        assertEquals(5.0, roster.findStudent("A").getPaid(), 0.0001,
                "A \"Student Not Found\" payment should not affect other students.");
    }

    @Test
    public void applyPayment_success_updatesStudent_andReturnsExactMessage() {
        System.out.println("\n=== TripRoster.applyPayment: success ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("Brian");

        assertEquals("Paid Brian $5.0, total $5.0", roster.applyPayment(new Payment("Brian", 5.0)),
                "Successful payment should return the exact required message.");

        assertEquals("Paid Brian $2.5, total $7.5", roster.applyPayment(new Payment("Brian", 2.5)),
                "Second payment should accumulate and return exact required message.");

        assertEquals(7.5, roster.findStudent("Brian").getPaid(), 0.0001,
                "Student paid total should accumulate across multiple payments.");

        assertEquals(7.5, roster.getTotalPaid(), 0.0001,
                "Roster total paid should reflect all student payments.");
    }

    @Test
    public void getTotalPaid_sumsAcrossAllStudents() {
        System.out.println("\n=== TripRoster.getTotalPaid: sums across students ===");

        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 3.0));
        roster.applyPayment(new Payment("B", 7.0));

        assertEquals(10.0, roster.getTotalPaid(), 0.0001,
                "getTotalPaid should sum paid across all students.");
    }

    // ------------------------------------------------------------
    // TripRoster: allStudentsPaid
    // ------------------------------------------------------------

    @Test
    public void allStudentsPaid_false_ifAnyStudentUnderpaid_evenIfTotalIsEnough() {
        System.out.println("\n=== TripRoster.allStudentsPaid: underpaid student ===");

        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.addStudent("C");

        // Total paid is 30, but only A paid; B and C are underpaid.
        roster.applyPayment(new Payment("A", 30.0));

        assertFalse(roster.allStudentsPaid(10.0),
                "allStudentsPaid should be false if ANY student has paid less than the required cost.");
    }

    @Test
    public void allStudentsPaid_true_whenEachStudentPaidAtLeastCost_boundaryEquals() {
        System.out.println("\n=== TripRoster.allStudentsPaid: exact payments ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 10.0));
        roster.applyPayment(new Payment("B", 10.0));

        assertTrue(roster.allStudentsPaid(10.0),
                "allStudentsPaid should be true when each student has paid exactly the required cost.");
    }

    @Test
    public void allStudentsPaid_true_whenOverpaidIsAllowed() {
        System.out.println("\n=== TripRoster.allStudentsPaid: overpay allowed ===");

        TripRoster roster = new TripRoster(2);
        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 12.0));
        roster.applyPayment(new Payment("B", 10.0));

        assertTrue(roster.allStudentsPaid(10.0),
                "allStudentsPaid should be true when students pay at least the required cost (overpay is fine).");
    }

    // ------------------------------------------------------------
    // TripRoster: clear
    // ------------------------------------------------------------

    @Test
    public void clear_emptiesRoster_andResetsTotalPaid() {
        System.out.println("\n=== TripRoster.clear: empties roster ===");

        TripRoster roster = new TripRoster(3);
        roster.addStudent("A");
        roster.addStudent("B");
        roster.applyPayment(new Payment("A", 5.0));

        assertEquals(2, roster.getCount(),
                "Sanity check: roster should have students before clear().");

        assertEquals(5.0, roster.getTotalPaid(), 0.0001,
                "Sanity check: total paid should be > 0 before clear().");

        roster.clear();

        assertEquals(0, roster.getCount(),
                "clear should remove all students from the roster.");

        assertEquals(0.0, roster.getTotalPaid(), 0.0001,
                "After clear(), total paid should be 0.0.");

        assertNull(roster.findStudent("A"),
                "After clear(), findStudent should return null for previously-added names.");

        assertNull(roster.findStudent("B"),
                "After clear(), findStudent should return null for previously-added names.");
    }

    // ------------------------------------------------------------
    // FrontOffice: finalizeTrip
    // ------------------------------------------------------------

    @Test
    public void finalizeTrip_emptyRoster_doesNotIncrementConfirmation() {
        System.out.println("\n=== FrontOffice.finalizeTrip: empty roster ===");

        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        assertEquals("Empty Roster", office.finalizeTrip(trip, roster),
                "finalizeTrip should return \"Empty Roster\" when there are no students.");

        // Now succeed; confirmation should still start at 5001
        roster.addStudent("A");
        roster.applyPayment(new Payment("A", 10.0));

        assertEquals("Confirmation 5001, Yosemite, students 1, required $10.0, collected $10.0",
                office.finalizeTrip(trip, roster),
                "Confirmation number should NOT increment after an Empty Roster failure.");
    }

    @Test
    public void finalizeTrip_unpaidBalance_doesNotClearRoster_andDoesNotIncrementConfirmation() {
        System.out.println("\n=== FrontOffice.finalizeTrip: unpaid balance ===");

        Trip trip = new Trip("Yosemite", 10.0, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");
        roster.applyPayment(new Payment("A", 10.0)); // B unpaid

        assertEquals("Unpaid Balance", office.finalizeTrip(trip, roster),
                "finalizeTrip should return \"Unpaid Balance\" if any student has paid less than cost.");

        assertEquals(2, roster.getCount(),
                "Roster should NOT be cleared when finalizeTrip fails.");

        // Pay B, then succeed; confirmation should still be 5001
        roster.applyPayment(new Payment("B", 10.0));

        assertEquals("Confirmation 5001, Yosemite, students 2, required $20.0, collected $20.0",
                office.finalizeTrip(trip, roster),
                "Confirmation number should NOT increment after an Unpaid Balance failure.");
    }

    @Test
    public void finalizeTrip_success_clearsRoster_andIncrementsConfirmation() {
        System.out.println("\n=== FrontOffice.finalizeTrip: success + increment ===");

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
                office.finalizeTrip(trip, roster),
                "On success, finalizeTrip should return the correct confirmation string.");

        assertEquals(0, roster.getCount(),
                "Roster should be cleared after a successful finalize.");

        // Next successful finalize should be 5002
        roster.addStudent("Z");
        roster.applyPayment(new Payment("Z", 10.0));

        assertEquals("Confirmation 5002, Yosemite, students 1, required $10.0, collected $10.0",
                office.finalizeTrip(trip, roster),
                "Confirmation number should increment only after successful finalize.");
    }

    @Test
    public void finalizeTrip_formatsRequiredAndCollectedWithNonIntegerCost() {
        System.out.println("\n=== FrontOffice.finalizeTrip: decimal formatting ===");

        Trip trip = new Trip("Science Museum", 12.5, 10);
        TripRoster roster = new TripRoster(10);
        FrontOffice office = new FrontOffice();

        roster.addStudent("A");
        roster.addStudent("B");

        roster.applyPayment(new Payment("A", 12.5));
        roster.applyPayment(new Payment("B", 15.0)); // overpay allowed

        assertEquals("Confirmation 5001, Science Museum, students 2, required $25.0, collected $27.5",
                office.finalizeTrip(trip, roster),
                "finalizeTrip should compute required and collected correctly for decimal costs.");
    }
}
