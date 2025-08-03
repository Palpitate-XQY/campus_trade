package com.xxqqyy.utils;

import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 通用 Bean 拷贝工具类
 */
public class BeanCopyUtils {

    private BeanCopyUtils() {}

    /**
     * 单对象拷贝
     * @param source 源对象
     * @param clazz  目标类型
     * @return 拷贝后的目标对象
     */
    public static <T> T copy(Object source, Class<T> clazz) {
        if (source == null || clazz == null) return null;
        try {
            Constructor<T> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            T target = constructor.newInstance();
            BeanUtils.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            throw new RuntimeException("Bean copy failed: " + e.getMessage(), e);
        }
    }

    /**
     * 列表对象拷贝
     * @param sourceList 源对象列表
     * @param clazz      目标类型
     * @return 拷贝后的目标对象列表
     */
    public static <S, T> List<T> copyList(List<S> sourceList, Class<T> clazz) {
        if (CollectionUtils.isEmpty(sourceList)) {
            return Collections.emptyList();
        }
        return sourceList.stream()
                .map(source -> copy(source, clazz))
                .collect(Collectors.toList());
    }
}
