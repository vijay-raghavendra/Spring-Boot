package com.aim2code.caching.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class cacheInspectionService {

    @Autowired
    public CacheManager cacheManager;

    public void printCacheContents(String cacheName)
    {
        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null)
        {
            System.out.println("Contents of cache " + cacheName + ":"+ Objects.requireNonNull(cache.getNativeCache().toString()));
        }
        else {
            System.out.println("Cache with name " + cacheName + " not found.");
        }
    }
}
