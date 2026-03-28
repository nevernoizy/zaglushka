package com.example.demo.controllers;

import com.example.demo.models.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.UUID;

@RestController
public class JsonController {

    @PostMapping("/json")
    public ResponseEntity<?> processRequest(
            @RequestParam(name = "action") String action,
            @RequestBody JSONmodel request) {

        // 1. Сразу обновляем UUID и время
        request.setUuid(UUID.randomUUID().toString());
        request.setLastUpdate(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        // 2. Обработка добавления (ADD)
        if ("add".equalsIgnoreCase(action)) {
            AddData addData = request.getAdd();
            if (addData == null) {
                return ResponseEntity.badRequest().body("Отсутствуют данные в поле 'add'");
            }

            // Ищем тикер в списке info.tickers
            TickerData targetTicker = request.getInfo().getTickers().stream()
                    .filter(t -> t.getTicker().equals(addData.getName()))
                    .findFirst()
                    .orElse(null);

            // Если тикера нет — создаем новый
            if (targetTicker == null) {
                targetTicker = new TickerData();
                targetTicker.setTicker(addData.getName());
                targetTicker.setAlerts(new ArrayList<>());
                request.getInfo().getTickers().add(targetTicker);
            }

            // Добавляем алерт
            Alert newAlert = new Alert();
            newAlert.setTimeFrame(addData.getTimeFrame());
            newAlert.setPercent(addData.getPercent());
            targetTicker.getAlerts().add(newAlert);

            return prepareResponse(request);
        }

        // 3. Обработка удаления (DELETE)
        if ("delete".equalsIgnoreCase(action)) {
            DeleteData delData = request.getDelete();
            if (delData == null) {
                return ResponseEntity.badRequest().body("Отсутствуют данные в поле 'delete'");
            }

            // Ищем тикер
            TickerData targetTicker = request.getInfo().getTickers().stream()
                    .filter(t -> t.getTicker().equals(delData.getTickerName()))
                    .findFirst()
                    .orElse(null);

            if (targetTicker == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Передан некорректный тикер");
            }

            // Проверяем индекс алерта
            int index = delData.getAlertIndex();
            if (index < 0 || index >= targetTicker.getAlerts().size()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Передан некорректный индекс оповещения");
            }

            targetTicker.getAlerts().remove(index);
            return prepareResponse(request);
        }

        ErrorResponse error = new ErrorResponse("Передан некорректный action - " + action);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST) // Статус 400
                .body(error);
    }


    private ResponseEntity<JSONmodel> prepareResponse(JSONmodel request) {
        request.setAdd(null);
        request.setDelete(null);
        return ResponseEntity.ok(request);
    }
}
