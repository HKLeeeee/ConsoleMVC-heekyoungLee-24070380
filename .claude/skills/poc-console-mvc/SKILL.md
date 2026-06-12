---
name: poc-console-mvc
description: PoC 1 — 콘솔 MVC 스켈레톤 Repository 작성 가이드. MVC 골격, 패키지 구조, 콘솔 메뉴 스켈레톤을 만들거나 새 repo를 초기화할 때 반드시 사용. "MVC", "스켈레톤", "패키지 구조" 가 언급되면 이 skill을 참조할 것.
---

# PoC 1: MVC 스켈레톤 코드

## 목적 (과제 명세)

Model / Controller / View 패키지 구조와 **역할 분리 완성**.

## 완료 기준 (Definition of Done)

- [ ] `model` / `view` / `controller` 3개 패키지 + 진입점 분리
- [ ] 메인 메뉴 루프 동작 (번호 선택 → 화면 전환 → [0] 종료)
- [ ] 샘플 엔티티 1개의 등록/조회가 3계층을 관통하며 동작
- [ ] View ↛ Model 직접 수정 금지 / Model ↛ 입출력 금지 — 코드로 보장
- [ ] README.md (구조도, 계층 책임, 실행 방법)
- [ ] 실행 harness (run 스크립트 또는 빌드 task)
- [ ] Conventional Commits 형식의 단계별 커밋 이력

## 계층 책임 요약

| 계층       | 한다                               | 하지 않는다            |
| ---------- | ---------------------------------- | ---------------------- |
| Model      | 엔티티, 비즈니스 규칙, 데이터 보관 | print, 입력, 메뉴 흐름 |
| View       | 화면 출력, 입력 받기, 포매팅       | 상태 변경, 계산, 저장  |
| Controller | 메뉴 라우팅, View↔Model 중개       | 도메인 규칙 구현       |

## 권장 골격 (예: Java 기준 — 사용 언어에 맞게 치환)

```
src/main/java/
├── App.java                  // new MainController().run()
├── controller/MainController.java
├── view/ConsoleView.java     // showMenu(), readInt(), showSamples()
└── model/
    ├── Sample.java
    └── SampleRepository.java // 인메모리로 충분 (영속성은 PoC 2)
```

## 진행 순서

1. repo init + 패키지 골격 → `feat: MVC 패키지 구조 생성`
2. View(메뉴 출력/입력) → `feat: 콘솔 View 구현`
3. Model(엔티티+인메모리 저장) → `feat: Sample 모델 구현`
4. Controller(루프+라우팅) → `feat: MainController 구현`
5. 실행 검증 + README → `docs: README 작성`
