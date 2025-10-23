package com.wavemaker.qodbooster.PostQOD.service;


import com.wavemaker.qodbooster.PostQOD.model.*;
import com.wavemaker.qodbooster.PostQOD.model.RootRequest;
import com.wavemaker.qodbooster.PostQOD.model.RootResponse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Object;
import org.springframework.util.MultiValueMap;
import feign.*;

public interface PostQodService {

  /**
   * 
   * 
    * @param body RequestBody (optional)
   * @return RootResponse
   */
  @RequestLine("POST /sessions")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",  })
  RootResponse invoke(RootRequest body);

}
