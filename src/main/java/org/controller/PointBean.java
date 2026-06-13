package org.controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletResponse;

import org.exception.ValidationException;
import org.repository.ResultRepository;
import org.service.PointChecker;
import org.entity.ResultEntity;

import java.io.Serializable;
import java.util.List;

@Named("pointBean")
@SessionScoped
public class PointBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private Double x;
    private Double y;
    private Double r;
    private String clientTime;

    @Inject
    private PointChecker pointCheckerService;

    @Inject
    private ResultRepository repository;

    @PostConstruct
    public void init() {
        x = 0.0;
        y = 0.0;
        r = 3.0;



    public void checkPoint() {
        try {
            if (x == null || y == null || r == null) {
                sendBadRequest("Все поля должны быть заполнены");
                return;
            }

            ResultEntity result = pointCheckerService.process(x, y, r, clientTime);

            addMessage(FacesMessage.SEVERITY_INFO,
                    "Result",
                    "Point " + (result.isHit() ? "Hit" : "Miss") + " in area");

        } catch (ValidationException e) {
            sendBadRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendInternalError("Something goes wrong...");
        }
    }

    public List<ResultEntity> getResults() {
        return repository.findAll();
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(severity, summary, detail));
    }

    public void clearResults() {
        try {
            pointCheckerService.clearResults();

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Successful", "History cleared successfully!"));

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "Could not clear the browsing history"));
        }
    }

    private void sendBadRequest(String message) {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400


        addMessage(FacesMessage.SEVERITY_ERROR, "Validation Error", message);
    }

    private void sendInternalError(String message) {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // 500
        addMessage(FacesMessage.SEVERITY_ERROR, "Something went wrong on our side", message);
    }


    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public Double getY() {
        return y;
    }

    public void setY(Double y) {
        this.y = y;
    }

    public Double getR() {
        return r;
    }

    public void setR(Double r) {
        this.r = r;
    }

    public String getClientTime() {
        return clientTime;
    }

    public void setClientTime(String clientTime) {
        this.clientTime = clientTime;
    }
}
