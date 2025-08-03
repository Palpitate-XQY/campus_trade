package com.xxqqyy.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class PathUtils {
    public static String generate(String file){

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String dataPath = simpleDateFormat.format(new Date());

        String uuid = UUID.randomUUID().toString().replaceAll("-" , "");

        int index = file.lastIndexOf(".");

        String fileType = file.substring(index);

        return new StringBuilder().append(dataPath).append(uuid).append(fileType).toString();

    }
}