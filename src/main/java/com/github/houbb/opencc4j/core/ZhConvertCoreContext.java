package com.github.houbb.opencc4j.core;

import com.github.houbb.opencc4j.support.chars.ZhChar;
import com.github.houbb.opencc4j.support.convert.core.UnitConvert;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import com.github.houbb.opencc4j.support.match.ZhMatch;
import com.github.houbb.opencc4j.support.segment.Segment;

/**
 * 转换上下文
 *
 * @author houbinbin
 * @since 1.10.0
 */
public class ZhConvertCoreContext {

    /**
     * 指定分词实现
     */
    private Segment segment;

    /**
     * 数据集合实现
     */
    private IDataMap dataMap;

    /**
     * 单个转换实现
     */
    private UnitConvert unitConvert;

    /**
     * 中文字符策略
     */
    private ZhChar zhChars;

    /**
     * 是否为简体
     * @since 1.11.0
     */
    private ZhMatch isSimpleMatch;

    /**
     * 是否为繁体
     * @since 1.11.0
     */
    private ZhMatch isTraditionalMatch;

    public static ZhConvertCoreContext newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Segment segment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext segment(Segment segment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IDataMap dataMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext dataMap(IDataMap dataMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnitConvert unitConvert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext unitConvert(UnitConvert unitConvert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhChar zhChars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext zhChars(ZhChar zhChars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhMatch isSimpleMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext isSimpleMatch(ZhMatch isSimpleMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhMatch isTraditionalMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZhConvertCoreContext isTraditionalMatch(ZhMatch isTraditionalMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
