package com.github.houbb.opencc4j.support.datamap.impl;

import com.github.houbb.heaven.util.io.StreamUtil;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.heaven.util.util.CollectionUtil;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import java.util.*;

/**
 * 抽象数据数据 map 接口
 *
 * @author binbin.hou
 * @since 1.8.0
 */
public abstract class AbstractDataMap implements IDataMap {

    /**
     * 繁体字符
     */
    private volatile Set<String> tSet = new HashSet<>();

    /**
     * 简体字符
     */
    private volatile Set<String> sSet = new HashSet<>();

    // 当今大陆习惯使用简体，所以人们对繁体比较敏感
    // 为了便于拓展，暂时不写死。不做提前生成，降低初始化耗时，换来一定的灵活性。
    // 把所有的繁体放在里面，其他的中文但不是繁体认为是简体。
    @Override
    public synchronized Set<String> tChars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized Set<String> sChars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 字符添加到集合中
     * @param resultSet 结果集合
     * @param charOrPhraseCollection 字符或者是词组集合
     */
    protected void addCharToSet(Set<String> resultSet, Collection<String> charOrPhraseCollection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 字符添加到集合中
     * @param resultSet 结果集合
     * @param charOrPhrase 字符或者是词组
     */
    protected void addCharToSet(Set<String> resultSet, String charOrPhrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
