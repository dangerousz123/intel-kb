package com.example.intel.web.controller;

import com.example.intel.es.service.EsDocumentService;
import com.example.intel.es.service.EsIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/es/index")
@RequiredArgsConstructor
public class EsIndexController {

    private final EsIndexService esIndexService;
    @Autowired
    private EsDocumentService esDocumentService;

    @PostMapping("/create")
    public String createIndex() {
        boolean success = esIndexService.createIntelIndex();
        return success ? "创建成功" : "创建失败";
    }

}
