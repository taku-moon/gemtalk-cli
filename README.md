# GemTalk - CLI

> **Google Gemini API**를 활용하여 제작된 **콘솔 기반 대화형 챗봇 애플리케이션**

---

## 프로젝트 개요

GemTalk은 단순한 API 호출 예제를 넘어, 객체지향적 설계(OOP)를 기반으로 한 구조적 아키텍처와 대화 맥락 유지(Chat Memory) 및 JSON 직렬화/역직렬화(Gson)를 활용한 효율적 데이터 처리 방식을 함께 구현한 프로젝트입니다.

### 1) 객체지향적 설계 (OOP)

- 역할별 클래스로 책임을 명확히 분리
- 구조적이고 확장 가능한 코드 기반
- 유지보수성과 재사용성을 높여 클린 아키텍처 지향

### 2) 대화 맥락 유지 (Chat Memory)

- 이전 대화 내용을 기억하여 자연스러운 문맥 기반 응답 제공
- 사용자의 발화 의도를 이해하고 일관성 있는 대화 흐름 유지

### 3) JSON 직렬화/역직렬화 (Gson)

- Gson 라이브러리를 활용한 API 요청/응답 자동 변환
- 명확한 데이터 구조 정의로 통신 안정성 및 효율성 향상

---

## 라이브러리

| 라이브러리                       | 용도                      |
|-----------------------------|-------------------------|
| `java.net.http`             | HTTP 요청 전송 (Java 11 내장) |
| `com.google.code.gson:gson` | JSON 직렬화/역직렬화           |

---

## 환경 변수 설정

| 환경 변수            | 설명               | 예시                                                                                         |
|------------------|------------------|--------------------------------------------------------------------------------------------|
| `GEMINI_API_URL` | Gemini API 엔드포인트 | `https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent` |
| `GEMINI_API_KEY` | Gemini API 키     | `AIza...`                                                                                  |

---

## 기술 스택

- **Language**: Java 21
- **Runtime**: JVM (Console Application)
- **API**: Google Gemini API
- **Library**: Gson (JSON 직렬화/역직렬화)
- **Core Module**: Java HttpClient (HTTP 통신)

---

## 실행 예시

```
>> 챗봇 구동 시작 <<
대화를 종료하려면 'exit'를 입력하세요.
🤖 질문을 입력해주세요: 안녕!
💬 AI: 안녕하세요! 만나서 반가워요.
🤖 질문을 입력해주세요: 오늘 날씨 어때?
💬 AI: 오늘은 맑고 따뜻한 날씨예요.
🤖 질문을 입력해주세요: exit
>> 챗봇 구동 종료 <<
프로그램이 안전하게 종료되었습니다.
```

