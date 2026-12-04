
package com.fundoo.notes.service;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/*
 * Class Name  : RedisService
 * Description : Defines Redis storage operations.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */

public interface RedisService {

    // Handles save.
    void save(String key, Object value, Duration duration);

    // Handles get.
    Object get(String key);

    // Handles delete.
    void delete(String key);

    // Handles exists.
    boolean exists(String key);

    // Handles set expiry.
    void setExpiry(String key, long timeout, TimeUnit unit);
}

