package catering.businesslogic.kitchen;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

import java.time.LocalDate;
import java.util.*;
import java.sql.Date;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import catering.businesslogic.CatERing;
import catering.businesslogic.UseCaseLogicException;
import catering.businesslogic.availabilityManagement.Availability;
import catering.businesslogic.availabilityManagement.AvailabilityTableManager;
import catering.businesslogic.event.Event;
import catering.businesslogic.eventManagement.EventInfo;
import catering.businesslogic.eventManagement.EventInfoManager;
import catering.businesslogic.eventManagement.Paragraph;
import catering.businesslogic.eventManagement.Role;
import catering.businesslogic.eventManagement.StaffEventInfoManager;
import catering.businesslogic.staffManagement.Contact;
import catering.businesslogic.staffManagement.DateSpan;
import catering.businesslogic.staffManagement.StaffMember;
import catering.businesslogic.user.User;
import catering.businesslogic.user.UserManager;
import catering.businesslogic.staffManagement.StaffMemberManager;
import catering.persistence.*;
import catering.businesslogic.holidayManagement.*;
import catering.util.Pair;

class SetupUnaVolta {
    private static boolean initialized = false;
    private static CatERing cr = CatERing.getInstance();

    public static void eseguiSetupUnaVolta() {
        if (!initialized) {
            // id 1
            User robert = new User("Robert", new Contact("Robert", "Longo", "robert.longo@email.it", "3290000111", "Via Manzoni 7, Torino", "LNGRBR85P01L219F"));
            robert.addRole(User.enumRole.PROPRIETARIO);
            robert.save();

            // id 2
            User raffaele = new User("Raffaele", new Contact("Raffaele", "Ferrero", "raffaele.ferrero@email.it", "3402233122", "Via Madama Cristina 8, Torino", "FRRRFL83B45F789J"));
            raffaele.addRole(User.enumRole.ORGANIZZATORE);
            raffaele.save();

            // id 3
            User sara = new User("Sara", new Contact("Sara", "Caldara", "sara.caldara@email.it", "3335555666", "Via Po 16, Torino", "CLDSRA89C12D958H"));
            sara.addRole(User.enumRole.ORGANIZZATORE);
            sara.save();

            // id 4
            User giorgio = new User("Giorgio", new Contact("Giorgio", "Floridia", "giorgio.floridia@email.it", "3281342423", "Corso Francia 101, Torino", "FLRGGR91C14R216C"));
            giorgio.addRole(User.enumRole.CHEF);
            giorgio.save();

            // id 5
            User tiziano = new User("Tiziano", new Contact("Tiziano", "Floriddia", "tiziano.floriddia@email.it", "3275678845", "Via Nizza 55, Torino", "FLDTZN87A23C351W"));
            tiziano.addRole(User.enumRole.CUOCO);
            tiziano.save();

            // id 6
            User luca = new User("Luca", new Contact("Luca", "Riva", "luca.riva@email.it", "3361122991", "Via Lagrange 12, Torino", "RVALCU90E45G273U"));
            luca.addRole(User.enumRole.CUOCO);
            luca.save();

            // id 7
            User chiara = new User("Chiara", new Contact("Chiara", "Neri", "chiara.neri@email.it", "3458877881", "Corso Vittorio Emanuele II 33, Torino", "NERCAR88G12L219Z"));
            chiara.addRole(User.enumRole.CUOCO);
            chiara.save();

            // id 8
            User giovanni = new User("Giovanni", new Contact("Giovanni", "Moretti", "giovanni.moretti@email.it", "3471673447", "Corso Regina Margherita 5, Torino", "MRTGNN94H21M610E"));
            giovanni.addRole(User.enumRole.SERVIZIO);
            giovanni.save();

            // id 9
            User anna = new User("Anna", new Contact("Anna", "Ferretti", "anna.ferretti@email.it", "3463217782", "Via Mazzini 24, Torino", "FRRANA92I14E512A"));
            anna.addRole(User.enumRole.SERVIZIO);
            anna.save();

            // id 10
            User stefania = new User("Stefania", new Contact("Stefania", "Bassi", "stefania.bassi@email.it", "3487008871", "Via Cavour 41, Torino", "BSSSFN95L30H123E"));
            stefania.addRole(User.enumRole.SERVIZIO);
            stefania.save();

            StaffMember robertStaff, raffaeleStaff, saraStaff, giorgioStaff, tizianoStaff,
                    lucaStaff, chiaraStaff, giovanniStaff, annaStaff, stefaniaStaff;

            try {
                robertStaff = new StaffMember(true, 15, robert.getContact(), false);
                robertStaff.save();

                raffaeleStaff = new StaffMember(true, 20, raffaele.getContact(), false);
                raffaeleStaff.save();

                saraStaff = new StaffMember(true, 6, sara.getContact(), false);
                saraStaff.save();

                giorgioStaff = new StaffMember(true, 19, giorgio.getContact(), true);
                giorgioStaff.save();

                tizianoStaff = new StaffMember(true, 29, tiziano.getContact(), true);
                tizianoStaff.save();

                lucaStaff = new StaffMember(false, 9, luca.getContact(), true);
                lucaStaff.save();

                chiaraStaff = new StaffMember(true, 11, chiara.getContact(), true);
                chiaraStaff.save();

                giovanniStaff = new StaffMember(false, 25, giovanni.getContact(), false);
                giovanniStaff.save();

                annaStaff = new StaffMember(true, 12, anna.getContact(), false);
                annaStaff.save();

                stefaniaStaff = new StaffMember(false, 10, stefania.getContact(), false);
                stefaniaStaff.save();

                HolidayTableManager htm = cr.getHolidayTableManager();
                htm.addHolidayRequest(new HolidayRequest(new DateSpan(LocalDate.now().plusMonths(4).plusDays(3), LocalDate.now().plusMonths(4).plusDays(7)), tizianoStaff));
                htm.addHolidayRequest(new HolidayRequest(new DateSpan(LocalDate.now().plusMonths(4).plusDays(1), LocalDate.now().plusMonths(4).plusDays(9)), annaStaff));
                htm.addHolidayRequest(new HolidayRequest(new DateSpan(LocalDate.now().plusMonths(4).plusDays(5), LocalDate.now().plusMonths(4).plusDays(15)), chiaraStaff));

                AvailabilityTableManager atm = cr.getAvailabilityTableManager();
                for (int i = 0; i < 10; i++) {
                    atm.addAvailability(new Availability(LocalDate.now().plusMonths(4).plusDays(i), annaStaff));
                }
                for (int i = 0; i < 15; i++) {
                    atm.addAvailability(new Availability(LocalDate.now().plusMonths(4).plusDays(i), tizianoStaff));
                }
                for (int i = 0; i < 12; i++) {
                    atm.addAvailability(new Availability(LocalDate.now().plusMonths(4).plusDays(i), chiaraStaff));
                }

                // Availabilities di Stefania (non permanente)
                for (int i = 0; i < 10; i++) {
                    atm.addAvailability(new Availability(LocalDate.now().plusMonths(4).plusDays(i), stefaniaStaff));
                }
                for (int i = 0; i < 10; i++) {
                    atm.addAvailability(new Availability(LocalDate.of(2025, 3, 10).plusDays(i), stefaniaStaff));
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            // Qui dichiarazione degli Events
            cr.getUserManager().setCurrentUser(robert);
            EventInfoManager eim = cr.getEventInfoManager();

            // Evento 1
            LocalDate ld1 = LocalDate.of(2025, 3, 10);
            Date start1 = Date.valueOf(ld1);
            Date end1 = Date.valueOf(ld1);
            Event e1 = cr.getEventManager().createEvent("Pranzo Sociale Ordine Architetti", start1, end1, luca);
            eim.setCurrentEventInfo(EventInfo.load(e1.getId()));
            eim.addLocations("Piazza Castello 1, Torino");
            eim.addLocations("Via Garibaldi 2, Torino");
            eim.addTypeOfService("Pranzo sociale");
            eim.addTypeOfService("Servizio al tavolo");
            eim.addTypeOfService("Buffet vegetariano");
            eim.addDescription(new Paragraph("Presentazione", "Pranzo sociale organizzato per favorire la collaborazione tra gli iscritti all'Ordine di Torino."));
            eim.addDescription(new Paragraph("Menu", "Menu con piatti tipici piemontesi rivisitati in chiave moderna."));
            eim.addDescription(new Paragraph("Servizi extra", "Buffet vegetariano e servizio al tavolo inclusi."));
            eim.addNotes(new Paragraph("servizio da perfezionare, attenzione ai piatti freddi", "Evento riuscito molto bene, ottimi ricordi dei partecipanti. Da sistemare la gestione dei piatti caldi."));
            eim.addNotes(new Paragraph("Stefania: cordialità eccellente, attenzione ai dettagli", "Molto apprezzata dai presenti per cordialità. Lieve ritardo nelle ordinazioni a fine servizio."));

            // Evento 2
            LocalDate ld2Start = LocalDate.of(2024, 5, 12);
            LocalDate ld2End = LocalDate.of(2024, 5, 13);
            Date start2 = Date.valueOf(ld2Start);
            Date end2 = Date.valueOf(ld2End);
            Event e2 = cr.getEventManager().createEvent("Battesimo Andrea Ferri", start2, end2, luca);
            eim.setCurrentEventInfo(EventInfo.load(e2.getId()));
            eim.addLocations("Parco del Valentino, Viale Mattioli 39, Torino");
            eim.addTypeOfService("Battesimo");
            eim.addTypeOfService("Catering completo");
            eim.addTypeOfService("Servizio familiare");
            eim.addDescription(new Paragraph("Introduzione", "Battesimo di Andrea Ferri con cerimonia e rinfresco all'aperto nel cuore di Torino."));
            eim.addDescription(new Paragraph("Location", "Spazi verdi e sala privata del Parco del Valentino."));
            eim.addDescription(new Paragraph("Catering", "Buffet salati, dolci e bevande, allestimento incluso."));

            // Evento 3 
            LocalDate ld3 = LocalDate.of(2025, 4, 22);
            Date start3 = Date.valueOf(ld3);
            Date end3 = Date.valueOf(ld3);
            Event e3 = cr.getEventManager().createEvent("Colazione di lavoro Dept. Informatica", start3, end3, giorgio);
            eim.setCurrentEventInfo(EventInfo.load(e3.getId()));
            eim.addLocations("Via Boggio 61, Torino");
            eim.addTypeOfService("Colazione di lavoro");
            eim.addTypeOfService("Light buffet");
            eim.addTypeOfService("Bar caffetteria");
            eim.addDescription(new Paragraph("Finalità", "Colazione per favorire dialogo e confronto tra i ricercatori torinesi."));
            eim.addDescription(new Paragraph("Servizi", "Light buffet di dolci, salato e servizio bar professionale."));
            eim.addNotes(new Paragraph("Cucina: molto buona, personalizzare porzioni", "Piatti buoni e originali, porzioni abbondanti. Da adattare per la prossima volta."));
            eim.addNotes(new Paragraph("Piccoli errori sul servizio tavoli, risolvere per il futuro", "Segnalati alcune consegne lente, staff da riorganizzare prima dei prossimi eventi."));
            eim.addNotes(new Paragraph("Stefania: risorsa preziosa, impeccabile ai tavoli", "Grande professionalità: Stefania ha sorpreso tutti per attenzione e dedizione."));

            // Evento 4
            LocalDate ld4 = LocalDate.now().plusMonths(4);
            Date start4 = Date.valueOf(ld4);
            Date end4 = start4;
            Event e4 = cr.getEventManager().createEvent("Cena di Gala Fondazione Philanthropos", start4, end4, tiziano);
            eim.setCurrentEventInfo(EventInfo.load(e4.getId()));
            eim.addLocations("Piazza Carlo Felice 17, Torino");
            eim.addLocations("Via Lagrange 13, Torino");
            eim.addTypeOfService("Cena di gala");
            eim.addTypeOfService("Catering elegante");
            eim.addTypeOfService("Servizio al tavolo");
            eim.addDescription(new Paragraph("Obiettivo", "Gala annuale a sostegno di borse di studio e progetti umanitari."));
            eim.addDescription(new Paragraph("Ambiente", "Location esclusiva in centro a Torino, atmosfera elegante."));
            eim.addDescription(new Paragraph("Proposta gastronomica", "Menu a cura di chef ospiti, servizio d'alto livello."));

            // Evento 5 
            LocalDate ld5 = LocalDate.now().plusMonths(4).plusDays(10);
            Date start5 = Date.valueOf(ld5);
            Date end5 = start5;
            Event e5 = cr.getEventManager().createEvent("Presentazione Nuova Lancia Ypsilon", start5, end5, giorgio);
            eim.setCurrentEventInfo(EventInfo.load(e5.getId()));
            eim.addLocations("Museo Nazionale dell'Automobile, Corso Unità d'Italia 40, Torino");
            eim.addLocations("Via Carlo Alberto 12, Torino");
            eim.addTypeOfService("Evento promo auto");
            eim.addTypeOfService("Aperitivo");
            eim.addTypeOfService("Servizio finger food");
            eim.addDescription(new Paragraph("Evento", "Presentazione ufficiale della nuova Lancia con conferenza stampa e catering."));
            eim.addDescription(new Paragraph("Location", "Museo Nazionale dell'Automobile: ampi spazi espositivi e atmosfera moderna."));
            eim.addDescription(new Paragraph("Servizi", "Aperitivo e finger food riservato agli ospiti V.I.P."));

            StaffEventInfoManager seim = cr.getStaffEventInfoManager();

            stefaniaStaff = StaffMember.load(User.load("Stefania").getId());
            seim.setCurrentStaffEventInfo(EventInfo.load(1).getStaffEventInfo());
            seim.addRole(new Role(1, "Cameriera", stefaniaStaff, false));
            seim.setCurrentStaffEventInfo(EventInfo.load(3).getStaffEventInfo());
            seim.addRole(new Role(3, "Barista", stefaniaStaff, false));
            seim.setCurrentStaffEventInfo(EventInfo.load(4).getStaffEventInfo());
            seim.addRole(new Role(4, "Responsabile sala", stefaniaStaff, false));
            System.out.println();

            initialized = true;
        }
    }
}

@TestMethodOrder(OrderAnnotation.class)
public class SummarySheetTest {

    private CatERing cr = CatERing.getInstance();

    @BeforeAll
    static void init() {
        PersistenceManager.initializeDatabase("C:/Users/giorg/OneDrive/Desktop/ProgettoSAS/Codice/catering/database/catering_init_sqlite.sql");
        SetupUnaVolta.eseguiSetupUnaVolta();
    }

     @Test
    @Order(1)
    public void testGetInfoDipendente() {
        System.out.println("\n=== TEST 1: Informazioni Richieste Ferie ===\n");

        System.out.println("Descrizione: Selezionando una richiesta ferie (HolidayRequest) ottengo:");
        System.out.println("  - Nome del dipendente richiedente");
        System.out.println("  - Giorni ferie ancora disponibili");
        System.out.println("  - Date di disponibilità già comunicate\n");

        HolidayTableManager htm = cr.getHolidayTableManager();
        HolidayTable ht = htm.getHolidayRequests();
        assertNotNull(ht);
        List<HolidayRequest> hrList = ht.getTable();
        assertNotNull(hrList);

        System.out.println("Elenco richieste ferie ricevute:");
        for (int i = 0; i < hrList.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + hrList.get(i));
        }
        System.out.println("\nAnalisi richieste 1 e 2:\n");

        Pair<HolidayRequest, List<Availability>> checkPair = htm.getHolidayRequestInfo(0);
        assertNotNull(checkPair);

        System.out.println("Richiesta ferie selezionata:");
        System.out.println("  " + checkPair.getKey().getSpan());
        System.out.println("Dipendente:");
        System.out.println("  " + checkPair.getKey().getStaffMember().getContact());
        System.out.println("Giorni di ferie rimasti: " + checkPair.getKey().getStaffMember().getNumberOfDaysOff());
        System.out.println("Date disponibili comunicate:");
        for (Availability av : checkPair.getValue()) {
            System.out.println("  " + av);
        }
        System.out.println();

        checkPair = htm.getHolidayRequestInfo(1);
        assertNotNull(checkPair);

        System.out.println("Richiesta ferie selezionata:");
        System.out.println("  " + checkPair.getKey().getSpan());
        System.out.println("Dipendente:");
        System.out.println("  " + checkPair.getKey().getStaffMember().getContact());
        System.out.println("Giorni di ferie rimasti: " + checkPair.getKey().getStaffMember().getNumberOfDaysOff());
        System.out.println("Date disponibili comunicate:");
        for (Availability av : checkPair.getValue()) {
            System.out.println("  " + av);
        }
        System.out.println();
    }

    @Test
    @Order(2)
    public void testAcceptHolidayRequest() {
        System.out.println("\n=== TEST 2: Accettazione Richiesta Ferie ===\n");

        System.out.println("Descrizione: Accettando una richiesta ferie vedo che:");
        System.out.println("  - La richiesta viene segnata dal sistema");
        System.out.println("  - Le ferie disponibili vengono aggiornate");
        System.out.println("  - Le disponibilità, se coperte dal periodo ferie, vengono gestite correttamente\n");

        User proprietario = User.load("Robert");
        UserManager um = cr.getUserManager();
        um.setCurrentUser(proprietario);
        assertTrue(um.getCurrentUser().isOwner());

        HolidayTableManager htm = cr.getHolidayTableManager();
        StaffMemberManager smm = cr.getStaffMemberManager();

        System.out.println("Richiesta ferie da accettare: " + htm.getHolidayRequest(0));
        StaffMember annaFerretti = StaffMember.load(User.load("Anna").getId());
        assertNotNull(annaFerretti);
        smm.setCurrentStaffMember(annaFerretti);
        System.out.println("Dipendente richiedente:");
        System.out.println("  " + smm.getCurrentStaffMember() + "\n");

        System.out.println("Riepilogo disponibilità precedenti alla risposta:");
        PersistenceManager.executeQuery("SELECT * FROM AvailabilityTable WHERE `staffMemberId`=9",
                new ResultPrinter("Disponibilità - PRIMA"));
        System.out.println("Ferie ora registrate: " + smm.getCurrentStaffMember().getHolidays());
        System.out.println("Giorni ferie ancora disponibili: " + smm.getCurrentStaffMember().getNumberOfDaysOff());

        System.out.println("\nAccettazione in corso...");
        try {
            htm.handleRequest(0, true);
        } catch (UseCaseLogicException e) {
            e.printStackTrace();
        }

        System.out.println("\nRiepilogo nuove disponibilità:");
        PersistenceManager.executeQuery("SELECT * FROM AvailabilityTable WHERE `staffMemberId`=9",
                new ResultPrinter("Disponibilità - DOPO"));
        System.out.println("Ferie ora registrate: " + smm.getCurrentStaffMember().getHolidays());
        System.out.println("Giorni ferie ancora disponibili: " + smm.getCurrentStaffMember().getNumberOfDaysOff());
        System.out.println();

        System.out.println("Richiesta ferie da accettare: " + htm.getHolidayRequest(0));
        StaffMember tizianoFloriddia = StaffMember.load(User.load("Tiziano").getId());
        assertNotNull(tizianoFloriddia);
        smm.setCurrentStaffMember(tizianoFloriddia);
        System.out.println("Dipendente richiedente:");
        System.out.println("  " + smm.getCurrentStaffMember());

        System.out.println("\nRiepilogo disponibilità precedenti:");
        PersistenceManager.executeQuery("SELECT * FROM AvailabilityTable WHERE `staffMemberId`=5",
                new ResultPrinter("Disponibilità - PRIMA"));
        System.out.println("Ferie ora registrate: " + smm.getCurrentStaffMember().getHolidays());
        System.out.println("Giorni ferie ancora disponibili: " + smm.getCurrentStaffMember().getNumberOfDaysOff());

        System.out.println("\nAccettazione in corso...");
        try {
            htm.handleRequest(0, true);
        } catch (UseCaseLogicException e) {
            e.printStackTrace();
        }

        System.out.println("\nRiepilogo nuove disponibilità:");
        PersistenceManager.executeQuery("SELECT * FROM AvailabilityTable WHERE `staffMemberId`=5",
                new ResultPrinter("Disponibilità - DOPO"));
        System.out.println("Ferie ora registrate: " + smm.getCurrentStaffMember().getHolidays());
        System.out.println("Giorni ferie ancora disponibili: " + smm.getCurrentStaffMember().getNumberOfDaysOff());
        System.out.println();
    }

    @Test
    @Order(3)
    public void testGetStatistics() {
        System.out.println("\n=== TEST 3: Statistiche Dipendente ===\n");

        System.out.println("Il proprietario, per valutare un lavoratore occasionale, visualizza:");
        System.out.println("  - Ruoli coperti in eventi precedenti");
        System.out.println("  - Note dagli eventi a cui ha lavorato");
        System.out.println("  - Totale giorni di disponibilità forniti\n");

        User proprietario = User.load("Robert");
        UserManager um = cr.getUserManager();
        um.setCurrentUser(proprietario);
        assertTrue(um.getCurrentUser().isOwner());

        StaffMemberManager smm = cr.getStaffMemberManager();

        StaffMember stefaniaBassi = StaffMember.load(User.load("Stefania").getId());
        assertNotNull(stefaniaBassi);
        Pair<List<Role>, List<Paragraph>> toCheck = smm.getStatistics(stefaniaBassi);
        assertNotNull(toCheck);

        System.out.println("Statistiche di Stefania Bassi:");
        System.out.println("Ruoli svolti:");
        for (Role r : toCheck.getKey()) {
            System.out.println("  " + r);
        }
        System.out.println();

        System.out.println("Note sugli eventi frequentati:");
        List<Paragraph> notesAndMore = toCheck.getValue();
        for (int i = 0; i < notesAndMore.size() - 1; i++) {
            System.out.println(notesAndMore.get(i) + "\n");
        }

        System.out.println("Totale disponibilità: " + notesAndMore.get(notesAndMore.size() - 1).getText() + " giorni" + "\n");
    }

}