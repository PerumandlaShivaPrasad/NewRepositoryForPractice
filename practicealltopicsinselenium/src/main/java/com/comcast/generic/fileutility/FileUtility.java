package com.comcast.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
    public String getDataFromPropertiesFile(String keys) throws IOException {
    	FileInputStream file = new FileInputStream("./configureAppdata/Commondata.properties");
    	Properties prop = new Properties();
    	prop.load(file);
    	String data = prop.getProperty(keys);
    	return data;
    }
}
