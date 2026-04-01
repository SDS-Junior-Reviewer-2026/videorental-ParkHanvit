package com.videorental;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    public static final String NAME = "NAME_NOT_IMPORTANT";
    public static final String TITLE = "TITLE_NOT_IMPORTANT";
    Customer customer = new Customer(NAME);

    @Test
    public void returnNewCustomer() {

        Assertions.assertNotEquals(customer, null);
    }

    @Test
    public void statementForNoRental() {
        // arrange

        // assert
        Assertions.assertEquals(customer.statement(), "Rental Record for NAME_NOT_IMPORTANT\n" + "Amount owed is 0.0\n" + "You earned 0 frequent renter pointers");
    }

    @Test
    public void statementForRegularMovieRentalForLessThan3Days() {
        customer.addRental(createRentalFor(2, Movie.REGULAR));
        // assert
        Assertions.assertEquals(customer.statement(), "Rental Record for NAME_NOT_IMPORTANT\n" + "\t2.0(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 2.0\n" + "You earned 1 frequent renter pointers");
    }


    @Test
    public void statementForRegularMovieRentalForMoreThan2Days() {
        customer.addRental(createRentalFor(3, Movie.REGULAR));
        // assert
        Assertions.assertEquals(customer.statement(), "Rental Record for NAME_NOT_IMPORTANT\n" + "\t3.5(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 3.5\n" + "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForNewReleaseMovie() {
        customer.addRental(createRentalFor(1, Movie.NEW_RELEASE));
        // assert
        Assertions.assertEquals(customer.statement(), "Rental Record for NAME_NOT_IMPORTANT\n" + "\t3.0(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 3.0\n" + "You earned 1 frequent renter pointers");
    }

    @Test
    public void statementForChildrensMovieRentalMoreThan3Days() {
        // arrange
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));
        // assert
        String expected = "Rental Record for NAME_NOT_IMPORTANT\n" + "\t3.0(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 3.0\n" + "You earned 1 frequent renter pointers";

        Assertions.assertEquals(expected, customer.statement());
    }

    @Test
    public void statementForChildrensMovieRentalLessThan4Days() {
        customer.addRental(createRentalFor(3, Movie.CHILDRENS));
        // assert
        String expected = "Rental Record for NAME_NOT_IMPORTANT\n" + "\t1.5(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 1.5\n" + "You earned 1 frequent renter pointers";

        Assertions.assertEquals(expected, customer.statement());
    }

    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day() {
        customer.addRental(createRentalFor(2, Movie.NEW_RELEASE));
        // assert
        String expected = "Rental Record for NAME_NOT_IMPORTANT\n" + "\t6.0(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 6.0\n" + "You earned 2 frequent renter pointers";

        Assertions.assertEquals(expected, customer.statement());
    }

    @Test
    public void statementForFewMovieRental() {
        // arrange
        customer.addRental(createRentalFor(1, Movie.REGULAR));
        customer.addRental(createRentalFor(4, Movie.NEW_RELEASE));
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        // assert
        String expected = "Rental Record for NAME_NOT_IMPORTANT\n" + "\t2.0(TITLE_NOT_IMPORTANT)\n" + "\t12.0(TITLE_NOT_IMPORTANT)\n" + "\t3.0(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 17.0\n" + "You earned 4 frequent renter pointers";

        Assertions.assertEquals(expected, customer.statement());
    }


//    @Test
//    public void statementForSetPriceCode() {
//        // arrange
//        Movie movie = new NewReleaseMovie(TITLE);
//        movie.setPriceCode(Movie.REGULAR);
//        Rental rental = new Rental(movie, 3);
//        customer.addRental(rental);
//        // assert
//        Assertions.assertEquals(customer.statement(), "Rental Record for NAME_NOT_IMPORTANT\n" + "\t3.5(TITLE_NOT_IMPORTANT)\n" + "Amount owed is 3.5\n" + "You earned 1 frequent renter pointers");
//
//    }



    private Rental createRentalFor(int daysRented, int priceCode) {
        Movie movie = getMovie(priceCode);
        Rental rental = new Rental(movie, daysRented);
        return rental;
    }

    private Movie getMovie(int priceCode) {
        switch (priceCode) {
            case Movie.REGULAR:
                return new RegularMovie(TITLE);
            case Movie.CHILDRENS:
                return new ChildrenMovie(TITLE);
            case Movie.NEW_RELEASE:
                return new NewReleaseMovie(TITLE);
            default:
                return null;
        }
    }

}
