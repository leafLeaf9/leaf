package com.leaf.service;

import com.leaf.entity.dto.CqHttpEvent;

public interface MiHoYoService {
    void bindMiHoYoCookie(CqHttpEvent event);

    String doSign(String cookie);
}
