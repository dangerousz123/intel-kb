package com.example.intel.es.service;

import com.example.intel.es.constant.EsIndexConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.client.indices.GetIndexResponse;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.xcontent.XContentType;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;


/**
 * 创建/删除索引
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class EsIndexService {

    private final RestHighLevelClient client;

    /**
     * 判断索引是否存在
     */
    public boolean existsIndex(String indexName) {
        try {
            GetIndexRequest request = new GetIndexRequest(indexName);
            return client.indices().exists(request, RequestOptions.DEFAULT);
        } catch (Exception e) {
            log.error("判断ES索引是否存在异常，indexName={}", indexName, e);
            throw new RuntimeException("判断ES索引是否存在失败");
        }
    }

    /**
     * 查询索引信息
     */
    public GetIndexResponse getIndex(String indexName) {
        try {
            GetIndexRequest request = new GetIndexRequest(indexName);
            return client.indices().get(request, RequestOptions.DEFAULT);
        } catch (Exception e) {
            log.error("查询ES索引信息异常，indexName={}", indexName, e);
            throw new RuntimeException("查询ES索引信息失败");
        }
    }

    /**
     * 创建情报索引
     */
    public boolean createIntelIndex() {
        return createIntelIndex(EsIndexConstant.INTEL_INFO_INDEX);
    }

    /**
     * 创建指定索引
     */
    public boolean createIntelIndex(String indexName) {
        try {
            if (existsIndex(indexName)) {
                log.info("ES索引已存在，无需重复创建，indexName={}", indexName);
                return true;
            }

            CreateIndexRequest request = new CreateIndexRequest(indexName);

            request.settings(Settings.builder()
                    .put("number_of_shards", EsIndexConstant.DEFAULT_NUMBER_OF_SHARDS)
                    .put("number_of_replicas", EsIndexConstant.DEFAULT_NUMBER_OF_REPLICAS)
            );

            String mappingJson = loadMappingJson("es/mapping/intel-info-mapping.json");
            request.mapping(mappingJson, XContentType.JSON);

            CreateIndexResponse response = client.indices().create(request, RequestOptions.DEFAULT);
            return response.isAcknowledged() && response.isShardsAcknowledged();
        } catch (Exception e) {
            log.error("创建ES索引异常，indexName={}", indexName, e);
            throw new RuntimeException("创建ES索引失败", e);
        }
    }

    /**
     * 删除索引
     */
    public boolean deleteIndex(String indexName) {
        try {
            if (!existsIndex(indexName)) {
                log.info("ES索引不存在，无需删除，indexName={}", indexName);
                return true;
            }

            DeleteIndexRequest request = new DeleteIndexRequest(indexName);
            return client.indices().delete(request, RequestOptions.DEFAULT).isAcknowledged();
        } catch (Exception e) {
            log.error("删除ES索引异常，indexName={}", indexName, e);
            throw new RuntimeException("删除ES索引失败");
        }
    }

    /**
     * 加载mapping文件
     * @param path
     * @return
     */
    private String loadMappingJson(String path) {
        try (InputStream inputStream = new ClassPathResource(path).getInputStream()) {
            byte[] bytes = inputStream.readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("读取ES mapping文件失败，path=" + path, e);
        }
    }

}
