package com.xxqqyy.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import org.springframework.util.Assert;

import java.nio.charset.Charset;

/**
 * Redis使用FastJson序列化（安全优化版）
 */
public class FastJsonRedisSerializer<T> implements RedisSerializer<T> {

    public static final Charset DEFAULT_CHARSET = Charset.forName("UTF-8");
    private final Class<T> clazz;

    static {
        // 关键优化：使用白名单替代全局autoType，只允许指定包/类的autoType
        ParserConfig config = ParserConfig.getGlobalInstance();
        // 1. 允许Spring Security的权限类（解决SimpleGrantedAuthority问题）
        config.addAccept("org.springframework.security.core.authority.");
        ParserConfig.getGlobalInstance().addAccept("org.springframework.security.core.authority.SimpleGrantedAuthority");
        // 2. 允许你自己的实体类包（如LoginUser、User等）
        config.addAccept("com.xxqqyy.domain.entity.");
        // 3. 如需其他类，按上述格式添加（例如java.util下的集合类，通常默认支持）
    }

    public FastJsonRedisSerializer(Class<T> clazz) {
        Assert.notNull(clazz, "Clazz must not be null");
        this.clazz = clazz;
    }

    @Override
    public byte[] serialize(T t) throws SerializationException {
        if (t == null) {
            return new byte[0];
        }
        // 序列化时写入类名（保留类型信息，确保反序列化正确）
        return JSON.toJSONString(t, SerializerFeature.WriteClassName).getBytes(DEFAULT_CHARSET);
    }

    @Override
    public T deserialize(byte[] bytes) throws SerializationException {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        String jsonStr = new String(bytes, DEFAULT_CHARSET);
        // 反序列化时根据目标类和白名单解析
        return JSON.parseObject(jsonStr, clazz);
    }
}