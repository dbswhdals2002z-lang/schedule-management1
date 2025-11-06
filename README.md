## API 명세서 

본 문서는 일정 관리 애플리케이션의 백엔드 API 엔드포인트 및 사용법을 정의합니다.

**기본 URL**: `http://localhost:8080/schedules`
**데이터 형식**: JSON
**인증/인가**: 모든 일정 수정 및 삭제 요청 시, 요청 바디에 포함된 `비밀번호`를 검증합니다.
**공통 응답**: 성공 시 HTTP 상태 코드 `200 OK` 또는 `201 Created`를 반환하며, 실패 시 `4xx` 또는 `5xx` 상태 코드와 에러 메시지를 반환합니다.

---

### 1. 일정 생성 (POST /schedules)

새로운 일정 정보를 등록합니다.

*   **엔드포인트**: `/schedules`
*   **HTTP 메소드**: `POST`

#### 요청 (Request), 응답(Response)
### Request Body

| 필드명    | 타입    | 필수 | 설명 |
|-----------|---------|------|-------|
| title     | String  | Y    | 일정 제목 |
| contents  | String  | Y    | 일정 내용 |
| author    | String  | Y    | 작성자 이름 |
| password  | String  | Y    | 일정 비밀번호 (응답에는 포함되지 않음) |

Request JSON Example:
{
"title": "일정 테스트",
"contents": "테스트 일정 내용입니다",
"author": "홍길동",
"password": "1234"
}




### Response Body

| 필드명    | 타입    | 설명 |
|-----------|---------|-------|
| id        | Long    | 일정 ID |
| title     | String  | 일정 제목 |
| contents  | String  | 일정 내용 |
| author    | String  | 작성자 |
| createdAt | String  | 생성 시간 |
| updatedAt | String  | 수정 시간 |

Response JSON Example:
{
"id": 1,
"title": "일정 테스트",
"contents": "테스트 일정 내용입니다",
"author": "홍길동",
"createdAt": "2025-01-21T10:00:00",
"updatedAt": "2025-01-21T10:00:00"
}


![erd_schedule.png](../../../../Downloads/erd_schedule.png)