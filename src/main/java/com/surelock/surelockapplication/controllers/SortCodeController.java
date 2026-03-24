package com.surelock.surelockapplication.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SortCodeController {
    @Value("${sort_code}")
    private String sortCode;

    @GetMapping(value="/sortCode")
    public String getSortCode(){
        return sortCode;
    }
}
