package com.pharmacy.util;
import java.sql.*;
public class OutofStockException extends Exception {
	public String toString()
	{
		return "Invalid Prescription due to out of Stock";
	}
}
