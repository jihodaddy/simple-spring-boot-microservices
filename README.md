# Simple Spring Boot Microservices

Spring Boot를 사용하여 구축된 간단한 마이크로서비스 프로젝트입니다.

## 서비스 구성

*   **api-gateway**: 마이크로서비스의 진입점 역할을 하는 API 게이트웨이입니다.
*   **config-server**: 다른 서비스들의 설정을 중앙에서 관리하는 설정 서버입니다.
*   **department-service**: 부서 정보를 관리하는 서비스입니다.
*   **employee-service**: 직원 정보를 관리하는 서비스입니다.
*   **service-registry**: 다른 서비스들이 등록되고 서로를 찾을 수 있도록 하는 서비스 레지스트리 (Eureka) 입니다.

## 기술 스택

*   Spring Boot
*   Spring Cloud Gateway
*   Spring Cloud Config Server
*   Spring Cloud Netflix Eureka
*   Docker Compose

## 실행 방법

Docker Compose를 사용하여 모든 서비스를 한 번에 실행할 수 있습니다.

```bash
docker-compose up -d
```