Spring-boot-starter-web được gọi là một "Starter" vì Spring Boot gom chúng lại thành 
một starter theo từng mục đích (web, data, security…). Khi thêm starter, Gradle/Maven sẽ 
tự kéo về các thư viện cần thiết, cấu hình mặc

Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ:
-Spring MVC: spring-web, spring-webmvc (Controller, REST, DispatcherServlet…)
+Jackson
+Validation (tuỳ phiên bản)
+Embedded server
+Logging