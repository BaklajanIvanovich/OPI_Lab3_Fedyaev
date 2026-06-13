package org.service;
import org.entity.ResultEntity;

public interface IPointCheckerService {

    ResultEntity process(double x, double y, double r, String localTime);

}
