# Socket JSON Product API Server (Java)

## 프로젝트 개요

이 프로젝트는 **Java ServerSocket 기반의 반이중(Socket) 통신 서버**를 직접 구현하여
JSON 형식의 요청/응답으로 **상품 CRUD 기능**을 제공하는 실습용 프로젝트입니다.

Spring 같은 웹 프레임워크를 사용하지 않고,
**소켓 + JSON + JDBC**만으로 서버 아키텍처의 기본 흐름을 이해하는 것을 목표로 합니다.

---

## 핵심 목표

* TCP `ServerSocket` 기반 서버 구현
* JSON 요청/응답 규약 직접 설계
* Controller → Service → Repository → DB 구조 이해
* 예외를 메시지(msg)로 응답하는 API 설계
* 클라이언트/서버 반이중 통신 흐름 이해

---

## 전체 구조

```
Client (Socket)
   ↓ JSON 요청
Server (MyServer)
   ↓ 요청 분기
Service (ProductService)
   ↓ 비즈니스 로직
Repository (ProductRepository)
   ↓ SQL
MySQL DB
```

---

## 통신 방식

* **반이중 통신**

  * 요청 1회 → 응답 1회
* 연결 유지 상태에서 `while(true)`로 여러 요청 처리
* 요청/응답은 **한 줄 JSON 문자열**

---

## 요청 규약 (RequestDTO)

```json
{
  "method": "get | post | delete",
  "queryString": { "id": 1 },
  "body": { "name": "바나나", "price": 1000, "qty": 10 }
}
```

### 요청 구분 기준

* `get + queryString 있음` → 상품 상세
* `get + queryString 없음` → 상품 목록
* `post` → 상품 등록
* `delete` → 상품 삭제
* `exit` → 서버 종료

---

## 응답 규약 (ResponseDTO)

```json
{
  "msg": "ok | 에러 메시지",
  "body": {}
}
```

* 성공: `"msg": "ok"`
* 실패: `"msg": "id not found"`, `"SQL Error"` 등
* 성공/실패 여부는 **HTTP 상태 코드가 아닌 msg 문자열**로 표현

---

## 구현 기능

* 상품 목록 조회
* 상품 상세 조회
* 상품 등록
* 상품 삭제
* 잘못된 요청 및 예외 처리
* `exit` 명령을 통한 서버 정상 종료

---

## 예외 처리 방식

* Repository는 결과값(1 / 0 / -1)을 반환
* Service 계층에서 결과를 해석하여 예외 발생
* Server에서 try-catch 후 예외 메시지를 JSON 응답으로 반환

---

## 사용 기술

* Java (ServerSocket, Socket)
* Gson (JSON 직렬화 / 역직렬화)
* JDBC (MySQL)
* Lombok (DTO 코드 간소화)

---

## 프로젝트를 통해 배운 점

* 소켓 통신의 흐름과 한계
* JSON 기반 API 설계 방식
* 계층 분리(Controller / Service / Repository)의 필요성
* 예외를 API 응답으로 다루는 방법
* 웹 프레임워크(Spring MVC)가 내부에서 처리해주는 역할에 대한 이해

---

## 실행 방법

1. MySQL에 `product` 테이블 생성
2. `MyServer` 실행
3. `MyClient` 실행
4. 콘솔에서 명령 입력

   * `get`
   * `get 1`
   * `post`
   * `delete 1`
   * `exit`

---

## 참고

이 프로젝트는 **학습 목적의 실습 프로젝트**이며,
웹 서버(Spring 기반)의 내부 동작을 이해하기 위한 기초 단계로 작성되었습니다.
