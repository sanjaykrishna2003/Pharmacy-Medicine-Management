package com.pharmacy.bean;
import java.sql.*;
import java.sql.Date;
import java.util.*;
public class Prescription {
private int prescriptionID;
private String medicineId;
private String patientName;
private int quantity;
private Date prescribedDate;
private String status;
public Prescription(int prescriptionID,String medicineId,String patientName,int quantity,Date prescribedDate,String status)
{
	this.prescriptionID = prescriptionID;
	this.medicineId = medicineId;
	this.patientName = patientName;
	this.quantity = quantity;
	this.prescribedDate = prescribedDate;
	this.status = status;
	
}
public Prescription() {

}
public int getPrescriptionID() {
	return prescriptionID;
}
public void setPrescriptionID(int prescriptionID) {
	this.prescriptionID = prescriptionID;
}
public String getMedicineId() {
	return medicineId;
}
public void setMedicineId(String medicineId) {
	this.medicineId = medicineId;
}
public String getPatientName() {
	return patientName;
}
public void setPatientName(String patientName) {
	this.patientName = patientName;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public Date getPrescribedDate() {
	return prescribedDate;
}
public void setPrescribedDate(Date prescribedDate) {
	this.prescribedDate = prescribedDate;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}
