package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("mrbc")
public class MobileRechargeBillCalculator {
	
	double planAmount;
	double extraDataUsedGB;
	double costPerGB;
	
//	@Autowired
//	public MobileRechargeBillCalculator(double planAmount, double extraDataUsedGB, double costPerGB) {
//		System.out.println("MobileRechargeBillCalculator.MobileRechargeBillCalculator(): 3 param constructor");
//		this.planAmount = planAmount;
//		this.extraDataUsedGB = extraDataUsedGB;
//		this.costPerGB = costPerGB;
//	}
	
	
	public double generateRechargeBill() {
		double total = planAmount + (extraDataUsedGB * costPerGB);
		return total;
	}

	public void setPlanAmount(double planAmount) {
		this.planAmount = planAmount;
	}

	public void setExtraDataUsedGB(double extraDataUsedGB) {
		this.extraDataUsedGB = extraDataUsedGB;
	}

	public void setCostPerGB(double costPerGB) {
		this.costPerGB = costPerGB;
	}
	

}
