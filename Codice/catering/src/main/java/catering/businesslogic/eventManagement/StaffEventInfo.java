package catering.businesslogic.eventManagement;

import catering.businesslogic.staffManagement.*;
import catering.persistence.*;

import java.time.LocalDate;
import java.util.*;
import java.sql.*;


public class StaffEventInfo{

    private int eventId;
    private int numberOfServers;
    private int numberOfKitchenStaff;
    private ArrayList<ContactedStaff> contactedStaff = new ArrayList<ContactedStaff>();
    private ArrayList<Role> roles = new ArrayList<Role>();

    public StaffEventInfo(){
        
    }

    public int getEventId(){
        return eventId;
    }

    public int getNumberOfServers(){
        return this.numberOfServers;
    }
    public int getNumberOfKitchenStaff(){
        return this.numberOfKitchenStaff;
    }

    //roles
    public ArrayList<Role> getRoles(){
        return this.roles;
    }
    public Role getRole(int index){
       return this.roles.get(index);
    }
    
    public void setRole(int index, Role role){
        if(!(role.isCook() && roles.get(index).isCook() || role.isServer() && roles.get(index).isServer())){
            if(role.isCook()){
                numberOfServers--;
                numberOfKitchenStaff++;
            }
            else{
                numberOfServers++;
                numberOfKitchenStaff--;
            }
        }

        roles.set(index, role);
    }

    public void addRole(Role role){
        if(role.isCook()){
            numberOfKitchenStaff++;
        }
        else{
            numberOfServers++;
        }

        roles.add(role);
    }
    
    public void deleteRole(int index){
        if(roles.get(index).isCook()){
            numberOfKitchenStaff--;
        }
        else{
            numberOfServers--;
        }

        roles.remove(index);
    }
    //cont staff
    public ArrayList<ContactedStaff> getContactedStaffs(){
        return contactedStaff;
    }

    public ContactedStaff getContactedStaff(int index){
        return contactedStaff.get(index);
    }

    public void addContactedStaff(ContactedStaff cont){
        this.contactedStaff.add(cont); 
    }
    
    public void deleteContactedStaff(int index){
        this.contactedStaff.remove(index);
    }
    public void setEndDateContactedStaff(int index,LocalDate endDate){
        contactedStaff.get(index).setEndDate(endDate);
    }
    public void setPositionContactedStaff(int index,String position){
        contactedStaff.get(index).setPosition(position);
    }

    public void setNumberOfServers(int i){
        numberOfServers = i;
    }
    public void setNumberOfKitchenStaff(int i){
        numberOfKitchenStaff = i;
    }

    public boolean containsStaffMember(StaffMember staffMember){
        for(Role r: roles){
            if(r.getContact().equals(staffMember))
                return true;
        }
        return false;
    }

    public List<Role> getRoleStaffMember(StaffMember staffMember){
        List<Role> toRet = new ArrayList<>();
        for(Role r: roles){
            if(r.getContact().equals(staffMember))
                toRet.add(r);
        }
        return toRet;
    }


    /** DATABASE OPERATIONS */

    public static StaffEventInfo load(int id){
        String query = "SELECT eventId, numberOfServers, numberOfKitchenStaff FROM StaffEventInfos WHERE eventId = ?";
        StaffEventInfo ret = new StaffEventInfo();
        PersistenceManager.executeQuery(query, new ResultHandler(){
            public void handle(ResultSet rs) throws SQLException{
                ret.eventId = rs.getInt("eventId");
                ret.numberOfServers = rs.getInt("numberOfServers");
                ret.numberOfKitchenStaff = rs.getInt("numberOfKitchenStaff");
                
                ret.contactedStaff = ContactedStaff.load(id);
                ret.roles = Role.load(id);
            }
        }, id);

        return ret;
    }


    public static void updateNumberOfServers(StaffEventInfo staffEventInfo,int i){
        String query = "UPDATE StaffEventInfos SET `numberOfServers` = ? WHERE `eventId` = ?";
        PersistenceManager.executeUpdate(query,i,staffEventInfo.eventId);
    }
    public static void updateNumberOfKitchenStaff(StaffEventInfo staffEventInfo,int i){
        String query = "UPDATE StaffEventInfos SET `numberOfKitchenStaff` = ? WHERE `eventId` = ?";
        PersistenceManager.executeUpdate(query,i,staffEventInfo.eventId);
    }

    public static void updateModifiedRole(StaffEventInfo staffEventInfo, int index,Role role){
        String query = "UPDATE Roles SET `position` = ?, `kitchen` = ?, `staffMemberId` = ?, `eventId` = ? WHERE `eventId` = ? AND `staffMemberId` = ?";
        PersistenceManager.executeUpdate(query,role.getPosition(), role.getKitchen(), role.getContactId(), role.getEventId(), role.getEventId(), role.getContactId());
    }
    public static void updateAddedRole(StaffEventInfo staffEventInfo,Role role){
        String query = "INSERT INTO Roles(position, kitchen, staffMemberId, eventId ) VALUES (?, ?, ?, ?)";
        PersistenceManager.executeUpdate(query, role.getPosition(),role.getKitchen() ,role.getContactId(), role.getEventId());
    }
    public static void updateDeletedRole(StaffEventInfo staffEventInfo,int index){
        String query = "DELETE FROM Roles WHERE `eventId` = ? AND `staffMemberId` = ?";
        Role toDelete = staffEventInfo.getRole(index);
        PersistenceManager.executeUpdate(query,toDelete.getEventId(),toDelete.getContactId());
    }

    public static void updateAddedContactedStaff(StaffEventInfo staffEventInfo,ContactedStaff cont){
        String query = "INSERT INTO ContactedStaffs(dateRequest, dateEnd, position, eventId , contactId) VALUES (?, ?, ?, ?, ?)";
        PersistenceManager.executeUpdate(query, cont.getRequestDate(), cont.getEndDate(), cont.getPosition(), cont.getEventId(), cont.getContactId());
    }
    public static void updateDeleteContactedStaff(StaffEventInfo staffEventInfo,int index){
        String query = "DELETE FROM ContactedStaffs WHERE `eventId` = ? AND `contactId` = ?";
        ContactedStaff toDelete = staffEventInfo.getContactedStaff(index);
        PersistenceManager.executeUpdate(query,toDelete.getEventId(),toDelete.getContactId());
    }
    public static void updateEndDateContactedStaff(StaffEventInfo staffEventInfo, int index, LocalDate endDate){
        String query = "UPDATE ContactedStaffs SET `dateEnd` = ? WHERE `eventId` = ? AND `contactId` = ?";
        ContactedStaff toUpdate = staffEventInfo.getContactedStaff(index);
        PersistenceManager.executeUpdate(query, endDate, toUpdate.getEventId(), toUpdate.getContactId());
    }
    public static void updatePositionContactedStaff(StaffEventInfo staffEventInfo, int index, String position){
        String query = "UPDATE ContactedStaffs SET `position` = ? WHERE `eventId` = ? AND `contactId` = ?";
        ContactedStaff toUpdate = staffEventInfo.getContactedStaff(index);
        PersistenceManager.executeUpdate(query, position, toUpdate.getEventId(), toUpdate.getContactId());
    }
}