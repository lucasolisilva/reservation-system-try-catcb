package application;

import model.entities.Reservation;
import model.exceptions.DomainException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Reservation reservation = new Reservation();

        try {
            String option = null;
            while(!"no".equalsIgnoreCase(option)) {
                System.out.print("room number: ");
                int room = sc.nextInt();

                System.out.print("check-in date (dd/MM/yyyy): ");
                String checkInInput = sc.next();
                LocalDate checkIn = LocalDate.parse(checkInInput, fmt);

                System.out.print("check-out date (dd/MM/yyyy): ");
                String checkOutInput = sc.next();
                LocalDate checkOut = LocalDate.parse(checkOutInput, fmt);

                reservation.setRoomNumber(room);
                reservation.updateDate(checkIn, checkOut);
                System.out.println(reservation);

                System.out.println("update reservation date? (yes/no)");
                option = sc.next();

            }
        }
        catch(InputMismatchException e) {
            System.out.println("unexpected format");
        }
        catch(DateTimeParseException e) {
            System.out.println("invalid date format");
        }
        catch(DomainException e) {
            System.out.print("error in reservation: " + e.getMessage());
        }
        sc.close();
    }
}