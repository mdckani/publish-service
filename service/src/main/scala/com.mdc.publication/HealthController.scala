package com.mdc.publication

import org.springframework.web.bind.annotation.{GetMapping, RestController}

@RestController
class HealthController {
  @GetMapping(Array("api/health"))
  def health(): String = "ok"
}
