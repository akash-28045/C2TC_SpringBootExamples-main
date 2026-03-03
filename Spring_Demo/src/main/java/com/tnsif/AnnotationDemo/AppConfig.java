
package com.tnsif.AnnotationDemo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "project.demo")
public class AppConfig {

}
