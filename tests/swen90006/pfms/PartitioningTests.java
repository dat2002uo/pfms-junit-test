package swen90006.pfms;

import org.junit.*;

import static org.junit.Assert.*;

import java.util.List;

public class PartitioningTests {
    // The PFMS instance variable pfms is shared across all test methods in this class
    protected PFMS pfms;

     /**
     * The setup method annotated with "@Before" runs before each test.
     * By default, it initializes the PFMS instance and registers a dummy vehicle owner.
     * Use this method to set up any common test data or state.
     */

    @Before
    public void setUp() throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException {
        pfms = new PFMS();
        pfms.registerAccount("1ABC234", "Password1!", PFMS.Role.VEHICLE_OWNER);

    }

     /**
     * The teardown method annotated with "@After" runs after each test.
     * It's useful for cleaning up resources or resetting states.
     * Currently, this method doesn't perform any actions, but you can customize it as needed.
     */
    @After
    public void tearDown() {
        // No resources to clean up in this example, but this is where you would do so if needed
    }

    /**
     * This is a basic example test annotated with "@Test" to demonstrate how to use assertions in JUnit.
     * The assertEquals method checks if the expected value matches the actual value.
     */

    @Test
    public void aTest(){
        final int expected = 2;
        final int actual = 1 + 1;
        // Use of assertEquals to verify that the expected value matches the actual value
        assertEquals(expected, actual);
    }

    /**
     * This test checks if the InvalidUsernameException is correctly thrown when registering
     * a VEHICLE_OWNER account with an invalid (too short) plate number.
     * The expected exception is specified in the @Test annotation.
     */
    @Test(expected = InvalidUsernameException.class)
    public void anExceptionTest()
            throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException {
        // Test registration with an invalid plate number
        // to test whether the appropriate exception is thrown.
        pfms.registerAccount("ab", "Password1!", PFMS.Role.VEHICLE_OWNER);
    }

     /**
     * This is an example of a test that is designed to fail.
     * It shows how to include an error message to provide feedback when a test doesn't pass.
     */
   // @Test
 // public void aFailedTest() {
        // This test currently fails to demonstrate how JUnit reports errors
  //      final int expected = 2;
  //      final int actual = 1 + 2;
        // Uncomment the following line to observe a test failure.
   //     assertEquals("Some failure message", expected, actual);
   // }

    // ADD YOUR TESTS HERE
    // This is the section where you will add your own tests.
    // Follow the examples above to create your tests.

    //registerAccount

    @Test(expected = DuplicateAccountException.class)
    public void registerAccount_EC1()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "1ABC234";
        String password = "Password1!";
        pfms.registerAccount(username, password, role); }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC2()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Adm";
        String password = "Password1!";
        pfms.registerAccount(username, password, role); }
    
    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC3()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "AdminAdminAdmin";
        String password = "Password1!";
        pfms.registerAccount(username, password, role); }
    
    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC4()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin678";
        String password = "Password1!";
        pfms.registerAccount(username, password, role); }
    
    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC5()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "12%Fs";
        pfms.registerAccount(username, password, role); }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC6()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "12Bcdsfsfda??098765432";
        pfms.registerAccount(username, password, role); }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC7()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "shgakHH?DJdajj";
        pfms.registerAccount(username, password, role); }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC8()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "152¥&&53656732";
        pfms.registerAccount(username, password, role); }

     @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC9()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "1SJdsjk3656732";
        pfms.registerAccount(username, password, role); }

    @Test
    public void registerAccount_EC10()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, NoSuchAccountException{
        
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "Admin";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        assertTrue(pfms.isRegistered(username));
        assertFalse(pfms.isAuthenticated(username));
        assertEquals(role, pfms.getRole(username));
    }

    @Test(expected = DuplicateAccountException.class)
    public void registerAccount_EC11()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "1ABC234";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC12()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "D234";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC13()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "D234DGFHUGK";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC14()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "dsn342";
        String password = "1sSBds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC15()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "ABSGDJ";
        String password = "1sSBds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidUsernameException.class)
    public void registerAccount_EC16()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB^342";
        String password = "1sSBds*&jk36532";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC17()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB342";
        String password = "1sSBds*";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC18()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB342";
        String password = "1sSBds*jafkshjkdbgsds";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC19()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB342";
        String password = "HSHJKhbsk%%%%";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC20()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB342";
        String password = "75826720%%%%";
        pfms.registerAccount(username, password, role);
    }

    @Test(expected = InvalidPasswordException.class)
    public void registerAccount_EC21()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "DSB342";
        String password = "75826720GJKCss";
        pfms.registerAccount(username, password, role);
    }

    @Test
    public void registerAccount_EC22()
    throws DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, NoSuchAccountException{
        
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "SGHK36";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        assertTrue(pfms.isRegistered(username));
        assertFalse(pfms.isAuthenticated(username));
        assertEquals(role, pfms.getRole(username));
    }

    //login
    @Test(expected = SystemBusyException.class)
    public void login_EC1()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        
        pfms.login("1ABC234", "Password1!");
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "SGHK36";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login("SGHK36", "1SJds*&jk36532");
    }
    
    @Test(expected = NoSuchAccountException.class)
    public void login_EC2()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        
        pfms.login("SGHK36", "1SJds*&jk36532");
    }

    @Test(expected = IncorrectPasswordException.class)
    public void login_EC3()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        
        pfms.login("1ABC234", "Pasgsword1!");
    }

    @Test 
    public void login_EC4()
    throws SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        pfms.login("1ABC234", "Password1!");
     assertEquals("1ABC234",pfms.getActiveUsername());
    }

    //checkOutstandingTickets
    @Test(expected = NoSuchAccountException.class)
    public void checkOutstandingTickets_EC1()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException{
       pfms.checkOutstandingTickets("HAHA34"); 
    }

    @Test(expected = IncorrectAccountRoleException.class)
    public void checkOutstandingTickets_EC2()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHKAB";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.checkOutstandingTickets("SGHKAB"); 
}
    @Test(expected = UnauthenticatedAccountException.class)
    public void checkOutstandingTickets_EC3()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "SGHK56";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        pfms.checkOutstandingTickets("1ABC234"); 

}
    @Test(expected = UnauthenticatedAccountException.class)
    public void checkOutstandingTickets_EC4()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException{
        
        pfms.checkOutstandingTickets("1ABC234"); 

}
    @Test
    public void checkOutstandingTickets_EC5()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, UnauthenticatedAdminException,  DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.OVERSTAYED_PARKING);
        List<PFMS.Ticket>tickets = pfms.checkOutstandingTickets("1ABC234");
        
        assertEquals(1, tickets.size());
        assertEquals(ticketNumber, tickets.get(0).getTicketID());}

     @Test
    public void checkOutstandingTickets_EC6()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, UnauthenticatedAdminException,  DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        List<PFMS.Ticket>tickets = pfms.checkOutstandingTickets("1ABC234");
        
        assertEquals(0, tickets.size());

}
    @Test
    public void checkOutstandingTickets_EC7()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, UnauthenticatedAdminException,  DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, NoActiveSessionException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.OVERSTAYED_PARKING);
        pfms.logout();
        pfms.login("1ABC234", "Password1!");
        List<PFMS.Ticket>tickets = pfms.checkOutstandingTickets("1ABC234");
        
        assertEquals(1, tickets.size());
        assertEquals(ticketNumber, tickets.get(0).getTicketID());
}
 
    @Test
    public void checkOutstandingTickets_EC8()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAccountException, UnauthenticatedAdminException,  DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, IncorrectPasswordException, NoActiveSessionException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        pfms.logout();
        pfms.login("1ABC234", "Password1!");
        List<PFMS.Ticket>tickets = pfms.checkOutstandingTickets("1ABC234");
        
        assertEquals(0, tickets.size());

}

    //issueTicket

    @Test(expected = NoSuchAccountException.class)
    public void issueTicket_EC1()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAdminException{
       pfms.issueTicket("HAHA34", PFMS.FineType.OVERSTAYED_PARKING); 
    }

    @Test(expected = IncorrectAccountRoleException.class)
    public void issueTicket_EC2()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHKAB";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.issueTicket("SGHKAB", PFMS.FineType.OVERSTAYED_PARKING); 
    }

    @Test(expected = UnauthenticatedAdminException.class)
    public void issueTicket_EC3()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        pfms.login("1ABC234", "Password1!");
        pfms.issueTicket("1ABC234", PFMS.FineType.OVERSTAYED_PARKING); 
    }

    @Test(expected = UnauthenticatedAdminException.class)
    public void issueTicket_EC4()
    throws NoSuchAccountException, IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        
        pfms.issueTicket("1ABC234", PFMS.FineType.OVERSTAYED_PARKING); 
    }
    
    @Test
    public void issueTicket_EC5()
    throws IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.OVERSTAYED_PARKING); 
        assertNotNull(ticketNumber);
    }

    @Test
    public void issueTicket_EC6()
    throws IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        assertNotNull(ticketNumber);
    }

    @Test
    public void issueTicket_EC7()
    throws IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.EXPIRED_METER); 
        assertNotNull(ticketNumber);
    }

    @Test
    public void issueTicket_EC8()
    throws IncorrectAccountRoleException, UnauthenticatedAdminException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.login(username, password);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.DISABLED_PARKING_MISUSE); 
        assertNotNull(ticketNumber);
    }

    //payTicket
    @Test(expected = NoSuchAccountException.class)
    public void  payTicket_EC1()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException{
        pfms.payTicket("SHA433", "jdjsfk32878472", 90.0);
            
            }
    @Test(expected = IncorrectAccountRoleException.class)
    public void  payTicket_EC2()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException{
        PFMS.Role role = PFMS.Role.ADMIN;
        String username = "SGHbdkw";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        pfms.payTicket(username, "jdjsfk32878472", 90.0);
            
            }
    
    @Test(expected = NoSuchTicketException.class)
    public void  payTicket_EC3()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException{
        pfms.payTicket("1ABC234", "jdjsfk32878472", 90.0);
            
    }
    
    @Test(expected = NoSuchTicketException.class)
    public void  payTicket_EC4()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role = PFMS.Role.VEHICLE_OWNER;
        String username = "ADG654";
        String password = "1SJds*&jk36532";
        pfms.registerAccount(username, password, role);
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("ADG654", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
            
    }

    @Test(expected = InvalidPaymentAmountException.class)
    public void  payTicket_EC5()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, -555.0);
            
    }

    @Test(expected = NoOutstandingTicketException.class)
    public void  payTicket_EC6()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
    }

    @Test(expected = OverpaymentException.class)
    public void  payTicket_EC7()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, 67678.0);
    }

    @Test
    public void  payTicket_EC8()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, 90.0);
        PFMS.Ticket ticket = pfms.getTicket(ticketNumber);
        assertEquals(90.0, ticket.getAmountPaid(),0.01);
    }

    @Test
    public void  payTicket_EC9()
    throws NoSuchAccountException, IncorrectAccountRoleException, NoSuchTicketException,InvalidPaymentAmountException, NoOutstandingTicketException, OverpaymentException, DuplicateAccountException, InvalidUsernameException, InvalidPasswordException, SystemBusyException, NoSuchAccountException, IncorrectPasswordException,IncorrectAccountRoleException, UnauthenticatedAdminException{
        PFMS.Role role1 = PFMS.Role.ADMIN;
        String username1 = "SGHbdkw";
        String password1 = "1SJds*&jk36532";
        pfms.registerAccount(username1, password1, role1);
        pfms.login(username1, password1);
        String ticketNumber = pfms.issueTicket("1ABC234", PFMS.FineType.NO_STANDING_ZONE); 
        pfms.payTicket("1ABC234", ticketNumber, 50.0);
        PFMS.Ticket ticket = pfms.getTicket(ticketNumber);
        assertEquals(50.0, ticket.getAmountPaid(),0.01);
    }
}  

