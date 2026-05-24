CREATE TABLE `intel_info`
(
    `id`             BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `intel_no`       VARCHAR(64)  NOT NULL COMMENT '情报编号',
    `title`          VARCHAR(500) NOT NULL COMMENT '标题',
    `summary`        VARCHAR(2000) DEFAULT NULL COMMENT '摘要',
    `content`        LONGTEXT COMMENT '正文内容',
    `source_id`      BIGINT        DEFAULT NULL COMMENT '来源ID',
    `publish_time`   DATETIME      DEFAULT NULL COMMENT '发布时间',
    `author`         VARCHAR(128)  DEFAULT NULL COMMENT '作者',
    `region`         VARCHAR(128)  DEFAULT NULL COMMENT '地区',
    `language`       VARCHAR(32)   DEFAULT 'zh' COMMENT '语言',
    `status`         TINYINT       DEFAULT 1 COMMENT '状态 1有效 0无效',
    `segment_status` TINYINT       DEFAULT 0 COMMENT '是否已分段 0否 1是',
    `vector_status`  TINYINT       DEFAULT 0 COMMENT '是否已向量化 0否 1是',
    `delete_flag`    TINYINT       DEFAULT 0 COMMENT '删除标志 0未删 1已删',
    `create_time`    DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`    DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_intel_no` (`intel_no`),
    KEY `idx_source_id` (`source_id`),
    KEY `idx_publish_time` (`publish_time`),
    KEY `idx_status` (`status`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='情报表';


CREATE TABLE `intel_tag`
(
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `tag_code`    VARCHAR(64)  NOT NULL COMMENT '标签编码',
    `tag_name`    VARCHAR(128) NOT NULL COMMENT '标签名称',
    `tag_type`    VARCHAR(64)  DEFAULT NULL COMMENT '标签类型',
    `parent_id`   BIGINT       DEFAULT NULL COMMENT '父标签ID',
    `sort_num`    INT          DEFAULT 0 COMMENT '排序号',
    `status`      TINYINT      DEFAULT 1 COMMENT '状态 1有效 0无效',
    `remark`      VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tag_code` (`tag_code`),
    KEY `idx_tag_name` (`tag_name`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='标签表';


CREATE TABLE `intel_source`
(
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `source_code` VARCHAR(64)  NOT NULL COMMENT '来源编码',
    `source_name` VARCHAR(200) NOT NULL COMMENT '来源名称',
    `source_type` VARCHAR(64)  DEFAULT NULL COMMENT '来源类型',
    `source_url`  VARCHAR(500) DEFAULT NULL COMMENT '来源地址',
    `status`      TINYINT      DEFAULT 1 COMMENT '状态 1有效 0无效',
    `remark`      VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_source_code` (`source_code`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='情报来源表';


CREATE TABLE `intel_segment`
(
    `id`              BIGINT   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `intel_id`        BIGINT   NOT NULL COMMENT '情报ID',
    `segment_no`      INT      NOT NULL COMMENT '分段序号',
    `segment_text`    LONGTEXT NOT NULL COMMENT '分段内容',
    `start_offset`    INT          DEFAULT NULL COMMENT '起始位置',
    `end_offset`      INT          DEFAULT NULL COMMENT '结束位置',
    `char_count`      INT          DEFAULT NULL COMMENT '字符数',
    `token_count`     INT          DEFAULT NULL COMMENT 'token数',
    `vector_id`       VARCHAR(128) DEFAULT NULL COMMENT 'Milvus向量ID',
    `collection_name` VARCHAR(128) DEFAULT NULL COMMENT 'Milvus集合名',
    `embedding_model` VARCHAR(128) DEFAULT NULL COMMENT '向量模型',
    `vector_status`   TINYINT      DEFAULT 0 COMMENT '向量状态 0未入库 1已入库',
    `create_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_intel_segment_no` (`intel_id`, `segment_no`),
    KEY `idx_intel_id` (`intel_id`),
    KEY `idx_vector_id` (`vector_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='情报分段表';


CREATE TABLE `intel_search_log`
(
    `id`           BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `search_no`    VARCHAR(64)   NOT NULL COMMENT '搜索流水号',
    `user_id`      VARCHAR(64) DEFAULT NULL COMMENT '用户ID',
    `query_text`   VARCHAR(1000) NOT NULL COMMENT '搜索词',
    `query_type`   VARCHAR(32) DEFAULT NULL COMMENT '查询类型 keyword/vector/hybrid',
    `top_k`        INT         DEFAULT NULL COMMENT '返回条数',
    `result_count` INT         DEFAULT 0 COMMENT '结果数',
    `cost_ms`      BIGINT      DEFAULT NULL COMMENT '耗时毫秒',
    `search_time`  DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '搜索时间',
    `create_time`  DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_search_no` (`search_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_search_time` (`search_time`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='搜索日志表';


CREATE TABLE `intel_qa_record`
(
    `id`                BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `qa_no`             VARCHAR(64) NOT NULL COMMENT '问答流水号',
    `user_id`           VARCHAR(64)  DEFAULT NULL COMMENT '用户ID',
    `session_id`        VARCHAR(64)  DEFAULT NULL COMMENT '会话ID',
    `question`          TEXT        NOT NULL COMMENT '用户问题',
    `rewrite_question`  TEXT COMMENT '改写后的问题',
    `search_query`      TEXT COMMENT '检索查询词',
    `retrieved_doc_ids` TEXT COMMENT '召回文档ID列表',
    `answer_content`    LONGTEXT COMMENT 'AI回答内容',
    `model_name`        VARCHAR(128) DEFAULT NULL COMMENT '模型名称',
    `prompt_template`   VARCHAR(128) DEFAULT NULL COMMENT '提示词模板',
    `cost_ms`           BIGINT       DEFAULT NULL COMMENT '耗时毫秒',
    `status`            TINYINT      DEFAULT 1 COMMENT '状态 1成功 0失败',
    `create_time`       DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_qa_no` (`qa_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_session_id` (`session_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='AI问答记录表';


CREATE TABLE `intel_info_tag_rel`
(
    `id`          BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `intel_id`    BIGINT NOT NULL COMMENT '情报ID',
    `tag_id`      BIGINT NOT NULL COMMENT '标签ID',
    `tag_source`  VARCHAR(32) DEFAULT 'manual' COMMENT '标签来源 manual/ai/rule',
    `create_time` DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_intel_tag` (`intel_id`, `tag_id`),
    KEY `idx_intel_id` (`intel_id`),
    KEY `idx_tag_id` (`tag_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='情报标签关联表';


CREATE TABLE sys_constant_info
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    const_type       VARCHAR(64)   NOT NULL COMMENT '常量分类编码，如 intel_status、source_type',
    const_type_name  VARCHAR(100)  NULL COMMENT '常量分类名称',
    const_code       VARCHAR(64)   NOT NULL COMMENT '常量项编码',
    const_name       VARCHAR(200)  NOT NULL COMMENT '常量项名称',
    const_value      VARCHAR(500)  NULL COMMENT '常量项值',
    sort_no          INT      DEFAULT 0 COMMENT '排序号，越小越靠前',
    status           TINYINT  DEFAULT 1 COMMENT '状态：1启用，0停用',
    system_flag      TINYINT  DEFAULT 1 COMMENT '是否系统内置：1是，0否',
    color            VARCHAR(32)   NULL COMMENT '展示颜色，可用于前端标签色',
    ext_json         VARCHAR(1000) NULL COMMENT '扩展信息JSON',
    remark           VARCHAR(500)  NULL COMMENT '备注',
    create_user_id   BIGINT        NULL COMMENT '创建人ID',
    create_user_name VARCHAR(100)  NULL COMMENT '创建人姓名',
    create_time      DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_user_id   BIGINT        NULL COMMENT '修改人ID',
    update_user_name VARCHAR(100)  NULL COMMENT '修改人姓名',
    update_time      DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    deleted          TINYINT  DEFAULT 0 COMMENT '逻辑删除：0否，1是'
) COMMENT ='系统常量信息表';


INSERT INTO sys_constant_info
(const_type, const_type_name, const_code, const_name, const_value, sort_no, status, system_flag, remark)
VALUES
    ('intel_status', '情报状态', '1', '有效', '1', 1, 1, 1, '情报有效状态'),
    ('intel_status', '情报状态', '0', '无效', '0', 2, 1, 1, '情报无效状态'),

    ('vector_status', '向量化状态', '0', '未处理', '0', 1, 1, 1, '向量未处理'),
    ('vector_status', '向量化状态', '2', '处理中', '2', 2, 1, 1, '向量处理中'),
    ('vector_status', '向量化状态', '1', '已完成', '1', 3, 1, 1, '向量已完成'),
    ('vector_status', '向量化状态', '3', '失败', '3', 4, 1, 1, '向量处理失败'),

    ('source_type', '来源类型', 'WEB', '网站来源', 'WEB', 1, 1, 1, '网站'),
    ('source_type', '来源类型', 'FILE', '文件导入', 'FILE', 2, 1, 1, '文件'),
    ('source_type', '来源类型', 'MANUAL', '人工录入', 'MANUAL', 3, 1, 1, '人工'),

    ('language', '语言类型', 'zh', '中文', 'zh', 1, 1, 1, '中文'),
    ('language', '语言类型', 'en', '英文', 'en', 2, 1, 1, '英文');






