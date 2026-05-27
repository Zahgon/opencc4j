package com.github.houbb.opencc4j.support.match.impl;

import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.opencc4j.core.ZhConvertCoreContext;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import com.github.houbb.opencc4j.support.match.ZhMatch;
import com.github.houbb.opencc4j.util.InnerCharUtils;
import java.util.List;

public abstract class AbstractZhMatch implements ZhMatch {

    protected abstract boolean doMatch(String text, List<String> chars, ZhConvertCoreContext context);

    @Override
    public boolean match(String text, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 是否为中文
     * @param charSeg 字符分割后
     * @param context 上下文
     * @return 结果
     */
    protected boolean isChinese(String charSeg, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isTraditional(String charSeg, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isSimple(String charSeg, ZhConvertCoreContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
