package com.springcore.SpEL;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("spel")
public class spel {
	@Value("#{22+11}")
	public int x;
	@Value("#{T(java.lang.Math).PI}")
	public double y;
	@Value("#{T(java.lang.Math).sqrt(25)}")
	public int z;
	
	
	public int getZ() {
		return z;
	}
	//creating object 
	@Value("#{new String('ADI')}")
public String a;

	/**
 * @return the a
 */
public String getA() {
	return a;
}


/**
 * @param a the a to set
 */
public void setA(String a) {
	this.a = a;
}


	/**
	 * @param z the z to set
	 */
	public void setZ(int z) {
		this.z = z;
	}


	public int getX() {
		return x;
	}

	
	public void setX(int x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}


	@Override
	public String toString() {
		return "spel [x=" + x + ", y=" + y + ", z=" + z + ", a=" + a + "]";
	}




	}

