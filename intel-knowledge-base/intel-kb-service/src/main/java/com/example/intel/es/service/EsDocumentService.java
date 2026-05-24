package com.example.intel.es.service;

import com.example.intel.es.constant.EsIndexConstant;
import com.example.intel.es.dto.IntelEsDocDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.xcontent.XContentType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 新增、更新、批量写入文档
 */
@Service
@Slf4j
public class EsDocumentService {
    @Resource
    private RestHighLevelClient restHighLevelClient;

    @Resource
    private ObjectMapper objectMapper;

    /**
     * 推送单条情报到ES
     */
    public boolean pushOne(IntelEsDocDTO docDTO) {
        try {
            IndexRequest request = new IndexRequest(EsIndexConstant.INTEL_INFO_INDEX);

            // 指定文档ID，建议用数据库主键
            request.id(String.valueOf(docDTO.getId()));

            String json = objectMapper.writeValueAsString(docDTO);
            request.source(json, XContentType.JSON);

            IndexResponse response = restHighLevelClient.index(request, RequestOptions.DEFAULT);

            log.info("推送ES成功，docId={}, result={}", docDTO.getId(), response.getResult());
            return true;
        } catch (Exception e) {
            log.error("推送ES失败，docId={}", docDTO.getId(), e);
            return false;
        }
    }

    /**
     * 批量推送
     */
    public boolean pushBatch(List<IntelEsDocDTO> docList) {
        if (docList == null || docList.isEmpty()) {
            return true;
        }

        try {
            BulkRequest bulkRequest = new BulkRequest();

            for (IntelEsDocDTO doc : docList) {
                IndexRequest request = new IndexRequest(EsIndexConstant.INTEL_INFO_INDEX);
                request.id(String.valueOf(doc.getId()));
                request.source(objectMapper.writeValueAsString(doc), XContentType.JSON);
                bulkRequest.add(request);
            }

            BulkResponse response = restHighLevelClient.bulk(bulkRequest, RequestOptions.DEFAULT);

            if (response.hasFailures()) {
                log.error("批量推送ES部分失败: {}", response.buildFailureMessage());
                return false;
            }

            log.info("批量推送ES成功，数量={}", docList.size());
            return true;
        } catch (Exception e) {
            log.error("批量推送ES失败", e);
            return false;
        }
    }
}
