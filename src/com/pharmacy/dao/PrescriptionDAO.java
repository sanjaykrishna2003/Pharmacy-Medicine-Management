package com.pharmacy.dao;

import java.sql.*;
import java.util.*;

import com.pharmacy.bean.Prescription;
import com.pharmacy.util.DBUtil;

public class PrescriptionDAO {
	
public int generatePrescriptionID()
{
	Connection con=DBUtil.getDBConnection();
		String query="select NVL(MAX(prescription_id),130000)+1 from prescription_tbl";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1);
			}
	}catch(Exception e)
		{
		e.printStackTrace();
		}
		return -1;
}
public boolean recordPrescription(Prescription pres)
{
	Connection con=DBUtil.getDBConnection();
	String query="insert into prescription_tbl values(?,?,?,?,?,?)";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,pres.getPrescriptionID());
		ps.setString(2,pres.getMedicineId());
		ps.setString(3,pres.getPatientName());
		ps.setInt(4,pres.getQuantity());
		ps.setDate(5,pres.getPrescribedDate());
		ps.setString(6,pres.getStatus());
		int row=ps.executeUpdate();
		if(row>=1)
		{
			return true;
		}
	}catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
public boolean cancelPrescription(int prescriptionID)
{
	Connection con=DBUtil.getDBConnection();
	String query="update prescription_tbl set status=? where prescription_id=?";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,"cancelled");
		ps.setInt(2,prescriptionID);
		int row=ps.executeUpdate();
		if(row>=1)
		{
			return true;
		}}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}

public List<String> getPrescription(String medicineID)
{
	Connection con=DBUtil.getDBConnection();
	String query="select status from Prescription_tbl where medicine_id=? AND status='active'";
	List<String> status=new ArrayList<>();
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,medicineID);
		ResultSet rs=ps.executeQuery();
		
		while(rs.next())
		{
			status.add(rs.getString(1));
		}
			
		}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return status;
}
public Prescription getPrescriptionDetail(int prescriptionID)
{
	Connection con=DBUtil.getDBConnection();
	String query="select * from Prescription_tbl where prescription_ID=?";

	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,prescriptionID);
		ResultSet rs=ps.executeQuery();
		Prescription pres=new Prescription();
		if(rs.next())
		{
			pres.setPrescriptionID(prescriptionID);
			pres.setMedicineId(rs.getString(2));
			pres.setPatientName(rs.getString(3));
			pres.setQuantity(rs.getInt(4));
			pres.setPrescribedDate(rs.getDate(5));
			pres.setStatus(rs.getString(6));
		  return pres;	
		}
			
		}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}

}
