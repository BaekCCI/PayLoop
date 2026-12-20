# 경조사 관리 앱 UI — 디자인 시스템

토스(Toss) 디자인 기준. 라이트/다크 모드 모두 포함.

> 출처: `https://claude.ai/artifact/FZjhArqPKG29DnGRaadbHM` ("경조사 관리 앱 UI — 디자인 시스템" 아트보드). 이전 정리본보다 역할별 토큰이 더 세분화된 최신 버전으로, 이 문서가 기존 `docs/design-system.md`를 대체한다.

## 1. Color

### Light

| 토큰 | 값 | 용도 |
|---|---|---|
| Primary | `#3182F6` | CTA, FAB, 활성 탭/아이콘, 링크 |
| On Primary | `#FFFFFF` | Primary 위 텍스트/아이콘 |
| 받은 금액(Income) | `#1B64DA` / bg `#E8F3FF` | 받음 금액 텍스트 / weak 배경 |
| 보낸 금액(Expense) | `#E42939` / bg `#FFEEEE` | 보낸 금액 텍스트 / weak 배경 |
| Ink (본문/제목) | `#191F28` | 본문, 제목 텍스트 |
| Muted (보조 텍스트) | `#8B95A1` | 보조 텍스트, 비활성 아이콘 |
| Gray Chip 텍스트 | `#4E5968` | 회색 카테고리 뱃지 텍스트 |
| Border (기본) | `#E5E8EB` | 카드/입력 보더 — 가장 많이 쓰이는 기본 보더 |
| Divider (연한 구분선) | `#F2F4F6` | 하단 CTA 영역 등 더 약하게 나눌 때의 구분선 (화면 배경색과 동일) |
| Focus / Selected 보더 | `#3182F6`, 1~2px | 선택된 항목, 포커스된 입력 필드 아웃라인 |
| Surface Bg (화면 배경) | `#F2F4F6` | 화면 배경, 회색 칩 배경 |
| Card Bg | `#FFFFFF` | 카드, 바텀시트, 다이얼로그 배경 |
| Input Bg | `#F9FAFB` | 입력 필드 배경(비포커스) |
| Placeholder | `#B0B8C1` | Placeholder 텍스트 |
| Dark Card (강조 카드/리본) | `#191F28` (텍스트 `#FFFFFF`) | 요약 카드, 선택된 세그먼트/칩 |
| Scrim | `rgba(0,0,0,0.4)` | 바텀시트/다이얼로그 딤 처리 |

### Dark

| 토큰 | 값 | 용도 |
|---|---|---|
| Primary | `#3182F6` | 변경 없음 |
| On Primary | `#FFFFFF` | Primary 위 텍스트/아이콘 |
| 받은 금액(Income) | `#5B9DFF` / bg `#15233A` | 받음 금액 텍스트 / weak 배경 |
| 보낸 금액(Expense) | `#FF6B6F` / bg `#3A1B1E` | 보낸 금액 텍스트 / weak 배경 |
| Ink (본문/제목) | `#F0F2F5` | 본문, 제목 텍스트 |
| Muted (보조 텍스트) | `#9AA4B2` | 보조 텍스트, 비활성 아이콘 |
| Gray Chip 텍스트 | `#C3C9D1` | 회색 카테고리 뱃지 텍스트 |
| Border (기본) | `#2E323A` | 카드/입력 보더 |
| Divider (연한 구분선) | `#101114` | 화면 배경과 동일한 톤의 연한 구분선 |
| Focus / Selected 보더 | `#3182F6`, 1~2px | 선택된 항목, 포커스된 입력 필드 아웃라인 |
| Surface Bg (화면 배경) | `#101114` | 화면 배경 |
| Chip Bg | `#2A2D33` | 회색 칩 배경 |
| Card Bg | `#1C1F24` | 카드, 바텀시트, 다이얼로그 배경 |
| Input Bg | `#17191C` | 입력 필드 배경(비포커스) |
| Placeholder | `#5B6472` | Placeholder 텍스트 |
| 강조 카드/리본(Elevated) | `#242830` (텍스트 `#FFFFFF`) | 요약 카드 — 화면 배경보다 한 단계 밝은 표면 |
| 선택된 세그먼트/칩 | `#3182F6` (텍스트 `#FFFFFF`) | 라이트의 잉크 필(`#191F28`) 대체 |
| Scrim | `rgba(0,0,0,0.4)` | 변경 없음 |

## 2. Typography

폰트: `'Noto Sans KR','IBM Plex Sans',system-ui,-apple-system,sans-serif`

| 역할 | 크기 | 두께 / tracking | 용도 |
|---|---|---|---|
| Display (화면 타이틀 h1) | 30sp | Bold(700) / -0.4sp | 각 화면 최상단 타이틀 |
| Hero 금액 (최상단 요약) | 36sp | Bold(700) / -0.5sp | 홈/요약 화면 최상단 큰 금액 |
| 금액 강조 — 대 (상세 합계) | 32sp | Bold(700) / -0.4sp | 상세 화면의 합계 금액 |
| 금액 강조 — 중 (미리보기/보조) | 22sp | Bold(700) / 0 | 미리보기·보조 금액 |
| 금액 강조 — 소 (목록/인라인) | 19sp | Bold(700) / -0.2sp | 리스트/인라인 금액 숫자 |
| 카드/리스트 1차 텍스트 | 15sp | SemiBold(600) / 0 | 카드 제목, 리스트 1차 텍스트 |
| Title (사람 이름 등) | 18sp | Bold(700) / 0 | 사람 이름 등 강조 타이틀 |
| 본문 | 14sp | Regular~Medium / 0 | 본문 텍스트 |
| 폼 라벨 | 13sp | SemiBold(600), Muted 컬러 / 0 | 입력 필드 라벨 |
| 보조/캡션 | 12sp | Regular, Muted 컬러 / 0 | 날짜, 캡션 |
| Micro (칩/뱃지) | 11sp | SemiBold(600) / 0 | 칩/뱃지 텍스트 |

## 3. Radius (Shape)

역할별로 값을 1개씩만 고정(모호함 방지).

| 토큰 | 값 | 적용 |
|---|---|---|
| Pill (Full) | 9999dp | 칩, FAB, 뱃지, 선택된 세그먼트 |
| Dialog / Sheet | 20dp | 중앙 다이얼로그, 바텀시트 상단 |
| Card — Large | 18dp | 상세/요약 카드 (행사·사람·기록 상세) |
| CTA Button | 16dp | 화면 하단 primary 버튼 |
| Card — List | 14dp | 리스트 아이템 카드 (AllPeople 등) |
| Input / Segment | 12dp | 입력 필드, 세그먼트 옵션, 작은 카드 |
| Compact Button | 10dp | 작은 버튼, 드롭다운 옵션 행 |

## 4. Spacing / Layout

| 토큰 | 값 |
|---|---|
| 화면 좌우 여백 | 20dp (모달류 16dp) |
| 카드 패딩 — Large | 20dp |
| 카드 패딩 — List | 14~16dp |
| Hero 카드 패딩 | 24dp |
| 리스트 아이템 간격 | 10dp |
| 섹션 간격 | 16~20dp |
| 상태바 높이 | 44dp |
| 하단 탭바 높이 | 83dp |
| 아트보드 기준 해상도 | 390 × 844dp |

## 4.1 Button Padding

버튼 종류별 내부 여백. radius 값과 세트로 고정.

| 버튼 종류 | Padding | Radius | 예시 |
|---|---|---|---|
| CTA Button (화면 하단 primary) | 16dp 0 (가로 꽉 채움) | 16dp | `padding:16px 0` |
| FAB (+ 버튼) | — (56dp 고정 원형, 내부 아이콘 중앙 정렬) | 9999dp | `width/height:56px` |
| Compact Button (작은 강조 버튼, 예: "+ 직접 입력") | 8dp 18dp | 10dp | `padding:8px 18px` |
| Segmented Pill (토글/선택 탭) | 9dp 0 | 9999dp | `padding:9px 0` |
| Segment Option (사각형 선택 옵션) | 10dp 0 | 10dp | `padding:10px 0` |
| Dialog Option Row (필터 등 큰 선택 행) | 14dp 0 | 12dp | `padding:14px 0` |
| Input Field | 13dp 16dp | 12dp | `padding:13px 16px` |

## 4.2 Sheet / Dialog Padding

바텀시트·중앙 다이얼로그 내부 여백. 둘 다 radius 20dp, shadow는 Shadow 섹션 참고.

| 구분 | 항목 | 값 |
|---|---|---|
| Bottom Sheet | 컨테이너 padding | 10dp 20dp 28dp (상/좌우/하) |
| Bottom Sheet | 드래그 핸들 | 36×4dp, 하단 여백 8dp |
| Bottom Sheet | 타이틀 padding | 4dp 4dp 10dp |
| Bottom Sheet | 옵션 1행 padding | 14dp 4dp |
| Center Dialog | 너비 | 310dp (고정) |
| Center Dialog | 컨테이너 padding | 22dp 20dp |

> 구현 노트: 아트보드에는 드래그 핸들 하단 여백만 명시돼 있어, 상단도 동일하게 8dp로 대칭 적용함.

## 5. Shadow (Elevation)

| 레벨 | 값 | 적용 |
|---|---|---|
| Level 1 (Dropdown) | `rgba(0,0,0,.18) 0 10dp 30dp` | 드롭다운 패널 |
| Level 2 (FAB / Modal) | `rgba(0,0,0,.22) 3dp 5dp 30dp` | FAB, 모달 |
| Level 2 Bottom (Sheet) | `rgba(0,0,0,.2) 0 -8dp 30dp` | 바텀시트 |
| Level 3 (Dialog) | `rgba(0,0,0,.25) 0 16dp 40dp` | 중앙 다이얼로그 |

(다크모드에서도 동일한 shadow 값 유지 — 배경이 어두워 시각적으로는 더 은은하게 보임)

## 5.1 Button States

CTA 버튼(Primary) 기준 상태별 디자인. radius·패딩·크기는 모든 상태에서 동일하게 유지.

| 상태 | 배경 | 텍스트 | Shadow | 설명 |
|---|---|---|---|---|
| Enabled | `#3182F6` (Primary) | `#FFFFFF` (On Primary) | Level 2 | 기본 상태 |
| Pressed | `#2970DB` (Primary -8% 밝기) | `#FFFFFF` | 없음 (제거) | 눌리는 동안 — 살짝 어둡게 + 그림자 제거로 눌림감 |
| Disabled | `#F2F4F6` (Divider = outlineVariant) | `#8B95A1` (Muted = onSurfaceVariant) | 없음 | 클릭 불가 — `ButtonDefaults.buttonColors(disabledContainerColor=outlineVariant, disabledContentColor=onSurfaceVariant)` 코드 기준 |

## 6. Components

| 컴포넌트 | 설명 |
|---|---|
| FAB (+ 버튼) | 56dp 원형, Primary 배경, 우측 하단 고정 |
| 카테고리 뱃지 | Gray Chip 텍스트/배경, Pill |
| 세그먼트 컨트롤 | 선택 시 Dark Card(라이트) / Primary(다크) 배경 Pill |
| 입력 필드 | Input Bg, Border, radius 12dp |
| 리스트 카드 | Card Bg, Border, radius 14dp |
| 상세/요약 카드 | Card Bg, Border, radius 18dp, 패딩 20dp |
| Hero 요약 카드 | Dark Card(라이트)/Elevated(다크) 배경, 흰 텍스트, radius 18dp, 패딩 24dp |
| 하단 탭바 | 반투명 Surface Bg + blur, 아이콘+라벨, 높이 83dp |
| 사람 선택 드롭다운 | Card Bg 패널, radius 12dp, Level 1 shadow |
| 바텀시트 (정렬 등) | Card Bg, 상단만 radius 20dp, Scrim 위에 표시 |
| 중앙 다이얼로그 (필터 등) | Card Bg, radius 20dp, Scrim 위에 표시 |
