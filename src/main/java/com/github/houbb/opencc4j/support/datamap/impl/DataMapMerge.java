package com.github.houbb.opencc4j.support.datamap.impl;

import com.github.houbb.opencc4j.support.data.impl.DataUtil;
import com.github.houbb.opencc4j.support.datamap.IDataMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 抽象数据数据 map 接口-数据简单的 merge 合并
 *
 * @author binbin.hou
 * @since 1.12.0
 */
public class DataMapMerge extends AbstractDataMap {

    private final List<IDataMap> dataMaps;

    public DataMapMerge(List<IDataMap> dataMaps) {
        this.dataMaps = dataMaps;
    }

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
