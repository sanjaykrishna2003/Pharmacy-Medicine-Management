package com.pharmacy.bean;
import java.sql.*;
import java.sql.Date;
import java.util.*;
public class Medicine {
private String medicineId;
private String name;
private String batchNo;
private int totalStock;
private int availableStock;
private Date expiryDate;
public Medicine(String medicineId,String name,String batchNo,int totalStock,int availableStock,Date expiryDate)
{
	this.medicineId = medicineId;
	this.name = name;
	this.batchNo = batchNo;
	this.totalStock = totalStock;
	this.availableStock = availableStock;
	this.expiryDate = expiryDate;
}
public Medicine() {

}
public String getMedicineId() {
	return medicineId;
}
public void setMedicineId(String medicineId) {
	this.medicineId = medicineId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getBatchNo() {
	return batchNo;
}
public void setBatchNo(String batchNo) {
	this.batchNo = batchNo;
}
public int getTotalStock() {
	return totalStock;
}
public void setTotalStock(int totalStock) {
	this.totalStock = totalStock;
}
public int getAvailableStock() {
	return availableStock;
}
public void setAvailableStock(int availableStock) {
	this.availableStock = availableStock;
}
public Date getExpiryDate() {
	return expiryDate;
}
public void setExpiryDate(Date expiryDate) {
	this.expiryDate = expiryDate;
}

}
