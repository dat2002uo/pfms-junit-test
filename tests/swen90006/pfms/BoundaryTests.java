package swen90006.pfms;

import java.util.List;
import java.util.ArrayList;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.FileSystems;

import org.junit.*;
import static org.junit.Assert.*;

//By extending PartitioningTests, we inherit the tests from that class
public class BoundaryTests
    extends PartitioningTests
{
    //Add another test
    @Test public void anotherTest()
    {
	//include a message for better feedback
	final int expected = 2;
	final int actual = 2;
	assertEquals("Some failure message", expected, actual);
    }

    //registerAccount

    @Test(expected = DuplicateAccountException.class)
    public void registerAccount_BV1()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "1ABC234";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    }

    @Test
    public void registerAccount_BV2()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC123";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
    }

    @Test
    public void registerAccount_BV3()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Admin";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV4()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Abc";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    }

    @Test
    public void registerAccount_BV5()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Abcd";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));

    }

    @Test
    public void registerAccount_BV6()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "AJGHJsSFKKCC";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}
    
    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV7()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "AJGHJSSFKKCCs";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test
    public void registerAccount_BV8()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Admin";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}
   
    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV9()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Admi1";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV10()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "A8798";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test
    public void registerAccount_BV11()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "AGG782";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test
    public void registerAccount_BV12()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "AJG23764";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV13()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "AJG567897";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV14()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "BUBS6a";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV15()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "648246";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_BV16()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "GFFHGJF";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
}

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_BV17()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "234ABC";
    String password = "Ad7jcbj#8";
    pfms.registerAccount(username, password, role);
}
    
    @Test
    public void registerAccount_BV18()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "234ABC";
    String password = "Asjd@G6782";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test
    public void registerAccount_BV19()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "234ABC";
    String password = "AJG237%^&67yd8s4";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_BV20()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "234ABC";
    String password = "AJG237%^&67yd8s47";
    pfms.registerAccount(username, password, role);
}
    
    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_BV21()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "667838468@";
    pfms.registerAccount(username, password, role);
}

    @Test
    public void registerAccount_BV22()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "A66788468@";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_BV23()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "Sgjgubj!&*&*";
    pfms.registerAccount(username, password, role);
}
    
    @Test
    public void registerAccount_BV24()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "Sgjgubj!&*&3";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_BV25()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "passwordo2384";
    pfms.registerAccount(username, password, role);
}

    @Test
    public void registerAccount_BV26()
    throws DuplicateAccountException, NoSuchAccountException, InvalidUsernameException, InvalidPasswordException{
    PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
    String username = "ABC233";
    String password = "passwordo238@";
    pfms.registerAccount(username, password, role);
    assertTrue(pfms.isRegistered(username));
    assertFalse(pfms.isAuthenticated(username));
    assertEquals(role, pfms.getRole(username));
}

    //login

    @Test(expected = SystemBusyException.class)
    public void login_BV1()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "Password1!";
        pfms.registerAccount(username, password, role);
        pfms.login("Admin", "Password1!");
        pfms.login("1ABC234", "Password1!");
        
    }

    @Test
    public void login_BV2()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

        pfms.login("1ABC234", "Password1!");
        assertEquals("1ABC234",pfms.getActiveUsername());
    }

    @Test
    public void login_BV3()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

        pfms.login("1ABC234", "Password1!");
        assertEquals("1ABC234",pfms.getActiveUsername());
    }

    @Test(expected = NoSuchAccountException.class)
    public void login_BV4()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

        pfms.login("1ABC235", "Password1!");
    }

    @Test
    public void login_BV5()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

        pfms.login("1ABC234", "Password1!");
        assertEquals("1ABC234",pfms.getActiveUsername());
    }


    @Test(expected = IncorrectPasswordException.class)
    public void login_BV6()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

        pfms.login("1ABC234", "Passwosd1!");
    }

    //checkOutstandingTickets
    @Test
    public void checkOutstandingTickets_BV1() 
    throws SystemBusyException, UnauthenticatedAdminException, UnauthenticatedAccountException, IncorrectAccountRoleException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{

    pfms.registerAccount("Admin", "Password1!", PFMS.Role.ADMIN);
    pfms.login("Admin", "Password1!");
    String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
    List<PFMS.Ticket> tickets = pfms.checkOutstandingTickets("1ABC234");
    assertEquals(1, tickets.size());
    assertEquals(ticketNumber, tickets.get(0).getTicketID());
}

    @Test
    public void checkOutstandingTickets_BV2() 
    throws SystemBusyException, UnauthenticatedAdminException, UnauthenticatedAccountException, IncorrectAccountRoleException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        pfms.registerAccount("Admin", "Password1!", PFMS.Role.ADMIN);
         pfms.login("Admin", "Password1!");
         List<PFMS.Ticket> tickets = pfms.checkOutstandingTickets("1ABC234");
         assertTrue(tickets.isEmpty());
}

    @Test
    public void checkOutstandingTickets_BV3() 
    throws SystemBusyException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException,UnauthenticatedAdminException, UnauthenticatedAccountException, IncorrectAccountRoleException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        pfms.registerAccount("Admin", "Password1!", PFMS.Role.ADMIN);
        pfms.login("Admin", "Password1!");
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
        List<PFMS.Ticket> tickets =pfms.checkOutstandingTickets("1ABC234");
        assertTrue(tickets.isEmpty());
}

    @Test
    public void checkOutstandingTickets_BV4() 
    throws SystemBusyException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, UnauthenticatedAdminException, UnauthenticatedAccountException, IncorrectAccountRoleException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        pfms.registerAccount("Admin", "Password1!", PFMS.Role.ADMIN);
        pfms.login("Admin", "Password1!");
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
        pfms.payTicket("1ABC234", ticketNumber, 89.9);
        List<PFMS.Ticket> tickets = pfms.checkOutstandingTickets("1ABC234");
        assertEquals(1, tickets.size());
        assertEquals(ticketNumber, tickets.get(0).getTicketID());
}

    //payTicket
    @Test(expected = InvalidPaymentAmountException.class)
    public void payTicket_BV1()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, UnauthenticatedAdminException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Admin";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    pfms.login(username, password);
    String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
    pfms.payTicket("1ABC234", ticketNumber, 0.0);
}
    
    @Test
    public void payTicket_BV2()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, UnauthenticatedAdminException{
    PFMS.Role role = PFMS.Role.ADMIN;
    String username = "Admin";
    String password = "Password1!";
    pfms.registerAccount(username, password, role);
    pfms.login(username, password);
    String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
    pfms.payTicket("1ABC234", ticketNumber, 0.1);
    PFMS.Ticket ticket = pfms.getTicket(ticketNumber);
    assertEquals(0.1, ticket.getAmountPaid(), 0.000001);
}
  
    @Test
    public void payTicket_BV3()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, UnauthenticatedAdminException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "Password1!";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
        pfms.payTicket("1ABC234", ticketNumber, 89.9);
        PFMS.Ticket ticket = pfms.getTicket(ticketNumber);
        assertEquals(89.9, ticket.getAmountPaid(), 0.000001);
        assertEquals(0.1, ticket.getFineAmount() - ticket.getAmountPaid(), 0.000001);
}

    @Test
    public void payTicket_BV4()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, UnauthenticatedAdminException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "Password1!";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
        PFMS.Ticket ticket = pfms.getTicket(ticketNumber);
        assertEquals(90.0, ticket.getAmountPaid(), 0.000001);
        assertEquals(ticket.getFineAmount(), ticket.getAmountPaid(), 0.000001);
}
    @Test(expected = OverpaymentException.class)
    public void payTicket_BV5()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException, InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, UnauthenticatedAdminException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "Password1!";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE);
        pfms.payTicket("1ABC234", ticketNumber, 90.1);
}
}
