package org.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.repository.ResultRepository;
import org.entity.ResultEntity;

@ApplicationScoped
public class PointChecker implements IPointCheckerService {
    private final HitChecker hitChecker = new HitChecker();
    private final PointValidator pointValidator = new PointValidator();

    @Inject
    private ResultRepository repository;

    @Transactional
    @Override
    public ResultEntity process(double x, double y, double r, String clientTime) {

        pointValidator.validate(x, y, r);
        boolean hit = hitChecker.check(x, y, r);

        ResultEntity entity = new ResultEntity(x, y, r, hit, clientTime);
        repository.save(entity);

        return entity;
    }

    @Transactional
    public void clearResults() {
        repository.deleteAll();
    }

}