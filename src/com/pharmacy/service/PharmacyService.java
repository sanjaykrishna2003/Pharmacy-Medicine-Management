package com.pharmacy.service;
import com.pharmacy.util.DBUtil;
import com.pharmacy.util.*;
import com.pharmacy.bean.Medicine;
import com.pharmacy.bean.Prescription;
import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.dao.PrescriptionDAO;
import com.pharmacy.util.ActivePrescriptionException;
import com.pharmacy.util.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;
public class PharmacyService {
public Medicine viewMedicineDetails(String medicineID)
{
	Medicine med=new Medicine();
	med=new MedicineDAO().findMedicine(medicineID);
	return med;
}
public List<Medicine> viewAllMedicines()
{
	List<Medicine> med= new MedicineDAO().viewAllMedicines();
	return med;
}
public boolean addNewMedicine(Medicine med)
{
	Date today = new Date(System.currentTimeMillis());

	if(med.getExpiryDate().after(today)) {
	if( med.getBatchNo()!=null && !med.getBatchNo().isEmpty()&& med.getTotalStock()>0 && med.getName()!=null && !med.getName().isEmpty())
	{
		Medicine m = new MedicineDAO().findMedicine(med.getMedicineId());

		if(m != null)
		{
		    return false;
		}
		boolean bool=new MedicineDAO().insertMedicine(med);
		return bool;
	}}
	return false;
}
public boolean removeMedicine(String medicineID) throws ActivePrescriptionException
{
      List<String> pres=new PrescriptionDAO().getPrescription(medicineID);
	if(!pres.isEmpty())
	{
		throw new ActivePrescriptionException();
	}
	else {
		boolean bool=new MedicineDAO().deleteMedicine(medicineID);
		return bool;
	}
	
}
public boolean issuePrescription(String medicineID,String patientName,int quantity,Date prescribedDate)throws ValidationException, OutofStockException
{ 
	Connection con = DBUtil.getDBConnection();

	
	try {
		con.setAutoCommit(false);
	if(!medicineID.isEmpty()&& !patientName.isEmpty()&& quantity>0 && prescribedDate!=null)
	{
		Medicine med=new MedicineDAO().findMedicine(medicineID);

		if(med!=null)
		{
			
			 Date expireDate = med.getExpiryDate();
			 if(expireDate.before(prescribedDate))
			 {
			     throw new ValidationException();
			 }
				if(quantity<=med.getAvailableStock())
				{   
					int avail=med.getAvailableStock()-quantity;
					int id=new PrescriptionDAO().generatePrescriptionID();
					boolean bool=new MedicineDAO().updateAvailableStock(medicineID, avail);
					Prescription pres=new Prescription();
					pres.setMedicineId(medicineID);
					pres.setPatientName(patientName);
					pres.setPrescribedDate(prescribedDate);
					pres.setPrescriptionID(id);
					pres.setQuantity(quantity);
					pres.setStatus("ISSUED");
					boolean bool1=new PrescriptionDAO().recordPrescription(pres);
					if(bool && bool1)
					{
					    con.commit();
					    return true;
					}

					con.rollback();
					return false;
					  
				}
				else
				{
					throw new OutofStockException();
				}
			}
			else {
				throw new ValidationException();
			}
		
	}
	else {
		throw new ValidationException();
	}
	
	}
	catch(SQLException e)
	{
		try
	    {
	        con.rollback();
	    }
	    catch(SQLException ex)
	    {
	        ex.printStackTrace();
	    }
	
	}finally
	{
	    try
	    {
	        con.setAutoCommit(true);
	    }
	    catch(SQLException ex)
	    {
	        ex.printStackTrace();
	    }
	}
	return false;
}

public boolean cancelPrescription(int prescriptionID) throws ValidationException
{
	Connection con = DBUtil.getDBConnection();

	

	try {
		con.setAutoCommit(false);
		if(prescriptionID>0)
			{
			Prescription pres=new Prescription();
			pres=new PrescriptionDAO().getPrescriptionDetail(prescriptionID);
			if(pres!= null)
			{//
				Medicine med=new MedicineDAO().findMedicine(pres.getMedicineId());
				int avail=pres.getQuantity()+med.getAvailableStock();
				boolean bool=new MedicineDAO().updateAvailableStock(pres.getMedicineId(), avail);
				boolean bool1=new PrescriptionDAO().cancelPrescription(prescriptionID);
				if(bool && bool1)
				{
				    con.commit();
				    return true;
				}

				con.rollback();
			
			}else
			{
			    throw new ValidationException();
			}
	}else
	{
	    throw new ValidationException();
	}}
		catch(SQLException e){
			try {
		        con.rollback();
		    } catch (SQLException ex) {
		        ex.printStackTrace();
		    }
		    
		}
		finally
		{
			try {
		        con.setAutoCommit(true);
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
	}
	return false;
	}

}

