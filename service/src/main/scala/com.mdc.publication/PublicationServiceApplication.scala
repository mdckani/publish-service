package com.mdc.publication

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
class PublicationServiceApplication

object PublicationServiceApplication {
  def main(args: Array[String]): Unit =
    SpringApplication.run(classOf[PublicationServiceApplication], args: _*)
}
