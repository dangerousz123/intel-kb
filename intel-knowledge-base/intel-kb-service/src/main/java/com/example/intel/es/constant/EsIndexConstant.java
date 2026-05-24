package com.example.intel.es.constant;

/**
 * 索引名、字段名常量
 */
public final class EsIndexConstant {

    private EsIndexConstant() {
    }

    /**
     * 情报索引名称
     */
    public static final String INTEL_INFO_INDEX = "intel_info";

    /**
     * 分片、副本
     */
    public static final int DEFAULT_NUMBER_OF_SHARDS = 1;
    public static final int DEFAULT_NUMBER_OF_REPLICAS = 0;
}
