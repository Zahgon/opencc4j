package com.github.houbb.opencc4j.support.segment.trie;

import com.github.houbb.heaven.annotation.ThreadSafe;
import com.github.houbb.heaven.util.guava.Guavas;
import com.github.houbb.nlp.common.dfa.tree.impl.AbstractTrieTreeMap;
import com.github.houbb.opencc4j.support.data.impl.OpenccDatas;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * 中国台湾 trie tree
 *
 * <p> project: pinyin-DefaultPinyinTrieMap </p>
 * <p> create on 2020/2/7 17:39 </p>
 *
 * @author binbin.hou
 * @since 1.7.0
 */
@ThreadSafe
public class TwOpenccTrieTreeMap extends AbstractTrieTreeMap {

    /**
     * 内部 map
     *
     * @since 0.1.5
     */
    private static volatile Map innerWordMap = Guavas.newHashMap();

    @Override
    protected Map getStaticVolatileMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Collection<String> getWordCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
