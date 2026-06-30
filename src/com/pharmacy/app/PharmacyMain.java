package com.pharmacy.app;
import com.pharmacy.service.*;
import java.util.Scanner;
import java.sql.Date;

public class PharmacyMain { 
private static PharmacyService pharmacyService; 
public static void main(String[] args) { 
pharmacyService = new PharmacyService(); 
Scanner sc = new Scanner(System.in); 
System.out.println("--- Pharmacy Console ---"); 

// TEST 1: Attempt to issue when out of stock 
try { 
boolean r = pharmacyService.issuePrescription(
	    "MED1002",
	    "Dr. Kaur",
	    10,
	    new Date(0)
	);
System.out.println(r ? "ISSUED" : "FAILED"); 
} catch(Exception e) { System.out.println(e); } 


// TEST 2: Successful issue 
try { 
boolean r =pharmacyService.issuePrescription("MED1001","Patient A",20, new java.sql.Date(System.currentTimeMillis())); 
System.out.println(r ? "ISSUED" : "FAILED"); 
} catch(Exception e) { System.out.println(e); } 


// TEST 3: Cancel prescription 
try { 
boolean r = 
pharmacyService.cancelPrescription(130001); 
System.out.println(r ? "CANCELLED" : "FAILED"); 
} catch(Exception e) { System.out.println(e); } 
sc.close(); 
} 
}