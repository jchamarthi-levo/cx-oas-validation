package ai.levo.crapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CrApiController {

    @GetMapping("/workshop/api/shop/orders/all")
    public ResponseEntity<?> getAllOrders() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/community/api/v2/coupon/validate-coupon")
    public ResponseEntity<?> validateCoupon() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/identity/api/v2/user/dashboard")
    public ResponseEntity<?> userDashboard() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/identity/api/v2/vehicle/{vehicleId}/location")
    public ResponseEntity<?> vehicleLocation(@PathVariable String vehicleId) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/identity/privacy/user_agent")
    public ResponseEntity<?> userAgent() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/workshop/api/mechanic/mechanic_report")
    public ResponseEntity<?> mechanicReport() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/workshop/api/shop/orders/{token}")
    public ResponseEntity<?> getOrder(@PathVariable String token) {
        return ResponseEntity.ok().build();
    }

    @PostMapping("/workshop/api/merchant/contact_mechanic")
    public ResponseEntity<?> contactMechanic(@RequestBody Object body) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/identity/api/v1/admin/users/find")
    public ResponseEntity<?> findUsers() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/identity/api/v2/user/videos/list_sample_videos")
    public ResponseEntity<?> listSampleVideos() {
        return ResponseEntity.ok().build();
    }
}
