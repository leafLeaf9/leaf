package com.leaf.service;

import com.leaf.entity.dto.ChiralCarbonCaptchaDTO;
import com.leaf.entity.query.ChiralCarbonCaptchaQuery;

/**
 * @author leaf <woxigsd@gmail.com>
 * @date 2022/12/03
 */

public interface ChiralCarbonCaptchaService {

	ChiralCarbonCaptchaDTO getChiralCarbonCaptcha(ChiralCarbonCaptchaQuery query);
}
