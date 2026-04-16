package com.example.ruha_web.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;

import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;

import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class ShapeConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);

        ServletRegistrationBean<MessageDispatcherServlet> registration =
                new ServletRegistrationBean<>(servlet, "/ws/*");

        registration.setName("messageDispatcherServlet");

        return registration;
    }


    @Bean(name = "shape")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema shapeSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("ShapePort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://example.com/ruha_web");
        wsdl.setSchema(shapeSchema);
        return wsdl;
    }

    @Bean
    public XsdSchema shapeSchema() {
        return new SimpleXsdSchema(new ClassPathResource("ShapeApp.xsd"));
    }
}
