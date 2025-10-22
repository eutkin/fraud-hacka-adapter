package com.github.eutkin.sakuga.transform;

import com.github.eutkin.sakuga.Request;
import jakarta.inject.Singleton;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Singleton
public class DefaultTransformer implements Transformer {

    @Override
    public Map<String, Object> transform(Request in) {

        final var out = new HashMap<String, Object>();
        out.put("id", UUID.randomUUID().toString());
        out.put("transaction_id", in.transaction_id());
        out.put("timestamp", in.timestamp());
        out.put("sender_account", in.sender_account());
        out.put("receiver_account", in.receiver_account());
        out.put("amount", in.amount());
        out.put("transaction_type", in.transaction_type());
        out.put("merchant_category", in.merchant_category());
        out.put("location", in.location());
        out.put("device_used", in.device_used());
        out.put("payment_channel", in.payment_channel());
        out.put("ip_address", in.ip_address());
        out.put("device_hash", in.device_hash());
        return out;
    }
}
