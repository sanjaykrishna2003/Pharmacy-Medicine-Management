package com.pharmacy.dao;
import com.pharmacy.util.*;
import com.pharmacy.bean.*;
import java.sql.*;
import java.util.*;

import com.pharmacy.bean.Medicine;

public class MedicineDAO {
public Medicine findMedicine(String medicineID)
{
	Connection con=DBUtil.getDBConnection();
	String query="select * from medicine_tbl where medicine_id=?";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,medicineID);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			Medicine med=new Medicine();
			med.setMedicineId(rs.getString(1));
			med.setName(rs.getString(2));
			med.setBatchNo(rs.getString(3));
			med.setTotalStock(rs.getInt(4));
			med.setAvailableStock(rs.getInt(5));
			med.setExpiryDate(rs.getDate(6));
			return med;
		}
	}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;

	}
	

public List<Medicine> viewAllMedicines()
{
	Connection con=DBUtil.getDBConnection();
	String query="select * from medicine_tbl";
	List<Medicine> medlist=new ArrayList<>();
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		
		while(rs.next())
		{
		Medicine med=new Medicine();
		med.setMedicineId(rs.getString(1));
		med.setName(rs.getString(2));
		med.setBatchNo(rs.getString(3));
		med.setTotalStock(rs.getInt(4));
		med.setAvailableStock(rs.getInt(5));
		med.setExpiryDate(rs.getDate(6));
		medlist.add(med);
		
			
		}
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return medlist;
}
public boolean insertMedicine(Medicine med)
{
	
	Connection con=DBUtil.getDBConnection();
	String query="insert into medicine_tbl values(?,?,?,?,?,?)";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,med.getMedicineId());
		ps.setString(2,med.getName());
		ps.setString(3,med.getBatchNo());
		ps.setInt(4,med.getTotalStock());
		ps.setInt(5,med.getAvailableStock());
		ps.setDate(6,med.getExpiryDate());
		int out=ps.executeUpdate();
		if(out>=1)
		{
			return true;
		}
}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
		
	}

public boolean updateAvailableStock(String medicineID,int newCount)
{
	Connection con=DBUtil.getDBConnection();
	String query="update medicine_tbl set Available_Stock=? where medicine_id=?";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,newCount);
		ps.setString(2,medicineID);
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
public boolean deleteMedicine(String medicineID)
{
	Connection con=DBUtil.getDBConnection();
	String query="delete from medicine_tbl where medicine_id=?";
	try {
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,medicineID);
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
}
