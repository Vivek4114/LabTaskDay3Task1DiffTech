package com.nit.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbean.MobileRechargeBillCalculator;

public class DisplayMRBC {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/appconfig.xml");
		MobileRechargeBillCalculator mr =(MobileRechargeBillCalculator) ctx.getBean("mrbc");
	    mr.setCostPerGB(25);
	    mr.setExtraDataUsedGB(4);
	    mr.setPlanAmount(299);
		double rechargeBill = mr.generateRechargeBill();
		System.out.println("richarge Bill is : " + rechargeBill);
	}
}
