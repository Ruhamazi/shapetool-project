package com.example.ruha_web.endpoint;

import com.example.ruha_web.service.ShapeService;

import com.example.ruha_web.*;



import org.springframework.ws.server.endpoint.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@Endpoint
public class ShapeEndPoint {

    private static final String NAMESPACE_URI = "http://example.com/ruha_web";

    @Autowired
    private ShapeService service;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CircleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse circleArea(@RequestPayload CircleAreaRequest request) {

        CircleAreaResponse response = new CircleAreaResponse();
        response.setArea(service.circleArea(request.getRadius()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SquareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse squareArea(@RequestPayload SquareAreaRequest request) {

        SquareAreaResponse response = new SquareAreaResponse();
        response.setArea(service.squareArea(request.getSide()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse rectangleArea(@RequestPayload RectangleAreaRequest request) {

        RectangleAreaResponse response = new RectangleAreaResponse();
        response.setArea(
                service.rectangleArea(request.getLength(), request.getWidth())
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "TriangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse triangleArea(@RequestPayload TriangleAreaRequest request) {

        TriangleAreaResponse response = new TriangleAreaResponse();
        response.setArea(
                service.triangleArea(request.getBase(), request.getHeight())
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ParallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse parallelogramArea(@RequestPayload ParallelogramAreaRequest request) {

        ParallelogramAreaResponse response = new ParallelogramAreaResponse();
        response.setArea(
                service.parallelogramArea(request.getBase(), request.getHeight())
        );
        return response;
    }
}
