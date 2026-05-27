package com.github.houbb.opencc4j.support.segment.impl;

import com.github.houbb.heaven.support.instance.impl.Instances;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import com.github.houbb.opencc4j.support.datamap.impl.DataMapChains;
import com.github.houbb.opencc4j.support.datamap.impl.DataMaps;
import com.github.houbb.opencc4j.support.segment.Segment;

/**
 * 分词工具类
 * @author binbin.hou
 * @since 1.4.0
 */
public final class Segments {

    private Segments() {
    }

    /**
     * 直接拆分为单个字符
     * @return 分词实现
     * @since 1.4.0
     */
    public static Segment chars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 花瓣分词
     * @return 实现
     * @since 0.1.5
     */
    public static Segment huaBan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 快速向前算法
     * @return 算法
     * @since 0.1.5
     */
    public static Segment fastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 快速向前算法-中国台湾
     * @return 算法
     * @since 1.7.0
     */
    public static Segment twFastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 默认分词形式
     * 1. 调整为使用 fast-forward
     * @return 默认分词
     * @since 1.4.0
     */
    public static Segment defaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 默认分词形式
     * 1. 调整为使用 fast-forward
     * @param dataMap 数据集合
     * @return 默认分词
     * @since 1.9.0
     */
    public static Segment dataMapFastForward(final IDataMap dataMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 香港快速策略
     * @return 结果
     * @since 1.12.0
     */
    public static Segment hkFastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 香港快速策略
     * @return 结果
     * @since 1.12.0
     */
    public static Segment hkSelfFastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 标准繁体与日文
     * @return 结果
     * @since 1.13.0
     */
    public static Segment jpSelfFastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 简体=》标准繁体=》日文
     * @return 结果
     * @since 1.13.0
     */
    public static Segment jpFastForward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
