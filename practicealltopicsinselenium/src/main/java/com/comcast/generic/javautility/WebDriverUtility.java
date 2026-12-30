package com.comcast.generic.javautility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class WebDriverUtility {
       public static int getRandomNumber(int num) {
    	   Random ran = new Random();
    	   int randomNumber = ran.nextInt(num);
    	   return randomNumber;
       }
       public static String getTodayDate() {
    	   Date date = new Date();
    	   SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
    	   String todayDate = sim.format(date);
    	   return todayDate;
       }
       public static String getAfterDate() {
    	   Date date = new Date();
    	   SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
    	   String todayDate = sim.format(date);
    	   Calendar cal = sim.getCalendar();
    	   cal.add(Calendar.DAY_OF_MONTH,60);
    	   String afterDate = sim.format(cal.getTime());
    	   return afterDate;
       }
//       public static void main(String args[]) {
//    	   System.out.println(getRandomNumber(1000));
//    	   System.out.println(getTodayDate());
//    	   System.out.println(getAfterDate());
//       }
}
