package com.github.houbb.opencc4j.support.datamap.impl;

import com.github.houbb.heaven.annotation.ThreadSafe;
import com.github.houbb.opencc4j.support.data.Data;
import com.github.houbb.opencc4j.support.data.impl.DataUtil;
import com.github.houbb.opencc4j.support.data.impl.hk.HkTSCharSelfData;
import com.github.houbb.opencc4j.support.data.impl.jp.JpSTCharSelfData;
import com.github.houbb.opencc4j.support.data.impl.jp.JpTSCharReverseSelfData;
import com.github.houbb.opencc4j.support.data.impl.jp.JpTSShinjitaiCharSelfData;
import com.github.houbb.opencc4j.support.data.impl.jp.JpTSShinjitaiPhrasesSelfData;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 中国日本自身数据 map 接口
 *
 * @author binbin.hou
 * @since 1.13.0
 */
@ThreadSafe
public class DataMapJpSelf extends AbstractDataMap {

    @Override
    public Map<String, List<String>> tsPhrase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<String>> tsChar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<String>> stPhrase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<String>> stChar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
