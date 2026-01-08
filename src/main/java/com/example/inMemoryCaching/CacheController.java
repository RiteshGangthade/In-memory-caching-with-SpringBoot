package com.example.inMemoryCaching;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentMap;

@RestController
@RequestMapping("/cache")
public class CacheController {

    @Autowired
    private  CacheManager cacheManager;

    @GetMapping
    public Map<Object, Object> viewCache() {

        Cache cache = cacheManager.getCache("products");

        if (cache == null) return Map.of();

        return (ConcurrentMap<Object, Object>) cache.getNativeCache();
    }
}
