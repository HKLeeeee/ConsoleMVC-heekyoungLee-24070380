# ConsoleMVC — S-Semi 시료 생산주문관리 시스템 PoC 1

> SampleOrderSystem 본 프로젝트의 골격이 되는 **콘솔 기반 MVC 스켈레톤** PoC.

---

## 구조 다이어그램

```
src/main/java/com/ssemi/
├── App.java                    진입점 — Controller 조립 및 기동만 담당
├── model/
│   ├── Sample.java             시료 엔티티 (재고 차감/증가, 도메인 검증)
│   ├── Order.java              주문 엔티티 (상태 전이 단일 진입점: changeStatus)
│   └── OrderStatus.java        주문 상태 열거형 (RESERVED/REJECTED/PRODUCING/CONFIRMED/RELEASE)
├── view/
│   ├── ConsoleView.java        콘솔 입출력 전담 (Scanner, System.out)
│   └── MenuInput.java          메뉴 번호 상수 + isValid() 유틸 (매직넘버 제거)
└── controller/
    └── MainController.java     메뉴 루프, 번호 라우팅, Model↔View 중개

src/test/java/com/ssemi/
├── controller/
│   └── MainControllerTest.java 메뉴 유효성·라우팅 단위 테스트
└── model/
    ├── SampleTest.java         Sample 도메인 로직 단위 테스트
    └── OrderTest.java          Order 상태 전이 단위 테스트
```

---

## 각 계층 책임

| 계층 | 책임 | 금지 사항 |
|---|---|---|
| **Model** | 도메인 엔티티, 비즈니스 규칙, 상태 전이 | `System.out`, `Scanner` 등 입출력 일체 |
| **View** | 콘솔 출력(`System.out`), 사용자 입력(`Scanner`) | 비즈니스 로직, Model 직접 수정 |
| **Controller** | 메뉴 라우팅, Model 호출, View 에 결과 전달 | 직접 콘솔 입출력 |
| **App** | View/Controller 생성 후 `run()` 호출 | 비즈니스 로직 |

---

## 메인 메뉴

```
==========================================
     S-Semi 시료 생산주문관리 시스템
==========================================
  등록 시료: 0건  |  총 재고: 0 ea
  전체 주문: 0건  |  생산대기: 0건
------------------------------------------
  [1] 시료 관리
  [2] 시료 주문 (접수)
  [3] 주문 승인/거절
  [4] 모니터링
  [5] 생산라인 조회
  [6] 출고 처리
  [0] 종료
==========================================
```

---

## 실행 방법

### 요구 환경

- Java 17 이상
- Gradle Wrapper 포함 (별도 설치 불필요)

### 테스트만 실행

```bash
./gradlew test
```

### 빌드 + 테스트 + 실행 (harness)

```bash
./run.sh
```

### 직접 실행

```bash
./gradlew run
```

---

## 상태 전이 규칙

```
RESERVED ──거절──> REJECTED  (종결)
RESERVED ──승인(재고 충분)──> CONFIRMED ──출고──> RELEASE  (종결)
RESERVED ──승인(재고 부족)──> PRODUCING ──생산완료──> CONFIRMED ──출고──> RELEASE  (종결)
```

모든 전이는 `Order.changeStatus()` 단일 메서드를 통해서만 수행한다.
허용되지 않은 전이 시도 시 `IllegalStateException`이 발생한다.

---

## 커밋 이력

| 커밋 | 설명 |
|---|---|
| `feat: MVC 패키지 구조 생성` | model 계층(Sample, Order, OrderStatus), build 설정, run.sh |
| `feat: view 계층 구현` | ConsoleView, MenuInput |
| `feat: controller 계층 + 진입점 구현` | MainController, App |
| `test: 단위 테스트 추가` | 메뉴 라우팅, Sample, Order 상태 전이 테스트 |
