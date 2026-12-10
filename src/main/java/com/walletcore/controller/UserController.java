package com.walletcore.controller;

import com.walletcore.dto.request.ChangePinRequest;
import com.walletcore.dto.request.SetupPinRequest;
import com.walletcore.dto.response.PinResponse;
import com.walletcore.entity.User;
import com.walletcore.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/setup-pin")
    public ResponseEntity<PinResponse> setupPin(
            @AuthenticationPrincipal User user,
            @RequestBody SetupPinRequest request
    ) {
        userService.setupPin(user.getId(), request);
        return ResponseEntity.ok(new PinResponse(true, "Thiết lập mã PIN thành công"));
    }

    @PutMapping("/change-pin")
    public ResponseEntity<PinResponse> changePin(
            @AuthenticationPrincipal User user,
            @RequestBody ChangePinRequest request
    ) {
        userService.changePin(user.getId(), request);
        return ResponseEntity.ok(new PinResponse(true, "Đổi mã PIN thành công"));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<PinResponse> handlePinError(ResponseStatusException exception) {
        String message = exception.getReason() == null
                ? "Không thể thực hiện thao tác PIN"
                : exception.getReason();
        return ResponseEntity.status(exception.getStatusCode())
                .headers(exception.getHeaders())
                .body(new PinResponse(false, message));
    }
}
