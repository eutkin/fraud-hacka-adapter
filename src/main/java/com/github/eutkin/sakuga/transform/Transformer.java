package com.github.eutkin.sakuga.transform;

import com.github.eutkin.sakuga.Request;

import java.util.Map;

public interface Transformer {
    Map<String, Object> transform(Request in);
}
