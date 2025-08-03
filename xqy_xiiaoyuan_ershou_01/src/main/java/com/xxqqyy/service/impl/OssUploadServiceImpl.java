package com.xxqqyy.service.impl;

import com.google.gson.Gson;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.service.UploadService;
import com.xxqqyy.utils.PathUtils;
import lombok.Data;
import org.omg.CORBA.SystemException;

import org.springframework.boot.context.properties.ConfigurationProperties;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Data
@Service
@ConfigurationProperties(prefix ="oss")
public class OssUploadServiceImpl implements UploadService {

    private String accessKey;
    private String secretKey;
    private String bucket;
    @Override
    public ApiResponse  uploadImg(MultipartFile img) {
        // 判断文件类型
        if (!img.getOriginalFilename().endsWith(".png") ) {
            return ApiResponse.fail(ErrorCode.FILE_NAME_ERROR, "文件名错误，请上传png格式的图片");
        }
        //如果判断通过上传oss
        String filePath = PathUtils.generate(img.getOriginalFilename());

        String url=uploadOss(img,filePath);    // 2099/3/25/wwwwaada.png
        return ApiResponse.success(url);
    }

    private String uploadOss(MultipartFile file , String filePath) {
        //构造一个带指定 Region 对象的配置类
        Configuration cfg = new Configuration(Region.autoRegion());
        cfg.resumableUploadAPIVersion = Configuration.ResumableUploadAPIVersion.V2;// 指定分片上传版本
        //...其他参数参考类注释

        UploadManager uploadManager = new UploadManager(cfg);
        //...生成上传凭证，然后准备上传
//        String accessKey = "E_TNDM1Zb2LrZhooKwtugGXtlyPLSPPU-hbBa1a8";
//        String secretKey = "0ANlxl99NpiofTeayC9uTEVhpyM7Dzz7HtJXqUS_";
//        String bucket = "xqy-blog";

        //默认不指定key的情况下，以文件内容的hash值作为文件名
        String key = filePath;

        try {
//            byte[] uploadBytes = "hello qiniu cloud".getBytes("utf-8");
//            ByteArrayInputStream byteInputStream=new ByteArrayInputStream(uploadBytes);
            InputStream inputStream = file.getInputStream();

            Auth auth = Auth.create(accessKey , secretKey);
            String upToken = auth.uploadToken(bucket);

            try {
                Response response = uploadManager.put(inputStream , key , upToken , null , null);
                //解析上传成功的结果
                DefaultPutRet putRet = new Gson().fromJson(response.bodyString() , DefaultPutRet.class);
                System.out.println(putRet.key);
                System.out.println(putRet.hash);
                return "http://szop4r3ql.hb-bkt.clouddn.com/"+key;
            } catch (QiniuException ex) {
                ex.printStackTrace();
                if ( ex.response != null ) {
                    System.err.println(ex.response);

                    try {
                        String body = ex.response.toString();
                        System.err.println(body);
                    } catch (Exception ignored) {
                    }
                }
            }
        } catch (Exception ex) {
            //ignore
            ex.printStackTrace();
        }
        return "111";
    }
}