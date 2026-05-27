package com.github.houbb.opencc4j.core.impl;

import com.github.houbb.heaven.util.guava.Guavas;
import com.github.houbb.heaven.util.lang.CharUtil;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.heaven.util.util.CollectionUtil;
import com.github.houbb.opencc4j.core.ZhConvertCore;
import com.github.houbb.opencc4j.core.ZhConvertCoreContext;
import com.github.houbb.opencc4j.support.convert.context.impl.DefaultUnitConvertContext;
import com.github.houbb.opencc4j.support.convert.core.UnitConvert;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import com.github.houbb.opencc4j.support.segment.Segment;
import com.github.houbb.opencc4j.util.InnerCharUtils;
import java.util.List;
import java.util.Map;

/**
 * 抽象实现类
 * @since 1.10.0
 */
public class ZhConvertCoreDefault implements ZhConvertCore {

    @Override
    public String toSimple(String original, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toTraditional(String original, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> simpleList(String original, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> traditionalList(String original, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSimple(char c, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSimple(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsSimple(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraditional(char c, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraditional(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsTraditional(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isChinese(char c, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isChinese(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsChinese(String charOrPhrase, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> toSimple(char c, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> toTraditional(char c, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 指定转换
     * @param original 原始字符串
     * @param context 上下文
     * @param phraseData 词组数据
     * @param charData 单个字数据
     * @return 转换后的结果
     * @since 1.10.0
     */
    protected String convert(final String original, final ZhConvertCoreContext context, final Map<String, List<String>> phraseData, final Map<String, List<String>> charData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
