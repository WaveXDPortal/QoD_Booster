package com.wavemaker.qodbooster.CreateQOD.service;


import com.wavemaker.qodbooster.CreateQOD.model.*;
import com.wavemaker.qodbooster.CreateQOD.model.RootRequest;
import com.wavemaker.qodbooster.CreateQOD.model.RootResponse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Object;
import org.springframework.util.MultiValueMap;
import feign.*;

public interface RestServiceVirtualControllerService {

  /**
   * 
   * 
    * @param body RequestBody (optional)
    * @param x_RapidAPI_Host X-RapidAPI-Host (optional)
    * @param Content_Type Content-Type (optional)
    * @param x_RapidAPI_Key X-RapidAPI-Key (optional)
   * @return RootResponse
   */
  @RequestLine("POST ")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
    "X-RapidAPI-Host: {x_RapidAPI_Host}",

    "Content-Type: {Content_Type}",

    "X-RapidAPI-Key: {x_RapidAPI_Key}"  })
  RootResponse restServiceVirtualControllerInvoke(RootRequest body, @Param("x_RapidAPI_Host") String x_RapidAPI_Host, @Param("Content_Type") String Content_Type, @Param("x_RapidAPI_Key") String x_RapidAPI_Key);

}
