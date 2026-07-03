import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.javaqa.AviaSouls;
import ru.netology.javaqa.Ticket;
import ru.netology.javaqa.TicketTimeComparator;

public class AviaSoulsTest {
    AviaSouls aviaSouls = new AviaSouls();

    Ticket ticket = new Ticket("London", "Berlin", 25_000, 1500, 2200);
    Ticket ticket1 = new Ticket("London", "Berlin", 30_000, 2000, 2300);
    Ticket ticket2 = new Ticket("London", "Berlin", 85_000, 1400, 1700);
    Ticket ticket3 = new Ticket("London", "Berlin", 2_000, 800, 1000);
    Ticket ticket4 = new Ticket("London", "Berlin", 14_500, 1300, 1800);
    Ticket ticket5 = new Ticket("Moscow", "Geneva", 30_000, 2000, 2300);
    Ticket ticket6 = new Ticket("Sochi", "Madrid", 85_000, 1400, 1700);
    Ticket ticket7 = new Ticket("Rome", "Florence", 2_000, 800, 1000);

    @BeforeEach
    public void setup() {
        aviaSouls.add(ticket);
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
    }

    @Test
    public void shouldAddTicketsTest() {

        Ticket[] expected = {ticket, ticket1, ticket2, ticket3, ticket4, ticket5, ticket6, ticket7};
        Ticket[] actual = aviaSouls.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSortPriceTest() {

        int expected = -1;
        int actual = ticket3.compareTo(ticket1);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSortSearchPriceTest() {
        Ticket[] expected = {ticket3, ticket4, ticket, ticket1, ticket2};
        Ticket[] actual = aviaSouls.search("London", "Berlin");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSortSearchTimeArrival() {
        TicketTimeComparator ticketTimeComparator = new TicketTimeComparator();

        Ticket[] expected = {ticket3, ticket1, ticket2, ticket4, ticket};
        Ticket[] actual = aviaSouls.searchAndShortBy("London", "Berlin", ticketTimeComparator);

        Assertions.assertArrayEquals(expected, actual);
    }
}