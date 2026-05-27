package com.github.houbb.opencc4j.util;

import com.github.houbb.heaven.util.lang.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 字符工具
 * @since 1.9.1
 */
public class InnerCharUtils {

    /**
     * 解决中文少数汉字，一个字占用两个字符的问题
     *
     * https://github.com/houbb/opencc4j/issues/43
     * https://github.com/houbb/opencc4j/issues/48
     *
     * @param input 输入
     * @return 结果
     * @since 1.9.1
     */
    public static List<String> toCharList(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 兼容异体字
     * @param s 字符
     * @return 结果
     */
    public static boolean isChineseForSingle(final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
