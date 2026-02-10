package org.practice.componentScanAnnotation;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = "org.practice.componentScanAnnotation")
public class AppConfig {

}
