# SPRING_BOOT_20250646

자바웹프로그래밍(2) 수업 실습 저장소입니다.

- GitHub 저장소: https://github.com/Yoonsoooo/SPRING_BOOT_20250646

## 진행 현황

- 1주차 - 스프링 부트 개발환경 설정 완료
- 2주차 - `/hello`, `/hello2` URL 매핑과 Thymeleaf 출력
- 3주차 - 포트폴리오 메인 화면(TemplateMo) 적용
- 4주차 - 데이터베이스 수정 완료 (MySQL + JPA 연동, `/testdb` 사용자 목록 출력)
- 5주차 - 로그인/로그아웃, 암호화 완료 (Spring Security + BCrypt, 회원가입·로그인·로그아웃) + 연습문제(로그인 상태 유지, 비밀번호 확인)
- 6주차 - 권한(ROLE) 접근 제어, 관리자 페이지 분리 완료 (USER/ADMIN, `/admin/**` 잠금, `@PreAuthorize` 이중 잠금, 403 화면) + 연습문제(관리자 본인 보호, MANAGER 권한)
- 7주차 - 회원 관리 REST API(JSON) 완료 (`@RestController`, 응답 DTO로 비밀번호 숨김, Basic 인증·401, GET/POST/PATCH/DELETE + 상태 코드, fetch 화면 연결) + 연습문제(회원 검색 API, `@RestControllerAdvice` 오류 처리)
- 9주차 - 게시판(CRUD) + 본인 확인 완료 (`Post`↔`Member` `@ManyToOne` 작성자 연결, 글쓰기·목록·상세·수정·삭제, 없는 글 404, 남의 글 수정·삭제 403, 관리자는 삭제만 가능) + 연습문제(조회수, 내가 쓴 글 `/board/my`)
- 10주차 - 페이징·검색·댓글 완료 (`Pageable`/`Page` 10개씩 페이지 번호, JPQL `@Query` 제목+내용 검색·SQL 인젝션 방지, `Comment` 엔티티 `@ManyToOne` 글·작성자 연결, 댓글 쓰기·삭제(본인·관리자), `@OneToMany` cascade로 댓글 달린 글 삭제, 글·댓글 있는 회원 삭제 방지) + 연습문제(내가 쓴 글 페이징, 작성자 검색)
- 11주차 - 파일 업로드 + 신청 바구니 + 트랜잭션 완료 (`Post` 모집글 확장(정원·신청 인원·포스터), `MultipartFile` 포스터 업로드·`FileStore` 확장자/내용 검사·UUID 이름, `/uploads/**` 리소스 매핑, 업로드 크기 5MB 제한·413 화면, 세션 신청 바구니 담기·빼기, `Enrollment` 신청 내역, `@Transactional` 신청 확정 롤백) + 연습문제(신청 취소 · 변경 감지, 신청자 있는 모집글·회원 삭제 막기, 글 삭제 시 포스터 파일 삭제)
- 12주차 - WebSocket 실시간 알림 완료 (`spring-boot-starter-websocket` + STOMP, `/ws` 연결·`/topic/seats` 남은 자리 실시간 표시, `SeatMessage`·`Notification` record 메시지, `ApplicationEventPublisher` 이벤트 발행 + `@TransactionalEventListener` 커밋 뒤 전송(롤백 시 유령 메시지 방지), `convertAndSendToUser` 모집글 작성자 개인 알림) + 연습문제(신청 취소도 실시간 · 취소 알림, 댓글 알림 · `CommentService.write()` `@Transactional` 추가)
- 13주차 - 동시성 제어 + 선착순 신청 완료 (`EnrollmentApiController` 신청 API `POST /api/enrollments?postIds=`, `ApiExceptionHandler` `IllegalStateException` → 409, 모집글 아닌 글 서버 검사, `/rush.html` 30명 동시 신청 실험, `PostRepository.findByIdForUpdate()` `@Lock(PESSIMISTIC_WRITE)` 비관적 잠금(`SELECT … FOR UPDATE`)으로 정원 초과·교착 500 해결, `Enrollment` `(member_id, post_id)` UNIQUE 제약 + `DataIntegrityViolationException` → "이미 신청" 409 로 중복 신청 방지) + 연습문제(잠그는 순서 : `TreeSet` 번호 순 정렬로 F,G / G,F 섞인 동시 신청의 교착 상태 500 해결)

---

# 주차별 실습 내용

## 1주차 - 개발환경 설정

- JDK, VS Code, Spring Boot 프로젝트 생성 (실행 화면은 2주차부터)
- 실행 화면 사진 : [docs/images](demo/docs/images) (캡처용 서버를 H2 메모리 DB + 샘플 계정으로 띄워 촬영, 실제 MySQL 데이터와 무관)

## 2주차 - 개발환경 설정 및 테스트

- JDK 25와 Spring Boot 4.1.1 설정
- `DemoApplication` 실행 및 8080 포트 확인
- `/hello`, `/hello2` URL 매핑 구현
- Thymeleaf Model 속성 5개 출력
- [DemoController.java](demo/src/main/java/com/example/demo/controller/DemoController.java)
- [hello.html](demo/src/main/resources/templates/hello.html) / [hello2.html](demo/src/main/resources/templates/hello2.html)


#### 실행 화면

![/hello : 컨트롤러 → Thymeleaf 출력](demo/docs/images/week2-hello.png)
*/hello : 컨트롤러 → Thymeleaf 출력*

![/hello2 : Model 속성 5개 출력](demo/docs/images/week2-hello2.png)
*/hello2 : Model 속성 5개 출력*


## 3주차 - 포트폴리오 프론트

- TemplateMo 578 First Portfolio의 600줄대 원본 전체 구조를 유지하여 Spring Boot 구조로 배치
- CSS, JavaScript, 이미지, 폰트를 `static` 폴더로 분리
- Thymeleaf 자원 경로 적용
- 한글 네비게이션과 개인 학습 소개 작성
- 웹, AI, 보안, 게임 기술 카드와 상세 페이지 작성
- PC/모바일 반응형 레이아웃 적용
- [포트폴리오 index.html](demo/src/main/resources/templates/index.html)
- [웹](demo/src/main/resources/public/detailed_web.html) / [AI](demo/src/main/resources/public/detailed_ai.html) / [보안](demo/src/main/resources/public/detailed_security.html) / [게임](demo/src/main/resources/public/detailed_game.html) 상세 페이지


#### 실행 화면

![포트폴리오 메인 화면 (TemplateMo 578 First Portfolio)](demo/docs/images/week3-index.png)
*포트폴리오 메인 화면 (TemplateMo 578 First Portfolio)*

![웹 기술 상세 페이지](demo/docs/images/week3-detailed-web.png)
*웹 기술 상세 페이지*


## 4주차 - 데이터베이스 연동 및 테스트

4주차 데이터베이스 수정 완료

- `pom.xml`에서 Spring Data JPA, MySQL 드라이버(`mysql-connector-j`) 주석 해제
- `application.properties`에 MySQL(`localhost:3306/spring`) 접속 정보 추가, DB 계정은 git에 올라가지 않는 `application-secret.properties`로 분리(5주차에 변경)
- 계층별 패키지 구조로 변경: `controller` / `model.domain` / `model.repository` / `model.service`
- 엔티티 [TestDB.java](demo/src/main/java/com/example/demo/model/domain/TestDB.java) → 리포지토리 [TestRepository.java](demo/src/main/java/com/example/demo/model/repository/TestRepository.java) → 서비스 [TestService.java](demo/src/main/java/com/example/demo/model/service/TestService.java) → 컨트롤러 `/testdb`
- 연습문제: 엔티티에 나이(`age`), 성별(`gender`) 컬럼 추가, INSERT 후 [testdb.html](demo/src/main/resources/templates/testdb.html)에서 표로 출력
- 데이터 입력 SQL: [sql/week4_testdb.sql](demo/sql/week4_testdb.sql)
- 테스트는 H2 메모리 DB로 실행되어 MySQL 없이도 `mvnw test` 가능


#### 실행 화면

![/testdb : DB 의 testdb 테이블을 표로 출력 (연습문제 : 나이·성별 컬럼). 6주차 이후 ADMIN·MANAGER 만 접근](demo/docs/images/week4-testdb.png)
*/testdb : DB 의 testdb 테이블을 표로 출력 (연습문제 : 나이·성별 컬럼). 6주차 이후 ADMIN·MANAGER 만 접근*


### 로컬 DB 준비

1. MySQL 8 설치 (Server only, root / spring 계정 생성)
2. `create database spring;`
3. `src/main/resources/application-secret.properties` 파일을 만들고 DB 계정 2줄 작성

   ```properties
   spring.datasource.username=root
   spring.datasource.password=root비밀번호
   remember-me.key=아무거나_긴_비밀키
   ```
4. 서버 실행 → `testdb` 테이블 자동 생성 확인 → `sql/week4_testdb.sql`의 INSERT 실행
5. `http://localhost:8080/testdb` 접속

## 5주차 - 로그인/로그아웃 및 암호화

5주차 로그인/로그아웃, 암호화 완료

- `pom.xml`에 Spring Security, `thymeleaf-extras-springsecurity6` 의존성 추가
- 교수님 제공 [login.html](demo/src/main/resources/templates/login.html), [signup.html](demo/src/main/resources/templates/signup.html) 적용
- 직접 꾸민 포트폴리오라서 `index.html`은 전체 교체 대신 `index_네비게이션_교체부분.html`의 ①~④만 반영
  - `xmlns:sec` 선언, 로그인 사용자 표시 스타일, 모바일/PC 로그인·로그아웃 버튼, 메뉴에 `회원목록` 추가
- 새로 작성한 자바 파일 6개
  - [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) : BCrypt 암호화 빈, URL 접근 규칙, 폼 로그인, 로그아웃
  - [MemberController.java](demo/src/main/java/com/example/demo/controller/MemberController.java) : `/login`, `/signup` 화면과 회원가입 처리
  - [Member.java](demo/src/main/java/com/example/demo/model/domain/Member.java) : `member` 테이블 엔티티(아이디 중복 불가, 권한 USER)
  - [MemberForm.java](demo/src/main/java/com/example/demo/model/dto/MemberForm.java) : 회원가입 화면 데이터 DTO
  - [MemberRepository.java](demo/src/main/java/com/example/demo/model/repository/MemberRepository.java) : `findByUsername`, `existsByUsername`
  - [MemberService.java](demo/src/main/java/com/example/demo/model/service/MemberService.java) : 가입 시 비밀번호 BCrypt 암호화, `UserDetailsService`로 로그인 회원 조회
- 누구나 접근 : 메인, 로그인, 회원가입, 공개 실습/상세 페이지, CSS·JS·이미지
- 로그인 필요 : `/testdb`(회원목록) → 비로그인 시 로그인 화면으로 이동, 로그인 후 원래 페이지로 복귀
- 로그아웃은 CSRF 보호 때문에 POST 폼으로만 동작하고, 세션과 `JSESSIONID` 쿠키를 삭제
- DB 비밀번호가 GitHub에 노출되지 않도록 `application-secret.properties`로 분리하고 `.gitignore`에 등록
- 테스트 : 가입 시 비밀번호가 `$2a$10$...` 60자 해시로 저장되는지, 로그인 성공/실패, 로그아웃, CSRF 차단 확인 ([MemberSecurityTests.java](demo/src/test/java/com/example/demo/MemberSecurityTests.java))


#### 실행 화면

![로그인 화면 (로그인 상태 유지 체크박스 = 연습문제 ①)](demo/docs/images/week5-login.png)
*로그인 화면 (로그인 상태 유지 체크박스 = 연습문제 ①)*

![로그인 후 메인 : 아이디·권한 배지·로그아웃 버튼](demo/docs/images/week5-index-login.png)
*로그인 후 메인 : 아이디·권한 배지·로그아웃 버튼*


### 5주차 연습문제 - 로그인 기능 개선하기

- ① 로그인 상태 유지(remember-me)
  - `SecurityConfig` 로그아웃 설정 뒤에 `.rememberMe()` 추가 : `key(비밀키)`, `tokenValiditySeconds(7일)`
  - `login.html`의 `로그인 상태 유지` 체크박스(`name="remember-me"`)를 체크하고 로그인하면 7일짜리 `remember-me` 쿠키 발급
  - 브라우저를 닫아 `JSESSIONID`가 사라져도 `remember-me` 쿠키로 자동 로그인
  - 비밀키는 공개 저장소에 노출되지 않도록 `application-secret.properties`의 `remember-me.key`에 저장
- ② 비밀번호 확인 검증
  - `MemberService.signup()`에서 `password`와 `passwordConfirm` 비교
  - 다르면 "비밀번호가 일치하지 않습니다." 출력, 입력한 아이디·이름은 유지, DB에는 저장하지 않음


#### 실행 화면

![연습문제 ② : 비밀번호 확인이 다르면 "비밀번호가 일치하지 않습니다.", 아이디·이름은 유지](demo/docs/images/week5-signup-mismatch.png)
*연습문제 ② : 비밀번호 확인이 다르면 "비밀번호가 일치하지 않습니다.", 아이디·이름은 유지*


## 6주차 - 권한 관리 및 관리자 페이지

6주차 권한(ROLE) 접근 제어, 관리자 페이지 분리 완료

- 교수님 제공 화면 적용 : [mypage.html](demo/src/main/resources/templates/mypage.html), [admin/members.html](demo/src/main/resources/templates/admin/members.html), [error/403.html](demo/src/main/resources/templates/error/403.html)
- 직접 꾸민 포트폴리오라서 `index.html`은 `index_네비게이션_교체부분.html`의 ①~③만 반영
  - 권한 배지 스타일, `내 정보` 메뉴(로그인 사용자), 빨간 `관리자` 메뉴(ADMIN만), 아이디 옆 권한 배지
- 자바 파일 4개
  - [AdminController.java](demo/src/main/java/com/example/demo/controller/AdminController.java) (신규) : `/admin/members` 회원 목록, 권한 변경, 회원 삭제 (`@RequestMapping("/admin")`, PRG 패턴)
  - [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) : `/admin/**` → `hasRole("ADMIN")`, `@EnableMethodSecurity`
  - [MemberController.java](demo/src/main/java/com/example/demo/controller/MemberController.java) : `/mypage` (`Principal`로 로그인한 내 정보만 조회 → IDOR 차단)
  - [MemberService.java](demo/src/main/java/com/example/demo/model/service/MemberService.java) : `findByUsername`, `findAll`, `changeRole`(ROLES 화이트리스트), `deleteMember`, `@PreAuthorize("hasRole('ADMIN')")`
- 관리자 계정 : `/signup`에서 `admin / 1234` 가입 → 제공 SQL(`UPDATE member SET role = 'ADMIN' WHERE username = 'admin'`)로 권한 부여 → 다시 로그인 (실습용 계정)
- 접근 제어 3단계 : ① 화면 `sec:authorize`(숨기기만) ② URL `requestMatchers`(1차 잠금) ③ 메서드 `@PreAuthorize`(2차 잠금)
- 결과 : 비로그인 `/admin/members` → 302 로그인 화면, USER → 403 접근 거부 화면, ADMIN → 200 회원 관리
- 테스트 : [AdminSecurityTests.java](demo/src/test/java/com/example/demo/AdminSecurityTests.java) - 302/403/200, USER의 권한 상승 차단, 서비스 직접 호출도 `@PreAuthorize`로 차단(이중 잠금), 허용되지 않는 권한 거부, 메뉴·배지 표시


#### 실행 화면

![/mypage : 로그인한 사람의 내 정보](demo/docs/images/week6-mypage.png)
*/mypage : 로그인한 사람의 내 정보*

![ADMIN 로그인 : 관리자 메뉴·ADMIN 배지 표시](demo/docs/images/week6-index-admin.png)
*ADMIN 로그인 : 관리자 메뉴·ADMIN 배지 표시*

![/admin/members : 관리자 회원 관리 (권한 변경·삭제)](demo/docs/images/week6-admin-members.png)
*/admin/members : 관리자 회원 관리 (권한 변경·삭제)*

![USER 가 /admin/members 접근 → 403 접근 거부 화면](demo/docs/images/week6-403.png)
*USER 가 /admin/members 접근 → 403 접근 거부 화면*


### 6주차 연습문제 - 권한 관리 개선하기

- ① 관리자 본인 보호
  - `MemberService.changeRole()`, `deleteMember()`에서 `SecurityContextHolder`로 로그인 아이디를 꺼내 대상이 본인이면 거부
  - 관리자가 자기 자신을 USER로 바꾸거나 삭제하면 "자기 자신의 권한 변경·삭제는 할 수 없습니다." 출력 → 관리자 0명 방지
- ② 매니저(MANAGER) 권한 추가
  - `ROLES` 화이트리스트에 `MANAGER` 추가 → 회원 관리에서 MANAGER 부여 가능
  - `SecurityConfig`에 `.requestMatchers("/testdb").hasAnyRole("ADMIN", "MANAGER")` 추가

  | 주소 | USER | MANAGER | ADMIN |
  |---|---|---|---|
  | `/mypage` | ✓ | ✓ | ✓ |
  | `/testdb` (회원목록) | 403 | ✓ | ✓ |
  | `/admin/**` (회원 관리) | 403 | 403 | ✓ |
- 추가 도전 : `index.html`의 회원목록 메뉴에 `sec:authorize="hasAnyRole('ADMIN', 'MANAGER')"` → USER에게는 메뉴도 숨김

## 7주차 - REST API와 JSON

7주차 회원 관리 REST API(JSON) 완료

- 교수님 제공 화면 적용 : [admin/members-api.html](demo/src/main/resources/templates/admin/members-api.html) (fetch 로 API 호출, 오른쪽 기록창), [admin/members.html](demo/src/main/resources/templates/admin/members.html)에 "API 버전으로 보기" 링크
- 자바 파일
  - [MemberApiController.java](demo/src/main/java/com/example/demo/controller/MemberApiController.java) (신규) : `GET /api/hello`(누구나), `GET /api/me`(로그인한 내 정보)
  - [MemberResponse.java](demo/src/main/java/com/example/demo/model/dto/MemberResponse.java) (신규) : 응답 DTO(record) → id, username, name, role 만 내보내고 password(해시)는 숨김
  - [RoleRequest.java](demo/src/main/java/com/example/demo/model/dto/RoleRequest.java) (신규) : 권한 변경 요청 본문 `{"role": "ADMIN"}`
  - [AdminApiController.java](demo/src/main/java/com/example/demo/controller/AdminApiController.java) (신규) : `/api/admin/members` 목록·1명 조회·등록·권한 변경·삭제 (`ResponseEntity`로 상태 코드 지정)
  - [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) : `/api/hello` 허용, `/api/admin/**` ADMIN 전용, `httpBasic()`, `/api/**` CSRF 제외, 로그인 안 한 API 요청은 302 대신 401
  - [MemberService.java](demo/src/main/java/com/example/demo/model/service/MemberService.java) : `findById`, 회원가입 빈 값 검사, `changeRole()`이 바뀐 회원을 반환
  - [AdminController.java](demo/src/main/java/com/example/demo/controller/AdminController.java) : `/admin/members-api` 화면
- 인증 : 브라우저는 로그인 세션 쿠키, Postman은 요청마다 Basic 인증(아이디:비밀번호) → 같은 API, 같은 결과

  | 메서드 · 주소 | 하는 일 | 결과 |
  |---|---|---|
  | `GET /api/admin/members` | 회원 목록 | 200 (비밀번호 없음), USER → 403 |
  | `GET /api/admin/members/{id}` | 회원 1명 | 200, 없으면 404 |
  | `POST /api/admin/members` | 회원 등록 | 201 + Location, 중복·빈 값 400, `role` 몰래 넣어도 USER |
  | `PATCH /api/admin/members/{id}/role` | 권한 변경 | 200, `SUPER` 400, 본인 변경 400 |
  | `DELETE /api/admin/members/{id}` | 회원 삭제 | 204 |
- 테스트 : [RestApiTests.java](demo/src/test/java/com/example/demo/RestApiTests.java) - Basic 인증으로 401/200/201/204/400/403/404, 응답에 password 없음, 제공 화면 연결
  - `httpBasic()` 추가 후 Accept 헤더 없는 요청은 401이 되므로, 기존 302 테스트는 브라우저처럼 `Accept: text/html`을 보내도록 수정


#### 실행 화면

![GET /api/hello : 누구나 (JSON)](demo/docs/images/week7-api-hello.png)
*GET /api/hello : 누구나 (JSON)*

![GET /api/me : 로그인한 내 정보 (비밀번호 없음)](demo/docs/images/week7-api-me.png)
*GET /api/me : 로그인한 내 정보 (비밀번호 없음)*

![/admin/members-api : fetch 로 JSON API 호출, 오른쪽에 요청·응답 기록](demo/docs/images/week7-members-api.png)
*/admin/members-api : fetch 로 JSON API 호출, 오른쪽에 요청·응답 기록*


### 7주차 연습문제 - REST API 개선하기

- ① 회원 검색 API : `GET /api/admin/members?keyword=student`
  - `@RequestParam(required = false) String keyword` → 검색어가 없으면 전체 목록, 있으면 검색
  - [MemberRepository.java](demo/src/main/java/com/example/demo/model/repository/MemberRepository.java) : `findByUsernameContainingOrNameContainingOrderByIdAsc` → 아이디나 이름에 검색어가 들어간 회원만
  - 확인 : 제공 화면(`/admin/members-api`) 검색창에 `student` → student1 만 출력
- ② 오류 처리 한 곳에 모으기 : [ApiExceptionHandler.java](demo/src/main/java/com/example/demo/controller/ApiExceptionHandler.java) (신규)
  - `@RestControllerAdvice(annotations = RestController.class)` → JSON API 컨트롤러에만 적용
  - `IllegalArgumentException` → 400 `{"error": "..."}` : 등록·권한 변경·삭제의 반복되던 try-catch 제거, 지운 뒤에도 상태 코드·본문 동일
  - JSON 형식 오류(`HttpMessageNotReadableException`) → 400 `{"error": "요청 JSON 형식이 올바르지 않습니다."}` : trace(서버 내부 정보) 숨김
- 테스트 : [RestApiTests.java](demo/src/test/java/com/example/demo/RestApiTests.java) - 검색 결과, 서비스 오류 400, 잘못된 JSON에 trace 없음


#### 실행 화면

![연습문제 ① : 검색창에 student → GET /api/admin/members?keyword=student](demo/docs/images/week7-ex1-search.png)
*연습문제 ① : 검색창에 student → GET /api/admin/members?keyword=student*


## 9주차 - 게시판 CRUD와 본인 확인

9주차 게시판(CRUD) + 본인 확인 완료

- 교수님 제공 화면 적용 : [board/list.html](demo/src/main/resources/templates/board/list.html), [board/detail.html](demo/src/main/resources/templates/board/detail.html), [board/form.html](demo/src/main/resources/templates/board/form.html)(글쓰기·수정 공용, `postId` 유무로 구분), [error/404.html](demo/src/main/resources/templates/error/404.html), [board.css](demo/src/main/resources/static/css/board.css), [index.html](demo/src/main/resources/templates/index.html)에 "게시판" 메뉴만 추가
- 자바 파일
  - [Post.java](demo/src/main/java/com/example/demo/model/domain/Post.java) (신규) : `posts` 테이블, 작성자 `@ManyToOne(fetch = LAZY)` + `@JoinColumn(name = "member_id")` (FK → member.id)
  - [PostForm.java](demo/src/main/java/com/example/demo/model/dto/PostForm.java) (신규) : 제목·내용만 받음 → 작성자 바꿔치기 방지
  - [PostRepository.java](demo/src/main/java/com/example/demo/model/repository/PostRepository.java) (신규) : `JpaRepository<Post, Long>`
  - [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) (신규) : 목록(최신순)·글쓰기(작성자 = 로그인 회원)·상세(없으면 404)·수정·삭제, `checkWriter()`·`isAdmin()` 본인 확인
  - [BoardController.java](demo/src/main/java/com/example/demo/controller/BoardController.java) (신규) : `/board` 목록, `/board/{id}` 상세, `/board/write`, `/board/{id}/edit`, `/board/{id}/delete`, `/board/my`(연습문제)
  - [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) : `.requestMatchers("/board", "/board/{id:\d+}").permitAll()` → 목록·상세만 누구나, 나머지는 로그인

  | 주소 | 비로그인 | 글쓴이 | 다른 USER | ADMIN |
  |---|---|---|---|---|
  | `GET /board`, `/board/{id}` | ✓ | ✓ | ✓ | ✓ |
  | `/board/write`, `/board/my` (연습문제) | 로그인 화면 | ✓ | ✓ | ✓ |
  | `/board/{id}/edit` | 로그인 화면 | ✓ | 403 | 403 (수정은 본인만) |
  | `POST /board/{id}/delete` | 로그인 화면 | ✓ | 403 | ✓ (관리자 삭제) |
- 테스트 : [BoardTests.java](demo/src/test/java/com/example/demo/BoardTests.java) (14개) - 비로그인 목록·글쓰기 차단, 작성자 자동 지정, 빈 제목 오류, CSRF 403, 없는 글 404, 본인 수정·삭제, 남의 글 수정·삭제 403, 관리자 삭제 가능·수정 403, 연습문제(조회수, 내가 쓴 글)

### 9주차 정리

강의 PDF(28쪽) 기준으로 정리한 내용

#### 1. 오늘의 핵심 한 줄

> 게시판 = **CRUD** + **작성자 연결** + **본인 확인**. 버튼을 숨기는 것만으로는 막을 수 없고, **서버가 "이 글의 작성자가 맞나?"를 직접 확인**해야 한다.

#### 2. 왜 게시판에 보안이 필요한가

- 위협 : 주소의 번호만 바꿔 남의 글을 수정·삭제 (`/board/2/edit`) → 7주차 OWASP **A01 접근 제어 실패**와 같은 유형
- 6주차 : 관리자 메뉴만 숨겼더니 주소로 들어갔다 → 9주차 : 수정 버튼만 숨기면 주소로 들어간다

| 주차 | 기준 | 질문 | 실패 예 |
|---|---|---|---|
| 5주차 | 로그인 | 누구세요? | 비로그인 → 로그인 화면 |
| 6주차 | 역할(ROLE) | 관리자인가요? | USER → 관리자 페이지 403 |
| 9주차 | 주인(작성자) | 이 글을 쓴 사람인가? | 남의 글 수정 → 403 |

#### 3. 실습 순서

1. 제공 화면 복사 : `templates/board/`(목록·상세·글쓰기/수정 공용), `templates/error/404.html`, `static/css/board.css`, `index.html`에 "게시판" 메뉴
   - 직접 꾸민 학생은 **게시판 메뉴 추가 부분만** 반영 (index.html 전체를 덮어쓰지 않기)
2. 글 엔티티(작성자 연결) → `Post.java`
3. DTO·리포지토리 → `PostForm.java`, `PostRepository.java`
4. 글쓰기·목록 → `PostService`, `BoardController`, `SecurityConfig`
5. 상세 보기 + 404
6. 수정·삭제 (문제 : 남의 글도 고쳐진다!)
7. 본인 확인 (`checkWriter`, `isAdmin`)

##### 화면 ↔ 컨트롤러 약속

| 화면 | 주소 | 컨트롤러가 넘겨줄 값 |
|---|---|---|
| `board/list.html` | `GET /board` | `posts` (글 목록, "전체 N개"도 이 크기) |
| `board/detail.html` | `GET /board/{id}` | `post` (글 1개) |
| `board/form.html` | `GET /board/write`, `/board/{id}/edit` | `postForm`(입력값), `postId`(수정일 때), `error` |

![비로그인 게시판 목록 : 글쓰기 버튼 없음](demo/docs/images/week9-board-list-anonymous.png)
*비로그인 게시판 목록 : 글쓰기 버튼 없음*

#### 4. CRUD와 JPA, 주소

| 기능 | SQL | JPA | 화면 주소 (오늘) | 7주차 REST라면 |
|---|---|---|---|---|
| 쓰기 (Create) | INSERT | `save()` | `POST /board/write` | `POST /api/posts` |
| 목록 (Read) | SELECT | `findAll()` | `GET /board` | `GET /api/posts` |
| 상세 (Read) | SELECT … WHERE id | `findById()` | `GET /board/3` | `GET /api/posts/3` |
| 수정 (Update) | UPDATE | `save()` | `POST /board/3/edit` | `PATCH /api/posts/3` |
| 삭제 (Delete) | DELETE | `delete()` | `POST /board/3/delete` | `DELETE /api/posts/3` |

- **HTML 폼은 GET·POST만** 보낼 수 있다 → PATCH·DELETE 대신 주소 끝에 할 일(`/edit`, `/delete`)을 붙인다
- 목록·상세 : 누구나(GET) / 쓰기·수정·삭제 : 로그인한 사람(폼 → POST)

#### 5. 글 엔티티와 작성자 연결 (`@ManyToOne`)

```java
@Entity
@Table(name = "posts")
@Data
public class Post {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String title;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;
    @ManyToOne(fetch = FetchType.LAZY)              // 글 N : 회원 1
    @JoinColumn(name = "member_id", nullable = false) // FK 컬럼 이름
    private Member author;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;                 // 수정한 적 없으면 null
    @Column(nullable = false)
    private int viewCount = 0;                       // 연습문제에서 사용
}
```

| 시점 | 읽는 법 | 어노테이션 | 붙는 위치 |
|---|---|---|---|
| 회원에서 보면 | 회원 1명 → 글 여러 개 (1 : N) | `@OneToMany` | Member |
| 글에서 보면 | 글 여러 개 → 회원 1명 (N : 1) | `@ManyToOne` | Post |

- 게시글(Post) 기준으로 읽으므로 **N : 1 = `@ManyToOne`**

**작성자를 왜 문자열이 아니라 객체로?**

| 문제 | `String writer = "student1"` | `Member author + @ManyToOne` |
|---|---|---|
| 작성자 이름 보기 | 회원을 다시 찾아야 함 | `post.author.name` 한 번에 |
| 회원 정보가 바뀌면 | 글 쪽 값과 어긋남 | 항상 최신 회원 정보 |
| 없는 회원 이름 입력 | 막을 수 없음 | DB의 FK가 막아 줌 |
| 회원 삭제 시 | 주인 없는 글이 남음 | FK 때문에 오류 → 처리 필요(10주차) |

**DB 테이블 매핑**

| 자바 필드 | DB 컬럼 | 타입 |
|---|---|---|
| id | id | bigint (자동 증가, PK) |
| title | title | varchar(100) |
| content | content | TEXT |
| author | member_id | bigint (FK → member.id) |
| createdAt / updatedAt | created_at / updated_at | datetime |
| viewCount | view_count | int |

- **외래 키(FK) = DB가 지키는 약속** : `member_id`는 반드시 존재하는 회원 번호
- **`FetchType.LAZY`** : 연결된 객체를 바로 읽지 않고 필요할 때 가져온다 (불필요한 조회 감소)

#### 6. DTO · 리포지토리

```java
@Data
public class PostForm {   // 화면 → 컨트롤러
    private String title;    // input name="title"
    private String content;  // textarea name="content"
    // 작성자는 받지 않는다 → 로그인한 사람으로 서버가 정한다
}

@Repository
public interface PostRepository extends JpaRepository<Post, Long> { }
// save, findAll, findById, delete 는 이미 있다
```

| 구분 | MemberForm (5주차) | PostForm (9주차) |
|---|---|---|
| 받는 값 | 아이디, 비밀번호, 확인, 이름 | 제목, 내용 |
| 받지 않는 값 | role (권한) | author (작성자) |
| 막는 것 | 권한 조작 | 작성자 바꿔치기 (남의 이름으로 글쓰기) |

#### 7. 글쓰기 · 목록

**글쓰기 순서 : ① 검사 → ② 작성자 찾기 → ③ 저장**

```java
public List<Post> findAll() {                     // 최신 글이 위로
    return postRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
}

public Post write(PostForm form, String username) {
    validate(form);                                // ① 빈 값·100자 검사
    Member author = memberRepository.findByUsername(username)
            .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));
    Post post = new Post();
    post.setTitle(form.getTitle().trim());
    post.setContent(form.getContent());
    post.setAuthor(author);                        // ② 작성자는 서버가 정한다
    post.setCreatedAt(LocalDateTime.now());
    return postRepository.save(post);              // ③ INSERT
}
```

- 컨트롤러 : `principal.getName()` = 로그인한 아이디 → 작성자. 성공하면 `redirect:/board/{id}`, `IllegalArgumentException`이면 `error`를 담아 같은 폼 다시 표시
- `SecurityConfig`

```java
.requestMatchers("/board", "/board/{id:\\d+}").permitAll() // 목록·상세 : 누구나
```

- `{id:\d+}` = 숫자만 → `/board/write`는 포함 안 됨 (로그인 필요)
- `/board/**`로 넓게 허용하면 글쓰기까지 누구나 열려 버린다

![제목을 비우고 등록 → "제목과 내용을 모두 입력하세요."](demo/docs/images/week9-write-error.png)
*제목을 비우고 등록 → "제목과 내용을 모두 입력하세요."*

![student1 글쓰기 화면 (작성자는 로그인 계정으로 자동 저장)](demo/docs/images/week9-write-form.png)
*student1 글쓰기 화면 (작성자는 로그인 계정으로 자동 저장)*

![등록 후 상세 화면 : 글쓴이에게만 수정·삭제 버튼](demo/docs/images/week9-detail-writer.png)
*등록 후 상세 화면 : 글쓴이에게만 수정·삭제 버튼*

#### 8. 상세 보기와 404

```java
public Post findById(Long id) {
    return postRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "글이 존재하지 않습니다."));
}
```

- `ResponseStatusException(NOT_FOUND)` → 스프링 부트가 `templates/error/404.html`을 자동으로 보여 줌 (6주차 `error/403.html`과 같은 방식)
- 상세 화면은 `th:text`로 내용 출력 → HTML 태그가 글자로 보인다 (XSS 방지)

![없는 글 /board/99999 → 404 화면](demo/docs/images/week9-404.png)
*없는 글 /board/99999 → 404 화면*

#### 9. 수정 · 삭제

- JPA에는 별도의 "수정 메서드"가 없다 → 조회한 엔티티 값을 바꾸고 `save()` (변경 감지, Dirty Checking)

| 상황 | post의 id | `save()`가 하는 일 |
|---|---|---|
| 글쓰기 (write) | 없음 (null) | INSERT |
| 수정 (edit) | 있음 | UPDATE |

```java
public Post edit(Long id, PostForm form) {
    Post post = findForEdit(id);
    validate(form);
    post.setTitle(form.getTitle().trim());
    post.setContent(form.getContent());
    post.setUpdatedAt(LocalDateTime.now());  // 수정 시간 기록
    return postRepository.save(post);        // UPDATE
}
```

**글쓰기·수정 화면 하나로 쓰기 (form.html)**

| 구분 | 글쓰기 | 수정 |
|---|---|---|
| postId | 없음 | 글 번호 |
| 폼 전송 주소 | `POST /board/write` | `POST /board/{id}/edit` |
| 입력칸 | 빈 칸 | 기존 제목·내용 채움 |

- 삭제 후 `redirect:/board?deleted` → 목록에 "글이 삭제되었습니다."

**문제 발견 (단계 5 테스트)** : student3이 student1의 글에서 버튼은 안 보이지만, 주소창에 `/board/2/edit`을 치면 수정 화면이 열리고 저장까지 된다 → 버튼은 숨겼지만 **서버는 확인하지 않았다**.

![수정 화면 : 기존 제목·내용이 채워진 form.html (postId 있음)](demo/docs/images/week9-edit-form.png)
*수정 화면 : 기존 제목·내용이 채워진 form.html (postId 있음)*

![수정 후 상세 : "수정 시간" 표시, 목록에는 "수정됨" 배지](demo/docs/images/week9-detail-edited.png)
*수정 후 상세 : "수정 시간" 표시, 목록에는 "수정됨" 배지*

![삭제 후 목록 : "글이 삭제되었습니다."](demo/docs/images/week9-deleted.png)
*삭제 후 목록 : "글이 삭제되었습니다."*

#### 10. 본인 확인 (핵심)

- 서버가 확인할 것 : **로그인한 사람 = 글쓴이?** 다르면 `AccessDeniedException` → 403 화면
- 관리자 규칙 : **수정은 본인만**(대신 고치면 안 됨), **삭제는 본인 또는 관리자**(규칙 위반 글 정리)
- URL 규칙으로 못 하는 이유 : `/board/2/edit`의 주인은 **DB를 봐야 안다** → 서비스 코드에서 확인

```java
public Post findForEdit(Long id) {          // 수정 화면·수정 처리 모두 여기를 지난다
    Post post = findById(id);
    checkWriter(post);                      // ★ 본인만
    return post;
}

public void delete(Long id) {
    Post post = findById(id);
    if (!isAdmin()) checkWriter(post);      // ★ 관리자는 누구 글이든 삭제 가능
    postRepository.delete(post);
}

private void checkWriter(Post post) {
    String loginUsername = SecurityContextHolder.getContext().getAuthentication().getName();
    if (!post.getAuthor().getUsername().equals(loginUsername)) {
        throw new AccessDeniedException("본인이 쓴 글만 수정·삭제할 수 있습니다.");
    }
}

private boolean isAdmin() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
}
```

- `edit()`은 `findForEdit()`을 부르므로 **자동으로 본인 확인**된다
- **이중 확인** = 화면(버튼 숨김, 1차 안내) + 서비스(본인 확인, 진짜 검사)

| 구분 | 6주차 관리자 페이지 | 9주차 게시글 |
|---|---|---|
| 기준 | 역할 (ROLE_ADMIN) | 주인 (글쓴이) |
| 확인 위치 | URL 규칙 + `@PreAuthorize` | 서비스 코드 (글마다 주인이 다름) |
| 화면 | 관리자 메뉴 숨김 | 수정·삭제 버튼 숨김 |
| 실패 시 | 403 | 403 |

![student3 이 student1 의 글을 열면 수정·삭제 버튼이 없다](demo/docs/images/week9-detail-other-user.png)
*student3 이 student1 의 글을 열면 수정·삭제 버튼이 없다*

![student3 이 주소창에 /board/1/edit 입력 → 403 (서버의 본인 확인)](demo/docs/images/week9-403-other-edit.png)
*student3 이 주소창에 /board/1/edit 입력 → 403 (서버의 본인 확인)*

![admin 이 student3 의 글을 열면 "관리자 삭제" 버튼](demo/docs/images/week9-admin-delete-button.png)
*admin 이 student3 의 글을 열면 "관리자 삭제" 버튼*

![admin 이라도 남의 글 수정은 403 (수정은 본인만)](demo/docs/images/week9-admin-edit-403.png)
*admin 이라도 남의 글 수정은 403 (수정은 본인만)*

#### 11. 테스트 표 (직접 확인 + `BoardTests.java` 자동 테스트)

| # | 계정 | 하는 일 | 기대 결과 |
|---|---|---|---|
| 1 | 로그인 안 함 | 메인 → 게시판 | 목록, 글쓰기 버튼 없음 |
| 2 | 로그인 안 함 | 주소창 `/board/write` | 로그인 화면 |
| 3 | student1 | 글쓰기 → 등록 | 상세 화면 |
| 4 | student1 | 제목 비우고 등록 | "제목과 내용을 모두 입력하세요." |
| 5 | 누구나 | `/board/99999` | 404 화면 |
| 6 | student1 | 내 글 수정 | 수정됨, "수정 시간" 표시 |
| 7 | student1 | 내 글 삭제 | 목록 + "글이 삭제되었습니다." |
| 8 | student3 | student1 글 열기 | 수정·삭제 버튼 없음 |
| 9 | student3 | 주소창 `/board/2/edit` | **403** |
| 10 | admin | student3 글 열기 → 관리자 삭제 | 삭제됨 |
| 11 | admin | student1 글 `/edit` | **403** (수정은 본인만) |

#### 12. 오류 해결표

| 증상 | 원인 → 해결 |
|---|---|
| 게시판 목록이 로그인 화면으로 | `/board` permitAll 누락 |
| 글쓰기 저장 시 403 | 폼에 `th:action` 대신 `action` 사용 → CSRF 토큰 없음 (5주차) |
| `/board/write`가 누구에게나 열림 | `/board/**`로 너무 넓게 허용 → `{id:\d+}` 사용 |
| 글 제목 클릭 시 404 | 상세 미구현, 또는 없는 번호 |
| 남의 글이 수정됨 | `checkWriter()` 누락 |
| 글 쓴 회원을 관리자가 삭제하면 500 | 외래 키 때문 → 10주차에 해결, 지금은 그 회원의 글을 먼저 삭제 |
| (내 경우) 메인 화면 링크·회원목록 메뉴 숨김이 사라짐 | 제공 `index.html` 전체로 덮어씀 → 기존 파일에 게시판 메뉴 부분만 추가 |

#### 13. 시험 대비 체크

- CRUD 각각의 SQL, JPA 메서드, 오늘의 주소를 말할 수 있는가?
- HTML 폼으로 수정·삭제를 POST로 하는 이유는? (폼은 GET·POST만)
- `@ManyToOne`인 이유와 `@JoinColumn(name = "member_id")`의 의미는?
- `FetchType.LAZY`란?
- PostForm에 author를 받지 않는 이유는? (작성자 바꿔치기 방지)
- `{id:\d+}`를 쓰는 이유는?
- `save()`가 INSERT/UPDATE를 구분하는 기준은? (id 유무)
- 버튼 숨김만으로 안 되는 이유와 본인 확인 위치는? (서비스, DB의 주인 확인)
- 수정과 삭제의 관리자 규칙 차이는?
- 깃에는 코드만 올라가고, 오늘 쓴 글(데이터)은 DB에 저장된다

### 9주차 연습문제 - 조회수 & 내가 쓴 글 모아 보기

- ① 조회수 : 상세 화면을 열 때마다 `viewCount` 1 증가
  - [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) : `read(id)` → `findById()` 후 `viewCount + 1` → `save()` (id 가 있으니 UPDATE)
  - [BoardController.java](demo/src/main/java/com/example/demo/controller/BoardController.java) : `detail()`에서 `findById()` 대신 `read()` 사용
  - 수정 화면(`findForEdit`)은 조회수를 올리지 않는다 → 상세 보기만 "조회"
  - 확인 : 같은 글 상세를 3번 열기 → 조회 3 (목록·상세의 조회 숫자)
- ② 내가 쓴 글 모아 보기 : `GET /board/my` → 로그인한 사람의 글만, 최신 글이 위로
  - [PostRepository.java](demo/src/main/java/com/example/demo/model/repository/PostRepository.java) : 메서드 이름만 추가 `findByAuthor_UsernameOrderByIdDesc(String username)`

    | 이름 조각 | 뜻 | SQL 로 바꾸면 |
    |---|---|---|
    | `findBy` | 찾아라 | `SELECT … FROM posts` |
    | `Author_Username` | 작성자(author)의 username 으로 | `JOIN member … WHERE m.username = ?` |
    | `OrderByIdDesc` | 번호 큰 순서(최신 글)로 | `ORDER BY p.id DESC` |
  - `PostService.findMyPosts(username)`, `BoardController.myPosts()` : `principal.getName()`으로 로그인 아이디를 꺼내 조회
  - 목록 화면 `board/list.html` 재사용, `listTitle`에 "내가 쓴 글"을 넘겨 제목만 변경
  - `SecurityConfig`는 수정하지 않음 : `/board/{id:\d+}`는 숫자만 허용하므로 `/board/my`는 `anyRequest().authenticated()`에 걸려 로그인 필요
  - `@GetMapping("/my")`는 고정 주소라서 `@GetMapping("/{id}")`보다 먼저 연결된다

  | # | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | ① | 같은 글 상세를 3번 열기 | 조회 3 | ✓ |
  | ② | student1 로그인 → 내가 쓴 글 | student1 의 글만, 제목 "내가 쓴 글" | ✓ |
  | ② | 로그인 안 하고 `/board/my` | 로그인 화면 | ✓ |

#### 실행 화면

![① 상세를 열 때마다 조회수 증가](demo/docs/images/week9-ex1-viewcount.png)
*① 상세를 열 때마다 조회수 증가*

![① 목록의 조회 칸에도 같은 숫자](demo/docs/images/week9-ex1-list-viewcount.png)
*① 목록의 조회 칸에도 같은 숫자*

![② student1 의 "내가 쓴 글" : 본인 글만, 최신 글이 위로](demo/docs/images/week9-ex2-my-posts.png)
*② student1 의 "내가 쓴 글" : 본인 글만, 최신 글이 위로*

![② 로그인 안 하고 /board/my → 로그인 화면](demo/docs/images/week9-ex2-anonymous-login.png)
*② 로그인 안 하고 /board/my → 로그인 화면*


## 10주차 - 페이징 검색과 댓글

10주차 페이징·검색·댓글 완료

- 교수님 제공 화면 적용 : [board/list.html](demo/src/main/resources/templates/board/list.html)(페이지 번호 + 검색창), [board/detail.html](demo/src/main/resources/templates/board/detail.html)(댓글 영역), [board.css](demo/src/main/resources/static/css/board.css)(검색·페이지·댓글 스타일)
- 테스트 글 105개 : [sql/week10_posts105.sql](demo/sql/week10_posts105.sql) (MySQL 8, 작성자 admin, 8번째 글마다 "스프링 스터디 모집" → 검색 실습)
- 자바 파일
  - 단계 1 페이징 : [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) `PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(DESC, "id"))` → `findAll(pageable)` (`LIMIT 10 OFFSET page*10` + `count` 쿼리), [BoardController.java](demo/src/main/java/com/example/demo/controller/BoardController.java) `list()` 에서 `posts`(이번 페이지 글)와 `page`(페이지 정보)를 함께 넘김
  - 단계 2 검색 : [PostRepository.java](demo/src/main/java/com/example/demo/model/repository/PostRepository.java) `@Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% OR p.content LIKE %:keyword%")` + `Pageable`, 검색어가 없으면 전체 목록, 있으면 `trim()` 후 검색. `keyword` 를 화면에 다시 넘겨 검색창·페이지 링크에 유지
  - 단계 3 댓글 쓰기 : [Comment.java](demo/src/main/java/com/example/demo/model/domain/Comment.java)(신규, `comments` 테이블, `post_id`·`member_id` FK 2개, `LAZY`), [CommentRepository.java](demo/src/main/java/com/example/demo/model/repository/CommentRepository.java)(신규, `findByPostOrderByIdAsc`), [CommentService.java](demo/src/main/java/com/example/demo/model/service/CommentService.java)(신규, 1~500자 검사, 작성자 = 로그인 회원), [CommentController.java](demo/src/main/java/com/example/demo/controller/CommentController.java)(신규, `POST /board/{postId}/comments` → `redirect` (PRG))
  - 단계 4 댓글 삭제 : `POST /board/{postId}/comments/{id}/delete`, 없는 댓글 404, 남의 댓글 403(`AccessDeniedException`), 관리자는 삭제 가능(`isAdmin()`)
  - 단계 5 양방향 + cascade : [Post.java](demo/src/main/java/com/example/demo/model/domain/Post.java) `@OneToMany(mappedBy = "post", cascade = CascadeType.REMOVE)` + `@ToString.Exclude @EqualsAndHashCode.Exclude`(무한 반복 방지) → 댓글 달린 글 삭제 시 댓글부터 `DELETE`, 목록 제목 옆 댓글 수 `[3]`
  - 단계 6 회원 삭제 보호 : `PostRepository`·`CommentRepository` 에 `existsByAuthor(Member)`, [MemberService.java](demo/src/main/java/com/example/demo/model/service/MemberService.java) `deleteMember()` 에서 글·댓글이 있으면 `IllegalArgumentException` → FK 오류 500 대신 400 + 안내 문구
  - `SecurityConfig` 는 수정하지 않음 : `/board?page=…&keyword=…` 는 `/board` 에 포함되어 누구나, `/board/{id}/comments/**` 는 `anyRequest().authenticated()` 로 로그인 필요

  | 주소 | 비로그인 | 댓글 쓴 사람 | 다른 USER | ADMIN |
  |---|---|---|---|---|
  | `GET /board?page=0&keyword=스터디` | ✓ | ✓ | ✓ | ✓ |
  | `POST /board/{postId}/comments` | 로그인 화면 | ✓ | ✓ | ✓ |
  | `POST /board/{postId}/comments/{id}/delete` | 로그인 화면 | ✓ | 403 | ✓ (관리자 삭제) |

- 확인 표

  | 단계 | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | 1 | `/board` (글 105개) | 최신 10개 + "1 / 11 페이지" | ✓ |
  | 1 | `/board?page=-1`, `/board?page=999` | 첫 페이지 / 빈 목록 (오류 없음) | ✓ |
  | 2 | "스터디" 검색 | 13개 이상, 2페이지, 페이지 링크에 keyword 유지 | ✓ |
  | 2 | `' OR 1=1 --` 검색 | 0개 (파라미터 바인딩 → SQL 인젝션 안 됨) | ✓ |
  | 3 | 로그인 안 함 → 상세 | 댓글은 보이고 "로그인하면 댓글을 쓸 수 있습니다." | ✓ |
  | 3 | 빈 댓글 / 500자 초과 | "댓글은 1~500자로 입력하세요." | ✓ |
  | 4 | student1 이 student3 의 댓글 삭제 | 403 | ✓ |
  | 4 | admin 이 남의 댓글 삭제 | 삭제됨 | ✓ |
  | 5 | 댓글 달린 글 삭제 | 댓글도 함께 삭제 (500 아님) | ✓ |
  | 6 | 글·댓글 있는 회원 삭제 | 400 + "작성한 글이나 댓글이 있는 회원은 삭제할 수 없습니다." | ✓ |

- 테스트 : [PagingCommentTests.java](demo/src/test/java/com/example/demo/PagingCommentTests.java) (18개) - 페이징(첫 페이지·2페이지·잘못된 page), 검색(제목+내용, 검색 결과 페이징, 결과 없음, SQL 인젝션), 댓글 쓰기(비로그인 차단, 작성자 자동 지정, 빈 댓글·500자 초과, CSRF 403), 댓글 삭제(남의 댓글 403, 본인·관리자 삭제, 없는 댓글 404), 댓글 수 표시, cascade 글 삭제, 글·댓글 있는 회원 삭제 방지

### 10주차 정리

> 실행 화면은 캡처용 서버(H2 메모리 DB)에 테스트 글 105개 + student1 의 글 3개(합계 108개)를 넣고 찍었다. 실제 MySQL 데이터와는 관계없다.

#### 1. 오늘의 핵심 한 줄

- 글이 많아지면 **나눠서(페이징)**, **찾아서(검색)** 보여 주고, 글 아래에 **댓글**을 단다. 지울 때는 외래 키 때문에 **무엇을 함께 지우고 무엇을 막을지** 정한다.

#### 2. 트렌드 - 페이징 · 검색 · 댓글

| 나눠 보여 주는 방법 | 예 | 장점 | 단점 |
|---|---|---|---|
| 페이지 번호 (오늘) | 네이버 검색 결과, 게시판 | 원하는 위치로 바로 이동 | 클릭이 필요 |
| 더보기 버튼 | 유튜브 댓글 | 간단, 흐름 유지 | 중간 위치로 이동 어려움 |
| 무한 스크롤 | 인스타그램, 쇼츠 | 끊김 없이 계속 보기 | 끝을 알기 어렵고 다시 찾기 어려움 |

| 검색 방법 | 쓰는 곳 | 장점 | 단점 |
|---|---|---|---|
| `LIKE '%검색어%'` (오늘) | 작은 게시판, 관리자 화면 | SQL 한 줄, 바로 사용 | 글이 아주 많으면 느림 |
| 전문 검색 (FULLTEXT) | 중간 규모 게시판 | 단어 단위로 빠르게 | 한글 설정이 필요 |
| 검색 엔진 (Elasticsearch) | 쇼핑몰, 포털 | 빠르고 똑똑한 검색 | 서버를 따로 운영 |

- 댓글 규칙 : 누가 썼는지(작성자 이름), 누가 지울 수 있는지(본인 또는 관리자 - 9주차 규칙 그대로), 글이 지워지면 댓글은?(함께 삭제)

#### 3. 실습 순서

| 단계 | 하는 일 | 문제 / 해결 |
|---|---|---|
| 0 | 제공 화면 복사, 테스트 글 105개 SQL 실행 | 글 100개 이상이 한 화면에 쭉 나온다 |
| 1 | 페이징 | 10개씩 + 페이지 번호 |
| 2 | 검색 | 검색 결과도 10개씩 |
| 3 · 4 | 댓글 쓰기 · 삭제 | 댓글 달린 글을 지우면 500 |
| 5 · 6 | 삭제 정리 | 글 → 댓글 함께 삭제, 회원 → 삭제 막기 |

##### 화면 ↔ 컨트롤러 약속

| 화면 | 컨트롤러가 넘겨줄 값 | 그러면 화면에 | 언제 |
|---|---|---|---|
| `board/list.html` | `posts` (글 목록) | 글 목록 표 | 9주차부터 |
| | `page` (페이지 정보) | 페이지 번호가 나타남 | 단계 1 |
| | `keyword` (검색어) | 검색창 유지 · 검색 결과 안내 | 단계 2 |
| `board/detail.html` | `post` (글 1개) | 글 내용 | 9주차부터 |
| | `comments` (댓글 목록) | 댓글 영역이 나타남 | 단계 3 |

#### 4. 페이징 (`Pageable` · `Page`)

- `Pageable` = 몇 번째 페이지, 몇 개씩, 어떤 순서로 (요청) / `Page` = 이번 페이지의 글 + 페이지 정보 (결과)
- 페이지 번호는 **0 부터** (화면에는 1 부터) → 사람은 1부터, 컴퓨터는 0부터 센다

```java
public static final int PAGE_SIZE = 10; // 한 페이지에 보여 줄 글 수

public Page<Post> findPage(String keyword, int page) {
    PageRequest pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
    if (keyword == null || keyword.isBlank()) {
        return postRepository.findAll(pageable);      // SELECT ... ORDER BY id DESC LIMIT 10 OFFSET page*10
    }
    return postRepository.search(keyword.trim(), pageable); // 검색 결과도 10개씩
}
```

| `PageRequest.of()` 의 값 | 뜻 | 예 |
|---|---|---|
| `Math.max(page, 0)` | 몇 번째 페이지 (0부터) | `?page=-1` 같은 이상한 값 → 0 |
| `PAGE_SIZE` | 한 페이지에 몇 개 | 10 |
| `Sort.by(DESC, "id")` | 정렬 순서 | id 큰 것부터 = 최신 글이 위로 |

| 주소 | page | SQL | 보이는 글 |
|---|---|---|---|
| `/board` | 0 | `LIMIT 10 OFFSET 0` | 1~10번째 |
| `/board?page=1` | 1 | `LIMIT 10 OFFSET 10` | 11~20번째 |
| `/board?page=2` | 2 | `LIMIT 10 OFFSET 20` | 21~30번째 |

| `Page` 메서드 | 뜻 | 화면에서 |
|---|---|---|
| `getContent()` | 이번 페이지의 글 10개 | 표의 줄 (`posts`) |
| `getNumber()` | 현재 페이지 번호 (0부터) | 파란색으로 표시 |
| `getTotalPages()` / `getTotalElements()` | 전체 페이지 수 / 전체 글 수 | "1 / 11 페이지", "전체 108개" |
| `isFirst()` / `isLast()` | 첫 · 마지막 페이지인가 | 이전 · 다음 버튼 막기 |

- 페이지 1장을 그릴 때 SQL 은 2번 : ① `select … order by id desc limit ?,?` (글 10개) ② `select count(id) from posts` (전체 글 수 → "1 / 11 페이지")
- OFFSET 의 약점 : `OFFSET 10000` 은 1만 개를 세고 버린 뒤 10개 → 뒤 페이지일수록 느리다 → 큰 서비스는 키셋 페이징(`WHERE id < 마지막id`)

| 구분 | Page (오늘) | Slice |
|---|---|---|
| count SQL | 있음 | 없음 |
| 알 수 있는 것 | 전체 개수, 전체 페이지 수 | 다음 페이지가 있는지만 |
| 어울리는 화면 | 페이지 번호 | 더보기, 무한 스크롤 |

#### 5. 검색 (JPQL `@Query`)

- 메서드 이름으로 만들면 `findByTitleContainingOrContentContaining(...)` 처럼 너무 길다 → JPQL 로 직접 쓴다
- JPQL 은 SQL 과 거의 같지만 **테이블 · 컬럼이 아니라 엔티티 · 필드 이름**으로 쓴다 (`posts` 가 아니라 `Post`)

```java
@Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% OR p.content LIKE %:keyword%")
Page<Post> search(@Param("keyword") String keyword, Pageable pageable);
```

| 조각 | 뜻 |
|---|---|
| `Post p` | 엔티티 Post 를 p 라고 부른다 |
| `:keyword` | 값이 들어갈 자리 — `@Param("keyword")` 와 이름이 같아야 한다 |
| `%:keyword%` | 자리 앞뒤에 `%` → "검색어가 들어간" |
| `Pageable pageable` | 맨 뒤에 두면 ORDER BY · LIMIT · count 를 스프링이 붙여 준다 |

| `@RequestParam` 모습 | 주소에 값이 없으면 | 어디에 |
|---|---|---|
| `@RequestParam(defaultValue = "0") int page` | "0" 을 대신 넣는다 | 페이지 번호 (숫자는 null 불가) |
| `@RequestParam(required = false) String keyword` | null (오류 아님) | 검색어 (없어도 되는 값) |
| `@RequestParam String keyword` | 400 오류 | 꼭 필요한 값 (기본 required = true) |

- 검색어를 화면에 다시 넘기는 이유 : HTTP 는 무상태(stateless) → 앞 요청의 검색어를 기억하지 못한다. 2페이지 주소 = `/board?page=1&keyword=스터디` (검색어가 빠지면 전체 글의 2페이지가 된다)

#### 6. 파라미터 바인딩 (SQL 인젝션 방지)

| 구분 | 문자열 이어 붙이기 (하면 안 됨) | 파라미터 바인딩 (오늘) |
|---|---|---|
| 코드 | `"... LIKE '%" + keyword + "%'"` | `@Query` 의 `:keyword` |
| SQL 모양 | 검색어에 따라 바뀜 | 항상 같음 (`like ?`) |
| `' OR 1=1 --` | `LIKE '%' OR 1=1 -- %'` → 전체 글 노출 | 그냥 11글자짜리 문자열 → 0개 |
| 따옴표 처리 | 개발자가 직접 | DB 드라이버가 알아서 |

#### 7. 댓글 엔티티 (`@ManyToOne` 2개, `LAZY`)

- 댓글 기준으로 글 1 : 댓글 N, 회원 1 : 댓글 N → `comments` 테이블(N쪽)에 외래 키 2개 (`post_id`, `member_id`)
- 주소도 "글 아래의 댓글" 모양 : `POST /board/3/comments`

```java
@Entity
@Table(name = "comments")
@Data
public class Comment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 500) // 필수, 500자까지 → varchar(500) not null
    private String content;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)   // 어느 글 → posts.id
    private Post post;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false) // 누가 → member.id
    private Member author;
    @Column(nullable = false)
    private LocalDateTime createdAt;
}
```

| 구분 | 지연 로딩 LAZY (오늘) | 즉시 로딩 EAGER |
|---|---|---|
| 언제 꺼내나 | 쓸 때 (그 전까지 빈 껍데기 프록시) | 댓글과 함께 바로 |
| 기본값 | `@OneToMany` | `@ManyToOne` → 그래서 직접 LAZY 로 바꾼다 |
| 장점 / 단점 | 안 쓰는 데이터는 안 꺼냄 / 쓸 때마다 SQL (→ N+1) | 코드가 단순 / 안 쓰는 글 · 회원까지 매번 조회 |

#### 8. 댓글 쓰기 · PRG 패턴

- `CommentService.write()` : ① 검사(빈 댓글 · 500자 초과 → 예외) ② 찾기(글 - 없으면 404, 작성자 - 로그인한 사람) ③ 저장(`save()` → INSERT)
- 작성자는 화면에서 받지 않는다 → `principal.getName()` (로그인 아이디) 로 서버가 정한다 (남의 이름 쓰기 방지)
- 성공 `redirect:/board/{id}#comments`, 실패 `redirect:/board/{id}?commentError#comments`

| 구분 | `return "board/form"` (9주차 수정 실패) | `return "redirect:/board/3"` (댓글) |
|---|---|---|
| 브라우저 요청 | 1번 | 2번 (POST → 302 → GET) |
| 새로고침하면 | POST 다시 (중복 위험) | GET 만 다시 |
| model 값 | 화면에 그대로 전달 | 사라진다 → 주소 파라미터로 (`?commentError`) |
| 쓰는 때 | 입력값을 살려 다시 보여 줄 때 | 처리가 끝난 뒤 |

| 값을 받는 방법 | 언제 | 오늘의 예 |
|---|---|---|
| DTO (5 · 9주차) | 값이 여러 개 | `PostForm` (제목 + 내용) |
| `@RequestParam` | 값이 1~2개 | `String content` (댓글 내용) |
| `@PathVariable` | 주소 안의 값 | `/board/{postId}/comments` 의 `postId` |

#### 9. 댓글 삭제 (404 · 403 · 관리자)

```java
public void delete(Long id) {
    Comment comment = commentRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "댓글이 존재하지 않습니다.")); // 404
    if (!isAdmin()) checkWriter(comment); // 남의 댓글 → AccessDeniedException → 403
    commentRepository.delete(comment);
}
private boolean isAdmin() { // 역할 목록 중 ROLE_ADMIN 이 하나라도 있으면 true
    return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
}
```

| 구분 | 글 삭제 (9주차) | 댓글 삭제 (오늘) |
|---|---|---|
| 확인 | `checkWriter(post)` | `checkWriter(comment)` |
| 관리자 | 누구 글이든 삭제 | 누구 댓글이든 삭제 |
| 글 주인이 남의 댓글을? | - | 삭제 불가 (댓글 주인이 아님) |

#### 10. 연관 데이터 삭제 (cascade · 삭제 막기)

- 댓글 달린 글을 지우면 500 : `Cannot delete or update a parent row: a foreign key constraint…` (참조 무결성)

| 방법 | 설명 | 장점 | 단점 |
|---|---|---|---|
| 삭제 막기 | 연결된 데이터가 있으면 "삭제할 수 없음" | 간단, 데이터 보존 | 지우고 싶어도 못 지움 |
| 함께 삭제 (cascade) | 글을 지울 때 댓글도 같이 | 깔끔 | 되돌릴 수 없음 |
| 삭제 표시 | "삭제된 글입니다" 로 표시 | 실제 서비스 방식 | 조회마다 걸러야 해서 복잡 |

| 지우는 것 | 연결된 것 | 오늘의 선택 | 이유 |
|---|---|---|---|
| 글 | 댓글 | 함께 삭제 | 글이 없으면 댓글은 의미가 없다 |
| 회원 | 글 · 댓글 | 삭제 막기 | 남이 볼 글, 남이 단 댓글이 사라지면 안 된다 |

```java
// Post.java : 외래 키 주인은 Comment.post → 여기는 mappedBy (읽기 전용)
@OneToMany(mappedBy = "post", cascade = CascadeType.REMOVE)
@ToString.Exclude @EqualsAndHashCode.Exclude // 글 → 댓글 → 글 … toString 무한 반복 방지
private List<Comment> comments = new ArrayList<>();
```

- 글 삭제 로그 : `delete from comments where id=?` (댓글 먼저, cascade) → `delete from posts where id=?`
- 회원 삭제 : `existsByAuthor()` 로 서비스가 먼저 확인 → DB 오류 500 대신 `IllegalArgumentException` → 400 + 안내 문구 (화면은 빨간 안내, API 는 `{"error"}`)

| 메서드 | 돌려주는 값 | SQL 이 하는 일 | 이럴 때 |
|---|---|---|---|
| `findByAuthor(member)` | `List<Post>` | 해당 글을 모두 꺼낸다 | 목록이 필요할 때 |
| `countByAuthor(member)` | `long` | 개수를 끝까지 센다 | 개수가 필요할 때 |
| `existsByAuthor(member)` | `boolean` | 1개만 찾으면 멈춘다 (limit 1) | "있나 없나" 만 궁금할 때 |

| cascade 방법 | 어디에 | 동작 |
|---|---|---|
| `CascadeType.REMOVE` (오늘) | 엔티티 | 글을 지우면 JPA 가 댓글 DELETE 를 먼저 보냄 |
| `CascadeType.ALL` | 엔티티 | 저장 · 삭제 등 모두 함께 |
| `orphanRemoval = true` | 엔티티 | 글의 목록에서 빠진 댓글도 삭제 |
| `ON DELETE CASCADE` | DB 외래 키 | DB 가 직접 지움 (JPA 는 모름) |

#### 11. N+1 문제

| 목록 1페이지에서 | SQL | 횟수 |
|---|---|---|
| 글 10개 | `select ... from posts limit ?,?` | 1 |
| 전체 개수 | `select count(...) from posts` | 1 |
| 글마다 댓글 수 | `select ... from comments where post_id=?` | 10 |
| 작성자 이름 | `select ... from member where id=?` | 1 (모두 admin) |

- 원인 : LAZY 인 `comments` 를 화면이 글마다 `size()` → 글 N개면 댓글 SQL N번 더
- 해결 방법(이름만) : fetch join(한 번에), `@BatchSize`(`post_id IN (...)` 으로 묶기), 댓글 수 컬럼(숫자를 저장)

#### 12. 실행 화면

![단계 1 : 첫 페이지 - 최신 글 10개 + 페이지 번호, "전체 108개", "1 / 11 페이지"](demo/docs/images/week10-list-page1.png)
*단계 1 : 첫 페이지 - 최신 글 10개 + 페이지 번호, "전체 108개", "1 / 11 페이지"*

![단계 1 : 페이지 번호 2 클릭 → 다음 글 10개, 주소는 /board?page=1](demo/docs/images/week10-list-page2.png)
*단계 1 : 페이지 번호 2 클릭 → 다음 글 10개, 주소는 /board?page=1*

![단계 1 : 마지막 페이지 - 남은 글 8개만](demo/docs/images/week10-list-last-page.png)
*단계 1 : 마지막 페이지(11페이지) - 남은 글 8개만*

![단계 2 : "스터디" 검색 - 테스트 글 13개 + 직접 쓴 글 1개, 2페이지](demo/docs/images/week10-search-study.png)
*단계 2 : "스터디" 검색 - 테스트 글 13개 + student1 의 글 1개 = 14개, 2페이지*

![단계 2 : 검색 결과 2페이지 - 주소에 keyword 가 유지된다](demo/docs/images/week10-search-study-page2.png)
*단계 2 : 검색 결과 2페이지 - 주소 `?page=1&keyword=스터디`, 검색어가 유지된다*

![단계 2 : "파이썬" 검색 → 검색 결과가 없습니다](demo/docs/images/week10-search-none.png)
*단계 2 : "파이썬" 검색 → "검색 결과가 없습니다."*

![단계 2 : ' OR 1=1 -- 검색 → 0개 (파라미터 바인딩)](demo/docs/images/week10-search-injection.png)
*단계 2 : `' OR 1=1 --` 검색 → 0개 (SQL 로 실행되지 않고 그냥 글자로 검색)*

![단계 3 : 로그인 안 함 - 댓글 영역 + "로그인하면 댓글을 쓸 수 있습니다."](demo/docs/images/week10-comment-anonymous.png)
*단계 3 : 로그인 안 함 - 댓글 영역 + "로그인하면 댓글을 쓸 수 있습니다."*

![단계 3 : student3 이 student1 의 글에 댓글 → 댓글 위치로 이동, 작성자 = 김학생](demo/docs/images/week10-comment-written.png)
*단계 3 : student3 이 student1 의 글에 댓글 → 댓글 위치(#comments)로 이동, 작성자 = 김학생*

![단계 3 : 빈칸으로 등록 → "댓글은 1~500자로 입력하세요."](demo/docs/images/week10-comment-empty-error.png)
*단계 3 : student1 이 빈칸으로 등록 → "댓글은 1~500자로 입력하세요."*

![단계 3 · 4 : admin 화면 - 작성자 = 관리자, 모든 댓글에 관리자 삭제 버튼](demo/docs/images/week10-comment-admin.png)
*단계 3 · 4 : admin 이 댓글 작성(작성자 = 관리자, 댓글 수 3), 모든 댓글에 관리자 삭제 버튼*

![단계 4 : 글 주인 student1 화면 - student3 의 댓글에는 삭제 버튼 없음](demo/docs/images/week10-comment-owner-view.png)
*단계 4 : 글 주인 student1 화면 - 자기 댓글에만 삭제 버튼, student3 의 댓글에는 없음*

![단계 4 : student3 이 내 댓글 삭제 → "댓글이 삭제되었습니다."](demo/docs/images/week10-comment-deleted.png)
*단계 4 : student3 이 내 댓글 삭제 → "댓글이 삭제되었습니다."*

![단계 5 : 목록 제목 옆 댓글 수](demo/docs/images/week10-list-comment-count.png)
*단계 5 : 목록 제목 옆 [댓글 수] (`@OneToMany` 의 `comments.size()`)*

![단계 5 : 댓글 달린 글 삭제 → "글이 삭제되었습니다." (댓글도 함께 삭제, 500 아님)](demo/docs/images/week10-post-deleted-cascade.png)
*단계 5 : 댓글 달린 글 삭제 → "글이 삭제되었습니다." (cascade 로 댓글 먼저 삭제, 500 아님)*

![단계 6 : 댓글 쓴 writer10 삭제 → "작성한 글이나 댓글이 있는 회원은 삭제할 수 없습니다."](demo/docs/images/week10-member-delete-blocked.png)
*단계 6 : admin 이 댓글 쓴 writer10 삭제 → 500 대신 "작성한 글이나 댓글이 있는 회원은 삭제할 수 없습니다."*

#### 13. 오류 해결표

| 증상 | 원인 → 해결 |
|---|---|
| 페이지 번호가 안 보임 | 컨트롤러에서 `page` 를 안 넘김 (단계 1) |
| 2페이지를 누르면 같은 글 | page 는 0 부터 — `PageRequest.of(page, ...)` 확인 |
| 검색 2페이지에서 전체 글이 나옴 | 컨트롤러에서 `keyword` 를 안 넘김 (단계 2) |
| 서버가 안 켜짐 : `Could not resolve root entity 'posts'` | JPQL 은 엔티티 이름 (`posts` 가 아니라 `Post`) |
| 댓글 영역이 안 보임 | `detail()` 에서 `comments` 를 안 넘김 (단계 3) |
| 댓글 등록 시 403 | 폼에 `th:action` 대신 `action` → CSRF (5주차) |
| 댓글 달린 글 삭제 시 500 | `cascade = CascadeType.REMOVE` 누락 (단계 5) |
| 목록 500 : `Property or field 'comments' cannot be found` | `@OneToMany` 를 넣기 전에 list.html 주석을 풀었다 (단계 5 순서) |
| 회원 삭제 시 500 | `existsByAuthor` 검사 누락 (단계 6) |

#### 14. 시험 대비 체크

- `Pageable` 과 `Page` 의 차이는? 페이지 번호는 몇부터? (0부터)
- `PageRequest.of()` 의 세 값과 `Math.max(page, 0)` 을 쓰는 이유는?
- 페이지 1장에 SQL 이 2번 나가는 이유는? (글 10개 + count) / `Page` 와 `Slice` 의 차이는?
- OFFSET 의 약점과 대안은? (키셋 페이징)
- JPQL 이 SQL 과 다른 점은? (엔티티 · 필드 이름) / `:keyword` 와 `@Param` 의 관계는?
- `' OR 1=1 --` 이 0개인 이유는? (파라미터 바인딩)
- `@RequestParam` 의 `defaultValue` · `required = false` 차이는?
- LAZY 와 EAGER 의 차이, `@ManyToOne` 의 기본값은? (EAGER)
- 댓글 작성자를 화면에서 받지 않는 이유는?
- PRG 패턴이란? redirect 후 model 값은? (사라진다 → 주소 파라미터)
- `mappedBy` 의 뜻과 외래 키 주인은? / `@ToString.Exclude` 를 쓰는 이유는?
- 글 → 댓글은 cascade, 회원 → 글 · 댓글은 삭제 막기인 이유는?
- 회원 삭제 오류가 500 → 400 으로 바뀐 이유는? / `existsBy` 가 `countBy` 보다 나은 때는?
- N+1 문제란? 해결 방법 이름 3가지는?

### 10주차 연습문제 - 내가 쓴 글 페이징 & 작성자 검색

- ① 내가 쓴 글 페이징 : `GET /board/my?page=0` → 내 글만 10개씩 + 페이지 번호
  - [PostRepository.java](demo/src/main/java/com/example/demo/model/repository/PostRepository.java) : `findByAuthor_Username(String username, Pageable pageable)` (9주차의 `List` + `OrderByIdDesc` 대신 정렬·10개씩을 `Pageable` 이 맡는다)
  - [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) : `findMyPosts(username, page)` 가 `Page<Post>` 를 돌려준다, 페이지 설정은 `pageRequest(page)` 로 목록·검색과 함께 사용
  - [BoardController.java](demo/src/main/java/com/example/demo/controller/BoardController.java) : `myPosts()` 가 `page` 와 `pageUrl`(`/board/my`)을 넘김 → 페이지 링크가 `/board/my?page=1` 로 이어진다
- ② 작성자 검색 : 검색 범위 선택 상자(제목+내용 / 작성자)
  - `PostRepository.searchByWriter()` : JPQL `SELECT p FROM Post p WHERE p.author.name LIKE %:name%` → `posts JOIN member` (작성자 이름으로 검색)
  - `PostService.findPage(keyword, type, page)` : `type` 이 `writer` 면 작성자 검색, 아니면 제목+내용 검색
  - `BoardController.list()` : `@RequestParam(defaultValue = "all") String type` 를 받아 `type` 을 넘김 → [list.html](demo/src/main/resources/templates/board/list.html)의 선택 상자가 보이고, 선택값·페이지 링크(`type=writer`)가 유지된다

  | 검색 범위 | JPQL | SQL 로 바꾸면 |
  |---|---|---|
  | 제목+내용 (단계 2) | `p.title LIKE … OR p.content LIKE …` | `posts` 만 조회 |
  | 작성자 (연습문제) | `p.author.name LIKE …` | `posts JOIN member` (자동) |

  | # | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | ① | admin 로그인 → 내가 쓴 글 (글 105개) | 10개 + 페이지 번호 | ✓ |
  | ① | 2페이지 클릭 | 다음 10개, 주소 `/board/my?page=1` | ✓ |
  | ① | 로그인 안 하고 `/board/my` | 로그인 화면 | ✓ |
  | ② | 범위 "작성자" + "홍길" 검색 | 홍길동의 글만, 선택 상자 "작성자" 유지 | ✓ |
  | ② | 작성자 "관리자" 검색 결과 2페이지 | `type=writer` 가 유지되어 2페이지도 작성자 검색 결과 | ✓ |

- 테스트 : [PagingCommentTests.java](demo/src/test/java/com/example/demo/PagingCommentTests.java)에 3개 추가 (내가 쓴 글 페이징, 작성자 검색, 작성자 검색 2페이지 유지) → 총 21개

#### 실행 화면

![① admin 의 내가 쓴 글 - 10개씩 + 페이지 번호](demo/docs/images/week10-ex1-my-posts.png)
*① admin 의 "내가 쓴 글" - 내 글만 10개씩 + 페이지 번호*

![① 내가 쓴 글 2페이지 - 주소 /board/my?page=1](demo/docs/images/week10-ex1-my-posts-page2.png)
*① 2페이지 - 주소 `/board/my?page=1` (페이지 링크가 `/board/my` 로 이어진다)*

![② 작성자 "홍길" 검색 → 홍길동의 글만](demo/docs/images/week10-ex2-writer-search.png)
*② 검색 범위 "작성자" + "홍길" → 홍길동(student1)의 글만*

![② 작성자 "관리자" 검색 결과 2페이지 - type=writer 유지](demo/docs/images/week10-ex2-writer-search-page2.png)
*② 작성자 "관리자" 검색 결과 2페이지 - 주소에 `type=writer` 가 유지되어 선택 상자도 "작성자"*

## 11주차 - 신청 바구니와 트랜잭션

11주차 파일 업로드 + 신청 바구니 + 트랜잭션 완료

- 교수님 제공 코드 적용 : [board/list.html · detail.html · form.html](demo/src/main/resources/templates/board)(모집 배지, 포스터, 정원 칸), [cart.html](demo/src/main/resources/templates/cart.html)(신청 바구니 + 내 신청 내역), [FileStore.java](demo/src/main/java/com/example/demo/model/service/FileStore.java)(업로드 저장소), [error/413.html](demo/src/main/resources/templates/error/413.html)(파일이 너무 큽니다), 테스트 이미지 · 신청 테스트 SQL
- 자바 파일
  - 단계 1 모집글 : [Post.java](demo/src/main/java/com/example/demo/model/domain/Post.java) `capacity`(정원, null 이면 일반 글) · `appliedCount`(신청 인원) · `posterFile` + `isRecruit()` · `isFull()` · `getRemaining()`, [PostForm.java](demo/src/main/java/com/example/demo/model/dto/PostForm.java) `capacity`, [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) `validate()` 에서 모집 인원 1~100명 검사
  - 단계 2 포스터 업로드 : `PostForm` 에 `MultipartFile poster`, `PostService.write()` 에서 `fileStore.save()` → 파일 이름만 DB 에, [WebConfig.java](demo/src/main/java/com/example/demo/config/WebConfig.java)(신규) `/uploads/**` → `file:uploads/`, [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) `/uploads/**` permitAll, [application.properties](demo/src/main/resources/application.properties) `max-file-size=5MB` · `max-request-size=10MB`
  - 단계 3 신청 바구니 : [CartController.java](demo/src/main/java/com/example/demo/controller/CartController.java)(신규) `GET /cart` · `POST /cart/{postId}`(담기) · `POST /cart/{postId}/remove`(빼기), 세션에 `LinkedHashSet<Long>` (모집글 번호만), `PostService.findAllById()`
  - 단계 4 신청 확정 : [Enrollment.java](demo/src/main/java/com/example/demo/model/domain/Enrollment.java)(신규, `enrollments` 테이블), [EnrollmentRepository.java](demo/src/main/java/com/example/demo/model/repository/EnrollmentRepository.java)(신규, `existsByMemberAndPost`, `findByMember_UsernameOrderByIdDesc`), [EnrollmentService.java](demo/src/main/java/com/example/demo/model/service/EnrollmentService.java)(신규, `confirm()` = 검사 → INSERT → 인원 + 1), `POST /cart/confirm` + flash 메시지
  - 단계 5 트랜잭션 : `confirm()` 위에 `@Transactional` 한 줄 → 하나라도 실패하면 모두 롤백
  - `.gitignore` 에 `uploads/` (올린 사진은 깃에 올리지 않는다)

  | 주소 | 비로그인 | USER | 비고 |
  |---|---|---|---|
  | `GET /uploads/{파일}` | ✓ | ✓ | 포스터는 누구나 (올리기는 글쓰기라 로그인) |
  | `GET /cart` | 로그인 화면 | ✓ | 바구니 + 내 신청 내역 |
  | `POST /cart/{postId}`, `/cart/{postId}/remove` | 로그인 화면 | ✓ | 일반 글은 담지 않는다 |
  | `POST /cart/confirm` | 로그인 화면 | ✓ | 성공하면 바구니 비움, 실패하면 그대로 |

- 확인 표

  | 단계 | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | 1 | admin : 모집 인원 5 로 글쓰기 | 정원 5 · 신청 0 · 남은 자리 5, 목록 "모집 0/5" | ✓ |
  | 1 | 모집 인원을 비우고 글쓰기 | 일반 글 | ✓ |
  | 1 | 모집 인원 0 또는 101 | "모집 인원은 1~100명으로 입력하세요." | ✓ |
  | 2 | 포스터_스프링스터디.png | 상세에 포스터, `uploads/` 에 UUID 이름 파일 | ✓ |
  | 2 | 로그아웃 후 같은 상세 | 포스터가 보인다 | ✓ |
  | 2 | 가짜이미지.png | "이미지 파일이 아닙니다." | ✓ |
  | 2 | 큰사진_3MB.jpg / 큰사진_7MB.jpg | 성공 (5MB 설정 후) / 413 | ✓ |
  | 3 | 2개 더 담기, 같은 글 한 번 더 | 3개 (중복 없음), 목록 배지 3 | ✓ |
  | 3 | student3 (다른 창) 바구니 | 빈 바구니 (세션이 다름) | ✓ |
  | 4 | A 확정 / A 다시 확정 | "1개 … 확정", A 1/5 / "이미 신청한 모집글입니다" | ✓ |
  | 5 | B, C 확정 중 C 마감 | "정원이 마감되었습니다 : C", B 는 0/5 그대로 (롤백) | ✓ |

### 11주차 정리

> 실행 화면은 캡처용 서버(H2 메모리 DB)에 `11주차_신청테스트.sql` 과 같은 데이터(모집글 A · B 정원 5, C 정원 1)를 넣고 찍었다.

#### 1. 오늘의 핵심 한 줄

- 게시글을 **모집글**(정원 · 포스터)로 키우고, **세션 바구니**에 담았다가 **한 번에 확정**한다. 여러 작업은 `@Transactional` 로 **모두 되거나, 하나도 안 되게** 묶는다.

#### 2. 트렌드 - 파일 업로드 · 장바구니 · 트랜잭션

| 파일 저장 위치 | 예 | 장점 | 단점 |
|---|---|---|---|
| 서버 폴더 (오늘) | 작은 사이트, 학교 과제 | 바로 구현 | 서버를 여러 대로 늘리면 파일이 흩어짐 |
| DB 에 통째로 (BLOB) | 작은 첨부 파일 | 글과 함께 백업 | DB 가 무거워진다 |
| 클라우드 저장소 (S3) | 인스타그램, 쇼핑몰 | 용량 걱정 없음, CDN | 비용, 설정 |

| 장바구니 보관 | 언제 사라지나 | 다른 기기에서 | 쓰는 곳 |
|---|---|---|---|
| 쿠키 · 브라우저 저장소 | 사용자가 지울 때 | 안 보임 | 비로그인 장바구니 |
| 세션 (오늘) | 로그아웃 · 30분 동안 요청 없을 때 | 안 보임 | 잠깐 담아 두는 바구니 |
| DB | 사용자가 뺄 때 | 보임 | 대형 쇼핑몰, 수강신청 |

| 생활 속 트랜잭션 | 한 묶음으로 처리할 작업 | 하나라도 실패하면 |
|---|---|---|
| 은행 이체 | 내 계좌 출금 + 상대 계좌 입금 | 출금도 취소 |
| 쇼핑몰 결제 | 주문 저장 + 재고 차감 + 포인트 사용 | 주문 전체 취소 |
| 우리 신청기 (오늘) | 바구니의 모집글 3개 신청 | 3개 모두 취소 |

#### 3. 실습 순서

| 단계 | 하는 일 | 문제 / 해결 |
|---|---|---|
| 0 | 제공 코드 복사 | - |
| 1 | 모집글 (정원, 남은 자리) | 새 테이블 없이 `Post` 확장 |
| 2 | 포스터 업로드 | 3MB 사진이 413 → 크기 설정 |
| 3 | 신청 바구니 (세션) | 담기 · 빼기, 중복 없음 |
| 4 | 신청 확정 | **실패했는데 일부만 신청된다** |
| 5 | `@Transactional` | 모두 롤백 |

##### 화면 ↔ 컨트롤러 약속

| 화면 | 주소 | 필요한 값 | 언제 |
|---|---|---|---|
| `board/list · detail` | `GET /board`, `/board/{id}` | `Post` 의 `capacity`, `appliedCount`, `posterFile` | 단계 1 |
| `board/form` | `POST /board/write` | `PostForm` 의 `capacity`, `poster` | 단계 1 · 2 |
| `cart.html` | `GET /cart` | `cartPosts` (담은 모집글) | 단계 3 |
| | | `enrollments` (내 신청 내역), `message` / `error` | 단계 4 |

#### 4. 게시글 → 모집글 (`Post` 확장)

- 새 테이블을 만들지 않는다 : 정원이 있으면 모집글, 없으면(null) 일반 글 → 목록 · 검색 · 댓글을 그대로 쓴다
- 남은 자리는 DB 에 저장하지 않고 계산한다 (정원 - 신청 인원)

```java
private Integer capacity;              // 정원 (Integer → null 가능 = 일반 글)
@Column(nullable = false)
private int appliedCount = 0;          // 신청 인원 (확정마다 +1)
private String posterFile;             // uploads/ 에 저장된 파일 이름만

public boolean isRecruit() { return capacity != null; }                          // 모집글인가
public boolean isFull()    { return isRecruit() && appliedCount >= capacity; }   // 마감인가
public int getRemaining()  { return isRecruit() ? capacity - appliedCount : 0; } // 남은 자리
```

| 화면에 쓰는 이름 | 호출되는 메서드 | DB 칸 | 값을 만드는 방법 |
|---|---|---|---|
| `${post.recruit}` | `isRecruit()` | X | `capacity != null` |
| `${post.full}` | `isFull()` | X | `appliedCount >= capacity` |
| `${post.remaining}` | `getRemaining()` | X | `capacity − appliedCount` |

- Thymeleaf(정확히는 SpEL)는 `get` 이나 `is` 를 붙인 메서드를 찾아 호출한다 → 필드가 없어도 화면에서 쓸 수 있다
- 재시작 로그 : `alter table posts add column applied_count integer not null` / `capacity integer` / `poster_file varchar(255)` (`ddl-auto=update`, 운영 서버에서는 쓰지 않는다)
- `validate()` : `capacity != null && (capacity < 1 || capacity > 100)` → "모집 인원은 1~100명으로 입력하세요."

#### 5. 파일 업로드 (`MultipartFile` · `FileStore`)

- 폼에 `enctype="multipart/form-data"` → 글자와 파일을 조각(part)으로 나눠 함께 보낸다 (없으면 파일 이름만 간다)
- `PostForm` 의 `MultipartFile poster` 가 `<input type="file" name="poster">` 와 이름으로 자동 연결

| `MultipartFile` 메서드 | 뜻 | 예 |
|---|---|---|
| `isEmpty()` | 파일을 안 골랐나 | 포스터 없는 글 → true |
| `getOriginalFilename()` | 사용자 PC 의 파일 이름 | 믿으면 안 됨 |
| `getContentType()` | 브라우저가 붙인 종류 | `image/png` (바꿀 수 있다) |
| `getSize()` · `getInputStream()` | 크기 · 파일 내용 | 29862 바이트 |

| 업로드 보안 4원칙 (`FileStore.save()`) | 지키지 않으면 | FileStore 에서 |
|---|---|---|
| ① 확장자 허용 목록 | `.jsp` · `.html` 을 올려 실행 | jpg · png · gif · webp 만 |
| ② 내용 확인 | 이름만 `.png` 인 스크립트 | 첫 바이트 (PNG = `89 50 4E 47`) |
| ③ 이름은 서버가 | 같은 이름 덮어쓰기, `../../` 로 다른 폴더 | UUID (예 : `3f84…c2.png`) |
| ④ 별도 폴더 | 웹 폴더(static)에 두면 바로 노출 · 실행 | 프로젝트/`uploads/` |

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")      // 주소 : /uploads/파일이름
                .addResourceLocations("file:uploads/"); // 실제 위치 : 프로젝트 폴더/uploads/
    }
}
```

| 구분 | static 폴더 | uploads/ (오늘) |
|---|---|---|
| 실행 중에 저장하면 | 재시작 전엔 안 보일 수 있음 | 바로 보인다 |
| 배포(jar)하면 | jar 안이라 쓸 수 없다 | 서버 폴더에 그대로 |
| GitHub | 사용자 사진이 소스와 섞임 | `.gitignore` 로 제외 |

| 크기 제한 (겹으로) | 무엇으로 | 넘으면 |
|---|---|---|
| ① 브라우저 | form.html 자바스크립트 (`file.size`) | 알림 — 우회 가능, 안내용 |
| ② 스프링 : 파일 1개 | `max-file-size=5MB` (기본 1MB) | 413 (7MB 사진) |
| ③ 스프링 : 요청 전체 | `max-request-size=10MB` | 413 (합계 10MB 초과) |

- 크기 제한 `-1`(무제한)은 금지 — 수 GB 파일로 디스크 · 메모리를 채우는 DoS 공격에 노출
- 실제 요청 : `Content-Type: multipart/form-data; boundary=…` → 구분선 사이에 `_csrf` · `title` · `content` · `capacity` · `poster`(filename, `image/png`, `\x89PNG…`) 조각

#### 6. 신청 바구니 (세션)

- 세션 = 서버 메모리에 사용자마다 보관함 1개, 브라우저는 번호표(`JSESSIONID` 쿠키, HttpOnly)만 가진다
- 바구니에는 **모집글 번호만** 담는다 → 남은 자리는 볼 때마다 DB 에서 새로 (`findAllById(ids)` = `WHERE id IN (?, ?, ?)`)

```java
@PostMapping("/{postId}") // 담기 : POST /cart/3
public String add(@PathVariable Long postId, HttpSession session) {
    Post post = postService.findById(postId);                    // 없는 글이면 404
    if (!post.isRecruit()) return "redirect:/board/" + postId;   // 일반 글은 담지 않는다
    getCart(session).add(postId);                                // Set : 같은 글을 두 번 담아도 1개
    return "redirect:/cart";                                     // PRG (10주차)
}

@SuppressWarnings("unchecked")
private Set<Long> getCart(HttpSession session) {
    Set<Long> cart = (Set<Long>) session.getAttribute("cart");
    if (cart == null) {
        cart = new LinkedHashSet<>(); // 중복 없음 + 담은 순서 기억
        session.setAttribute("cart", cart);
    }
    return cart;
}
```

| 데이터 | 저장 위치 | 이유 |
|---|---|---|
| 로그인 정보 | 세션 (5주차) | 로그인한 동안만 |
| 신청 바구니 (오늘) | 세션 | 확정 전 임시 목록 |
| 신청 내역 (오늘) | DB (`enrollments`) | 오래 남고, 정원 계산에 쓴다 |
| 남은 자리 | DB 에서 계산 | 다른 사람 신청으로 계속 바뀐다 |

| 구분 | 세션 바구니 (오늘) | DB 바구니 |
|---|---|---|
| 보관 | 서버 메모리 | 테이블 (cart_items) |
| 사라지는 때 | 로그아웃, 30분 동안 요청 없음, 서버 재시작 | 사용자가 뺄 때 |
| 휴대폰 ↔ PC | 따로 | 같은 바구니 |
| 서버 여러 대 | 공유 장치 필요 (Redis 세션 등) | 문제없음 |

- 담기 · 빼기는 상태를 바꾸는 요청이라 GET 이 아니라 POST (CSRF 보호 대상)
- Set 을 고치기만 해도 반영되는 이유 : 서버 메모리의 세션이 같은 객체를 가리키기 때문

#### 7. 신청 확정 (`Enrollment` · `EnrollmentService`)

- 모집글 하나마다 ① 검사(SELECT, 이미 신청? 마감?) ② 신청 내역 INSERT ③ 신청 인원 + 1 UPDATE → 바구니에 3개면 테이블 2개에 쓰기 6번

```java
@Entity
@Table(name = "enrollments")
@Data
public class Enrollment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "member_id", nullable = false)
    private Member member; // 신청한 회원
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "post_id", nullable = false)
    private Post post;     // 신청한 모집글
    @Column(nullable = false)
    private LocalDateTime createdAt;
}
```

| 메서드 | 만들어지는 SQL | 비슷한 것 |
|---|---|---|
| `existsByMemberAndPost` | `... WHERE member_id=? AND post_id=?` | 10주차 `existsByAuthor` |
| `findByMember_UsernameOrderByIdDesc` | `... JOIN member ... WHERE username=? ORDER BY id DESC` | 10주차 `findByAuthor_Username` |

| 테이블 | 무엇 | 외래 키 | 주차 |
|---|---|---|---|
| posts | 글 · 모집글 | member_id | 9주차 |
| comments | 댓글 | post_id, member_id | 10주차 |
| enrollments | 신청 내역 | post_id, member_id | 11주차 |

```java
@Transactional // 단계 5 : 하나라도 실패하면 모두 취소 (롤백)
public int confirm(String username, Collection<Long> postIds) {
    if (postIds.isEmpty()) throw new IllegalStateException("바구니가 비어 있습니다.");
    Member member = memberRepository.findByUsername(username).orElseThrow(...);
    for (Long postId : postIds) {
        Post post = postRepository.findById(postId).orElseThrow(...);
        if (enrollmentRepository.existsByMemberAndPost(member, post))
            throw new IllegalStateException("이미 신청한 모집글입니다 : " + post.getTitle());
        if (post.isFull()) // 담을 때는 자리가 있었지만, 그사이 마감됐을 수 있다
            throw new IllegalStateException("정원이 마감되었습니다 : " + post.getTitle());
        // ① INSERT 신청 내역  ② UPDATE 신청 인원 + 1
    }
    return postIds.size();
}
```

| redirect 후 값 전달 | 쓴 곳 | 특징 |
|---|---|---|
| 주소 파라미터 `?commentError` | 10주차 댓글 | 주소에 보인다, 짧은 표시용 |
| flash `addFlashAttribute` | 오늘 | 다음 화면에 딱 한 번, 새로고침하면 사라짐 |

#### 8. 트랜잭션 (`@Transactional`) - 일부만 신청되는 문제

- 단계 4 (없음) : 리포지토리의 `save()` 는 혼자서 트랜잭션을 시작하고 **바로 커밋** → B 저장 · 커밋 후 C 에서 예외가 나도 B 는 그대로 남는다 → 다시 확정하면 "이미 신청 : B" → 영영 확정할 수 없다
- 단계 5 (`@Transactional`) : `confirm()` 하나가 트랜잭션 → 안의 `save()` 는 **참여**(Participating in existing transaction) → 예외가 나면 **Rolling back** → B 의 INSERT 도 취소

| 같은 시나리오 (B, C 확정 중 C 마감) | 단계 4 (없음) | 단계 5 (`@Transactional`) |
|---|---|---|
| 화면 안내 | "정원 마감 : C" | 같음 |
| B 신청 내역 | 저장됨 | 없음 |
| B 신청 인원 | 1 / 5 | 0 / 5 |
| 바구니 | B, C | B, C (C 빼고 다시 확정 → 성공) |

| 로그 | 단계 4 | 단계 5 |
|---|---|---|
| 트랜잭션 이름 | `SimpleJpaRepository.save` (여러 번) | `EnrollmentService.confirm` (1번) |
| `save()` 할 때 | Creating new … → Committing | Participating in existing |
| 예외가 나면 | 이미 커밋됨 | Rolling back |
| UPDATE posts | `save()` 즉시 | 커밋 직전에 (롤백이면 안 나감) |

| ACID | 뜻 | 신청 확정에서 |
|---|---|---|
| Atomicity 원자성 | 모두 되거나, 하나도 안 되거나 | B · C 모두 or 모두 취소 (오늘) |
| Consistency 일관성 | 규칙이 깨지지 않는다 | 신청 내역 수 = 신청 인원 |
| Isolation 격리성 | 동시에 해도 끼어들지 않는다 | 마지막 자리 동시 신청 → 13주차 |
| Durability 지속성 | 커밋한 것은 사라지지 않는다 | 서버가 꺼져도 남는다 |

#### 9. 프록시와 함정 · 변경 감지

- 스프링은 `EnrollmentService` 앞에 대리 객체(프록시)를 세워 트랜잭션을 시작 · 커밋 · 롤백한다 (10주차 LAZY 프록시와 같은 생각)

| 함정 | 예 | 결과 | 해결 |
|---|---|---|---|
| ① 체크 예외 | `throw new IOException()` | 커밋된다 (기본은 RuntimeException · Error 만 롤백) | RuntimeException 또는 `rollbackFor` |
| ② 예외를 삼킨다 | `confirm()` 안에서 try-catch 후 무시 | 예외가 프록시까지 안 가서 커밋 | 서비스 밖(컨트롤러)에서 잡는다 |
| ③ 같은 클래스 안 호출 | `this.confirm()` | 프록시를 안 거쳐 트랜잭션 없음 | 다른 빈에서 호출 |
| ④ 파일은 롤백 안 됨 | DB 실패 후 이미 저장한 포스터 | uploads 에 쓰레기 파일 | DB 성공 후 저장 · 실패 시 삭제 |

- 변경 감지(dirty checking) : 트랜잭션 안에서 꺼낸 엔티티는 JPA 가 지켜본다 → 값을 바꾸기만 해도 커밋할 때 UPDATE (오늘은 읽기 쉽게 `save()` 를 남겨 두고, 연습 ① 신청 취소에서 뺀다)

| 구분 | 트랜잭션 밖 (단계 4) | 트랜잭션 안 (단계 5) |
|---|---|---|
| `findById()` 로 꺼낸 Post | 꺼내자마자 관리 끝 | 커밋까지 관리 |
| `setAppliedCount()` 만 | DB 그대로 | 커밋 때 UPDATE |
| `save()` 를 쓰면 | 그때 바로 UPDATE (커밋) | 이미 관리 중 → 커밋 때 한 번 |

#### 10. 실행 화면

![단계 1 · 2 : 글쓰기 - 모집 인원 5, 포스터_스프링스터디.png 선택](demo/docs/images/week11-write-form.png)
*단계 1 · 2 : admin 글쓰기 - "특강·스터디 모집" 칸에 모집 인원 5, 포스터_스프링스터디.png*

![단계 1 · 2 : 모집글 상세 - 포스터, 정원 5 · 신청 0 · 남은 자리 5, 진행 막대, 바구니 담기](demo/docs/images/week11-recruit-detail.png)
*단계 1 · 2 : 상세 - 포스터, "정원 5명 · 신청 0명 · 남은 자리 5", 진행 막대, 신청 바구니에 담기 버튼*

![단계 1 : 목록 - 모집글 제목 앞 "모집 0/5" · "모집 0/1" 배지](demo/docs/images/week11-list-recruit.png)
*단계 1 : 목록 - 모집글 제목 앞 "모집 0/5" 배지, 일반 글은 배지 없음*

![단계 1 : 모집 인원 0 → "모집 인원은 1~100명으로 입력하세요."](demo/docs/images/week11-capacity-error.png)
*단계 1 : 모집 인원 0 → 서버가 막는다 "모집 인원은 1~100명으로 입력하세요."*

![단계 2 : 로그아웃 상태에서도 포스터가 보인다](demo/docs/images/week11-poster-anonymous.png)
*단계 2 : 로그아웃 상태에서도 포스터가 보인다 (`/uploads/**` permitAll), "로그인하면 신청할 수 있습니다."*

![단계 2 : 가짜이미지.png → "이미지 파일이 아닙니다."](demo/docs/images/week11-fake-image-error.png)
*단계 2 : 이름만 .png 인 가짜이미지.png → 첫 바이트 검사에서 "이미지 파일이 아닙니다."*

![단계 2 : 큰사진_7MB.jpg → 413 파일이 너무 큽니다](demo/docs/images/week11-413.png)
*단계 2 : 5MB 를 넘는 큰사진_7MB.jpg → 413 "파일이 너무 큽니다" (3MB 사진은 5MB 설정 후 성공)*

![단계 3 : student1 바구니에 1개](demo/docs/images/week11-cart-one.png)
*단계 3 : student1 - 모집글 상세 → 바구니에 담기 → 바구니 화면에 1개*

![단계 3 : 2개 더 담고 같은 글 한 번 더 → 3개 (중복 없음)](demo/docs/images/week11-cart-three.png)
*단계 3 : 2개 더 담고 같은 글을 한 번 더 담아도 3개 (Set → 중복 없음), 담은 순서 유지*

![단계 3 : 목록 위 신청 바구니 배지 3](demo/docs/images/week11-list-cart-badge.png)
*단계 3 : 목록 위 "신청 바구니 3" 배지*

![단계 3 : student3 (다른 창) → 빈 바구니](demo/docs/images/week11-cart-other-session.png)
*단계 3 : student3 (다른 창) → 빈 바구니 (세션이 다르다)*

![단계 4 : A 확정 → "1개 모집글 신청이 확정되었습니다.", 내 신청 내역 A 1/5](demo/docs/images/week11-confirm-success.png)
*단계 4 : A 만 남기고 모두 신청 확정 → "1개 모집글 신청이 확정되었습니다.", 바구니 비움, 내 신청 내역에 A (1/5)*

![단계 4 : A 다시 담아 확정 → "이미 신청한 모집글입니다"](demo/docs/images/week11-already-enrolled.png)
*단계 4 : A 를 다시 담아 확정 → "이미 신청한 모집글입니다 : …A…" (바구니는 그대로)*

![단계 5 : student3 이 C 확정 → C 마감 (1/1)](demo/docs/images/week11-c-full-by-student3.png)
*단계 5 : student3 이 C 를 먼저 확정 → C 마감 (1/1)*

![단계 5 : student1 이 B, C 확정 → "정원이 마감되었습니다 : C", 내 신청 내역에 B 없음](demo/docs/images/week11-full-rollback.png)
*단계 5 : student1 이 B, C 확정 → "정원이 마감되었습니다 : C" - 내 신청 내역에 B 가 없다 (A 만) = 롤백*

![단계 5 : B 상세 - 신청 0명, 남은 자리 5 그대로](demo/docs/images/week11-rollback-b-detail.png)
*단계 5 : B 상세 - 신청 0명 · 남은 자리 5 그대로 (`@Transactional` 이 없으면 1/5 가 남는다)*

![단계 5 : 목록 - A 모집 1/5, B 모집 0/5, C 마감](demo/docs/images/week11-list-after-rollback.png)
*단계 5 : 목록 - A "모집 1/5", B "모집 0/5", C "마감"*

#### 11. 오류 해결표

| 증상 | 원인 → 해결 |
|---|---|
| 목록 500 : `Property or field 'recruit' cannot…` | `Post` 를 고치기 전에 board 화면을 덮어썼다 (단계 1 순서) |
| 모집 인원을 넣어도 일반 글 | `PostForm` 에 `capacity` 없음 또는 `setCapacity` 누락 |
| 포스터를 골랐는데 저장 안 됨 | form 에 `enctype="multipart/form-data"` 누락 |
| 포스터가 엑스박스 | `WebConfig` 누락, 또는 시큐리티 `/uploads/**` 누락 |
| 3MB 사진이 413 | `max-file-size` 설정 누락 (기본 1MB) |
| 바구니 담기 404 | `@RequestMapping("/cart")` · `@PostMapping("/{postId}")` 확인 |
| 모두 신청 확정이 400 | `@PostMapping("/confirm")` 누락 → `/{postId}` 가 "confirm" 을 번호로 읽다 실패 |
| 실패했는데 일부만 신청됨 | `@Transactional` 누락 (단계 5) → 신청테스트.sql ② 초기화 후 다시 |

#### 12. 시험 대비 체크

- 모집글을 새 테이블 대신 `Post` 확장으로 만든 이유는? `capacity` 가 `Integer` 인 이유는? (null = 일반 글)
- 남은 자리를 DB 에 저장하지 않는 이유는? `${post.remaining}` 이 동작하는 이유는? (SpEL 의 get/is 규칙)
- `enctype="multipart/form-data"` 가 없으면? / `MultipartFile` 의 주요 메서드는?
- 업로드 보안 4원칙과 각각을 지키지 않으면 생기는 일은?
- 파일을 static 이 아니라 uploads 에 두는 이유는? / 크기 제한 기본값과 413 의 뜻은?
- 바구니를 세션에 두는 이유와 단점은? 세션에 번호만 담는 이유는?
- `LinkedHashSet` 을 쓰는 이유는? (중복 없음 + 순서)
- flash attribute 와 주소 파라미터의 차이는?
- `save()` 마다 커밋되면 생기는 문제는? `@Transactional` 을 붙이면 로그가 어떻게 바뀌나?
- ACID 각각의 뜻은?
- 트랜잭션 함정 4가지는? (체크 예외, 예외 삼키기, 같은 클래스 호출, 파일)
- 변경 감지(dirty checking)란?

### 11주차 연습문제 - 신청 취소 & 신청자가 있는 모집글 삭제 정리

- ① 신청 취소 : 내 신청 내역의 취소 버튼 → `POST /cart/enrollments/{id}/cancel`
  - [CartController.java](demo/src/main/java/com/example/demo/controller/CartController.java) `cancel()` → "신청이 취소되었습니다." flash 메시지, [cart.html](demo/src/main/resources/templates/cart.html) 연습 ① 주석을 풀어 취소 버튼 표시
  - [EnrollmentService.java](demo/src/main/java/com/example/demo/model/service/EnrollmentService.java) `cancel()` : `@Transactional`, 없는 신청 404, 본인 신청이 아니면 403(`AccessDeniedException`), 신청 내역 DELETE + `post.setAppliedCount(… - 1)` (**`save()` 없이 변경 감지**로 커밋 때 UPDATE)
- ② 삭제 정리 : 신청자가 있는 모집글을 지우면 500 (10주차 "댓글 달린 글 삭제" 와 같은 외래 키 문제)
  - [PostService.java](demo/src/main/java/com/example/demo/model/service/PostService.java) `delete()` : `enrollmentRepository.existsByPost(post)` 면 `IllegalStateException` → [BoardController.java](demo/src/main/java/com/example/demo/controller/BoardController.java) 가 `?deleteError` 로 상세에 돌아가 "신청자가 있는 모집글은 삭제할 수 없습니다."
  - [MemberService.java](demo/src/main/java/com/example/demo/model/service/MemberService.java) `deleteMember()` : `existsByMember(member)` 면 삭제 막기 (화면 안내, API 400)
  - 글을 지우면 포스터 파일도 삭제 : DB 삭제 성공 **후** `fileStore.delete(post.getPosterFile())` (함정 ④)

  | 연관 데이터 | 선택 | 이유 |
  |---|---|---|
  | 글 → 댓글 (10주차) | 함께 삭제 | 글이 없으면 댓글도 의미 없음 |
  | 모집글 → 신청 내역 | 막기 | 신청한 사람이 있는데 몰래 사라지면 안 된다 |
  | 회원 → 신청 내역 | 막기 | 신청 인원 계산이 어긋난다 |

  | # | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | ① | student1 : 신청 취소 | "신청이 취소되었습니다.", 신청 인원 - 1 | ✓ |
  | ① | 남의 신청 번호로 취소 요청 | 403 | ✓ |
  | ① | 마감된 C 를 student3 이 취소 | C 가 다시 모집 중 | ✓ |
  | ② | 신청자 있는 모집글 삭제 | 안내 메시지 | ✓ |
  | ② | 신청자 없는 포스터 글 삭제 | 파일도 사라짐 | ✓ |
  | ② | 신청 내역 있는 회원 삭제 | 안내 메시지 (API 400) | ✓ |

#### 실행 화면

![① 신청 취소 → "신청이 취소되었습니다."](demo/docs/images/week11-ex1-cancel.png)
*① student1 이 A 신청 취소 → "신청이 취소되었습니다.", 내 신청 내역 0개*

![② 신청자가 있는 C 삭제 → "신청자가 있는 모집글은 삭제할 수 없습니다."](demo/docs/images/week11-ex2-delete-blocked.png)
*② admin 이 신청자가 있는 C 삭제 → 500 대신 "신청자가 있는 모집글은 삭제할 수 없습니다."*

## 12주차 - WebSocket 실시간 알림

12주차 WebSocket 실시간 알림 완료

- 교수님 제공 코드 적용 : [stomp.umd.min.js](demo/src/main/resources/static/js/stomp.umd.min.js)(STOMP 클라이언트 @stomp/stompjs 7.0.0), [realtime.js](demo/src/main/resources/static/js/realtime.js)(연결 · 구독 · 화면 고치기), board/list · detail · cart.html(실시간 표시 자리 `data-seat-post`, `#rt-status`, `#noti-bell`), board.css(연결 상태 · 종 · 알림 · 숫자 강조), [WebSocketConfig.java](demo/src/main/java/com/example/demo/config/WebSocketConfig.java)
- 자바 파일
  - 단계 1 WebSocket 켜기 : [pom.xml](demo/pom.xml) `spring-boot-starter-websocket`, [SecurityConfig.java](demo/src/main/java/com/example/demo/config/SecurityConfig.java) `/ws` permitAll
  - 단계 2 남은 자리 : [SeatMessage.java](demo/src/main/java/com/example/demo/model/dto/SeatMessage.java)(신규 record `{postId, appliedCount, capacity, remaining}`), `confirm()` 안에서 `/topic/seats` 로 보내기 → 롤백돼도 메시지가 나가는 **유령 메시지** 문제
  - 단계 3 커밋 뒤에 보내기 : [RealtimeNotifier.java](demo/src/main/java/com/example/demo/model/service/RealtimeNotifier.java)(신규, `@TransactionalEventListener` = AFTER_COMMIT), [EnrollmentService.java](demo/src/main/java/com/example/demo/model/service/EnrollmentService.java) `SimpMessagingTemplate` 대신 `ApplicationEventPublisher.publishEvent()`
  - 단계 4 개인 알림 : [Notification.java](demo/src/main/java/com/example/demo/model/dto/Notification.java)(신규 record `{to, text, postId}`), `convertAndSendToUser(to, "/queue/notifications", …)`, 모집글 쓴 사람에게 "OO님이 '…' 에 신청했습니다. (1/5)" (내 글에 내가 신청하면 생략)

  | 주소 | 받는 사람 | 오늘 |
  |---|---|---|
  | `/ws` | (연결 주소, 누구나) | 단계 1 |
  | `/topic/seats` | 구독한 모든 사람 (비로그인 포함) | 남은 자리 |
  | `/user/queue/notifications` | 그 사람만 (로그인 아이디) | 신청 · 취소 · 댓글 알림 |
  | `/app/...` | 서버 (`@MessageMapping`) | 쓰지 않음 (채팅용) |

- 확인 표

  | 단계 | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | 1 | 게시판 새로고침 | 오른쪽 위 "● 실시간 연결됨", Network → ws → `/ws` 101 | ✓ |
  | 1 | 로그인 안 함 | 연결됨 (종은 없음) | ✓ |
  | 2 · 3 | 일반 창 A 상세, student1 A 확정 | 새로고침 없이 남은 자리 4, 노랗게 반짝 | ✓ |
  | 2 · 3 | 일반 창 목록, 다시 신청 | 제목 앞 "모집 2/5" | ✓ |
  | 3 | B, C 확정 중 C 마감 (롤백) | B 남은 자리 5 그대로 (유령 메시지 없음) | ✓ |
  | 4 | admin 목록, student1 A 확정 | admin 오른쪽 아래 알림 + 종 배지 1 | ✓ |
  | 4 | 롤백 / 본인 글에 신청 | 알림 없음 | ✓ |
  | 4 | 알림 클릭 | 그 모집글 상세로 이동 | ✓ |

- 테스트 : [RealtimeTests.java](demo/src/test/java/com/example/demo/RealtimeTests.java) (6개) - 확정 시 남은 자리 + 알림 전송, 롤백 시 아무것도 안 보냄, 취소 시 남은 자리 + 알림, 내 글 취소는 알림 없음, 댓글 알림, 내 글에 내 댓글은 알림 없음

### 12주차 정리

> 실행 화면은 캡처용 서버(H2 메모리 DB, 11주차 신청 테스트 데이터)에서 브라우저 창 3~4개(로그인 안 함 · admin · student1 · student3)를 동시에 열어 찍었다.

#### 1. 오늘의 핵심 한 줄

- 서버가 먼저 말할 수 있는 연결(**WebSocket**)로 남은 자리와 알림을 바로 보낸다. 코드는 짧고, **"언제 보내느냐"(커밋 뒤에)** 가 핵심이다.

#### 2. 트렌드 - 실시간을 만드는 방법

| 방법 | 동작 | 장점 | 단점 |
|---|---|---|---|
| 폴링 (Polling) | 3초마다 "바뀐 거 있어요?" | 쉽다 (기존 HTTP) | 대부분 헛걸음, 늦다 |
| 롱 폴링 | 바뀔 때까지 서버가 답을 미룬다 | 폴링보다 빠름 | 연결을 계속 다시 맺음 |
| SSE (Server-Sent Events) | 서버 → 브라우저 한 방향 흐름 | 간단, 자동 재연결 (LLM 답변 스트리밍) | 브라우저 → 서버는 따로 |
| WebSocket (오늘) | 한 번 연결 → 양방향 계속 | 빠르고 가볍다 | 연결 관리 · 서버 확장 고민 |

| 알림 전달 방법 | 언제 받나 | 예 |
|---|---|---|
| 화면 알림 (WebSocket, 오늘) | 사이트를 보고 있을 때 | "OO님이 신청했습니다" 토스트 |
| 알림함 (DB) | 다음에 접속했을 때 | 종 모양 목록, 읽음 표시 |
| 앱 푸시 · 메일 | 사이트 밖에서도 | 14주차 확정 메일 |

#### 3. 실습 순서

| 단계 | 하는 일 | 문제 / 해결 |
|---|---|---|
| 0 | 제공 코드 복사 | 남은 자리는 새로고침해야 줄어든다 |
| 1 | WebSocket 켜기 | 의존성 + `/ws` 열기 → "● 실시간 연결됨" |
| 2 | 남은 자리 메시지 보내기 | **롤백됐는데 화면은 줄었다 (유령 메시지)** |
| 3 | 커밋 뒤에 보내기 (이벤트) | 롤백이면 보내지 않는다 |
| 4 | 모집글 쓴 사람에게 개인 알림 | `convertAndSendToUser` |

| 파일 | 오늘 | 학생 코드 |
|---|---|---|
| pom.xml · SecurityConfig | WebSocket 의존성, `/ws` 열기 | 2곳 |
| SeatMessage · Notification | 보낼 메시지 (record) | 새 파일 2개 (짧음) |
| RealtimeNotifier | 커밋 뒤에 보내는 곳 | 새 파일 1개 |
| EnrollmentService | 메시지 대신 이벤트 발행 | 몇 줄 |

##### 화면 ↔ 메시지 약속

| 화면 표시 | 주소 (구독) | 메시지 | 언제 |
|---|---|---|---|
| 오른쪽 위 "● 실시간 연결됨" | `/ws` 연결 | - | 단계 1 |
| 남은 자리 · 신청 인원 · 진행 막대 · 마감 (`data-seat-post`) | `/topic/seats` | `{postId, appliedCount, capacity, remaining}` | 단계 2 |
| 오른쪽 아래 알림 + 종 배지 | `/user/queue/notifications` | `{to, text, postId}` | 단계 4 |

#### 4. WebSocket 과 STOMP

- 처음 한 번은 HTTP 로 "WebSocket 으로 바꿔 주세요"(`Upgrade: websocket`) → 서버가 **101 Switching Protocols** → 그때부터 연결 유지, 양쪽 아무나 언제든 (RFC 6455)

| 구분 | HTTP (지금까지) | WebSocket (오늘) |
|---|---|---|
| 누가 먼저 | 항상 브라우저 | 서버도 먼저 보낸다 |
| 연결 | 요청마다 (응답 후 끝) | 한 번 연결해서 유지 |
| 주소 | `http://` | `ws://` (보안 `wss://`) |
| 상태 코드 | 200, 302, 404 … | 연결할 때 101 한 번 |

- STOMP : WebSocket(글자 통로) 위에서 "누구에게 · 어떤 주제로" 를 정하는 약속 → **구독**("이 주소 소식을 받을게요") / **발행**("이 주소로 보냅니다") / **브로커**가 구독한 사람들에게 나눠 준다

```java
@Configuration
@EnableWebSocketMessageBroker // STOMP 메시지 브로커 켜기
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws");                        // ① 연결 주소 (같은 사이트에서만)
    }
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic", "/queue");    // ② 서버 → 브라우저 : 여러 명 / 한 사람
        registry.setApplicationDestinationPrefixes("/app"); // ③ 브라우저 → 서버 (오늘은 안 씀)
        registry.setUserDestinationPrefix("/user");         // ④ 특정 사용자에게
    }
}
```

| Origin (연결 요청 헤더) | 결과 | 뜻 |
|---|---|---|
| `http://localhost:8080` (우리 사이트) | 101 | 연결 |
| `http://evil.example.com` (다른 사이트) | 403 | 스프링 기본 = 같은 사이트만 (`setAllowedOrigins("*")` 금지) |
| (없음, 프로그램이 직접 연결) | 101 | 브라우저가 아니면 Origin 은 믿을 수 없다 |

- 로그인한 사람의 연결에는 세션 쿠키가 함께 간다 → 서버는 누가 연결했는지 안다 (단계 4)
- 개발자 도구 → Network → ws → Messages : `CONNECT → CONNECTED → SUBSCRIBE`

#### 5. 남은 자리 메시지 (record) 와 유령 메시지

```java
public record SeatMessage(Long postId, int appliedCount, int capacity, int remaining) {
    public static SeatMessage from(Post post) {
        return new SeatMessage(post.getId(), post.getAppliedCount(), post.getCapacity(), post.getRemaining());
    }
}
```

| 구분 | class + `@Data` (지금까지 DTO) | record (오늘, 자바 16+) |
|---|---|---|
| 쓰는 양 | 필드 + 어노테이션 | 한 줄 `record 이름(필드들)` |
| 값 바꾸기 | setter 로 가능 | 불가 (만들 때 정하면 끝) |
| 꺼내기 | `getPostId()` | `postId()` |
| 어울리는 곳 | 폼 입력 (값을 채워 가며) | 보내고 끝나는 메시지 |

- 단계 2 : `confirm()` 안에서 `messagingTemplate.convertAndSend("/topic/seats", SeatMessage.from(post))` → 객체 → JSON → 구독한 모든 브라우저
- 문제 : B, C 확정 중 C 마감 → DB 는 롤백(B 0명)인데 일반 창의 B 남은 자리는 이미 **4 로 줄었다** → 새로고침하면 5 = **유령 메시지**
- 로그 순서 : `insert into enrollments` → `Processing MESSAGE destination=/topic/seats payload={…"remaining":4}` (이미 나갔다) → C 조회 → 마감 → `Rolling back`

| 롤백이 되돌리나? | 결과 | 예 |
|---|---|---|
| DB 저장 · 수정 · 삭제 | 된다 | 신청 내역, 신청 인원 |
| 파일 저장 (11주차) | ✘ | 포스터 쓰레기 파일 |
| 실시간 메시지 (오늘) | ✘ | 유령 "남은 자리 4" |
| 메일 · 외부 API (14주차) | ✘ | 확정 안 됐는데 "확정되었습니다" 메일 |

#### 6. 커밋 뒤에 보내기 - 이벤트 (`@TransactionalEventListener`)

- 서비스는 "이런 일이 있었다"(이벤트)만 알리고(`publishEvent`), 실제 전송은 **커밋이 끝난 뒤** 다른 곳(리스너)에서

```java
// EnrollmentService.confirm() 안 : 보내지 않고 이벤트만 던진다
eventPublisher.publishEvent(SeatMessage.from(post));

// RealtimeNotifier : 매개변수 타입(SeatMessage)이 곧 "어떤 이벤트를 기다리나"
@Component
public class RealtimeNotifier {
    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @TransactionalEventListener // 기본 = AFTER_COMMIT : 커밋이 성공했을 때만
    public void sendSeats(SeatMessage message) {
        messagingTemplate.convertAndSend("/topic/seats", message);
    }
}
```

| phase | 언제 실행 | 쓰는 곳 |
|---|---|---|
| AFTER_COMMIT (기본) | 커밋 성공 후 | 알림 · 메일 · 메시지 (오늘) |
| AFTER_ROLLBACK | 롤백 후 | 실패 기록 |
| AFTER_COMPLETION | 성공 · 실패 상관없이 | 정리 작업 |
| BEFORE_COMMIT | 커밋 직전 | 마지막 검사 |

| 구분 | 단계 2 | 단계 3 |
|---|---|---|
| `confirm()` 안에서 | 메시지를 보낸다 | 이벤트를 던진다 |
| 실제 전송 | 그 줄에서 바로 | 커밋 성공 후 RealtimeNotifier |
| 롤백되면 | 유령 메시지 | 보내지 않는다 |
| 새로고침하면 | 숫자가 바뀜 (화면이 틀렸었다) | 그대로 (화면 = DB) |

- 로그 : [성공] `Committing` → `Processing MESSAGE /topic/seats` (커밋 다음에 전송) / [실패] `Rolling back` → Processing MESSAGE 없음
- **주의 : 트랜잭션이 없으면 리스너가 실행되지 않는다** (→ 연습 ②)

| 일 | 어디서 | 언제 |
|---|---|---|
| 신청 저장 · 인원 증가 | `EnrollmentService.confirm()` | 트랜잭션 안 |
| "인원이 바뀌었다" 알리기 | `publishEvent()` | 트랜잭션 안 (쪽지만) |
| 실시간 전송 | `RealtimeNotifier` | 커밋 후 |

#### 7. 개인 알림 (`convertAndSendToUser`)

```java
public record Notification(String to, String text, Long postId) { } // to = 받을 사람 로그인 아이디

// RealtimeNotifier
@TransactionalEventListener // 개인 알림도 커밋 뒤에
public void sendNotification(Notification notification) {
    messagingTemplate.convertAndSendToUser(notification.to(), "/queue/notifications", notification);
}

// EnrollmentService.confirm() 안
String writer = post.getAuthor().getUsername();
if (!writer.equals(username)) { // 내 글에 내가 신청하면 생략
    eventPublisher.publishEvent(new Notification(writer,
            member.getName() + "님이 '" + post.getTitle() + "' 에 신청했습니다. ("
            + post.getAppliedCount() + "/" + post.getCapacity() + ")", post.getId()));
}
```

| 구분 | 남은 자리 (단계 2 · 3) | 개인 알림 (단계 4) |
|---|---|---|
| 보내는 메서드 | `convertAndSend(주소, 메시지)` | `convertAndSendToUser(아이디, 주소, 메시지)` |
| 받는 사람 | 구독한 모든 사람 (비로그인 포함) | 그 아이디로 로그인한 사람만 (창이 여러 개면 모두) |
| 남이 엿볼 수 있나 | 볼 수 있어도 되는 정보 | 안 된다 (스프링이 사용자별로 나눔) |

- 모두 같은 `/user/queue/notifications` 를 구독해도 스프링이 연결마다 `/queue/notifications-user{세션}` 으로 따로 나눈다
- 알림도 이벤트 → 확정이 롤백되면 알림도 가지 않는다

#### 8. 놓친 알림 · 서버가 여러 대라면

- admin 이 창을 닫고 있으면? → 다시 접속해도 알림은 없다 (브로커(메모리)는 받을 사람이 없으면 버린다)
- 실무 알림 = ① notifications 테이블에 저장(읽음 여부) ② 접속 중이면 WebSocket ③ 접속 시 안 읽은 개수 → 배지 ④ 밖에서는 앱 푸시 · 메일 (오늘은 ②만)

| 구분 | 단순 브로커 (오늘) | 외부 브로커 (RabbitMQ 등) |
|---|---|---|
| 설정 | `enableSimpleBroker(...)` 한 줄 | `enableStompBrokerRelay(...)` + 브로커 서버 |
| 위치 | 우리 서버 메모리 | 따로 띄운 서버 |
| 서버 여러 대 | ✘ 서버마다 따로 (서버 1 의 admin 에게 서버 2 의 알림이 못 간다) | 모두 공유 |
| 어울리는 곳 | 수업 · 작은 서비스 | 실제 운영 서비스 |

#### 9. 실행 화면

![단계 1 : 로그인 안 함 - "● 실시간 연결됨", 종 없음](demo/docs/images/week12-connected-anonymous.png)
*단계 1 : 로그인 안 함 - 오른쪽 위 "● 실시간 연결됨" (종은 없음)*

![단계 1 : admin - "● 실시간 연결됨" + 종](demo/docs/images/week12-connected-admin.png)
*단계 1 : admin 로그인 - "● 실시간 연결됨" + 종(개인 알림 구독)*

![단계 2 · 3 : 일반 창 A 상세 - 남은 자리 5](demo/docs/images/week12-seat-before.png)
*단계 2 · 3 : 일반 창(로그인 안 함)에서 모집글 A 상세를 열어 둔다 - 남은 자리 5*

![단계 2 · 3 : student1 이 A 확정 → 새로고침 없이 남은 자리 4, 노랗게 반짝](demo/docs/images/week12-seat-realtime.png)
*단계 2 · 3 : 다른 창에서 student1 이 A 확정 → 새로고침 없이 "신청 1명 · 남은 자리 4", 진행 막대, 노랗게 반짝*

![단계 2 · 3 : 목록 열어 두고 student3 이 A 신청 → "모집 2/5"](demo/docs/images/week12-list-realtime.png)
*단계 2 · 3 : 목록을 열어 두고 student3 이 A 신청 → 제목 앞 배지가 "모집 2/5" 로 바뀐다*

![단계 4 : admin 오른쪽 아래 신청 알림 + 종 배지 1](demo/docs/images/week12-notification-admin.png)
*단계 4 : 모집글 쓴 admin 화면 - 오른쪽 아래 "홍길동님이 '[테스트] 모집글 A - 자바 기초 스터디' 에 신청했습니다. (1/5)" + 종 배지 1*

![단계 4 : 알림 클릭 → 그 모집글 상세로 이동](demo/docs/images/week12-notification-click.png)
*단계 4 : 알림 클릭 → 그 모집글(A) 상세로 이동 (신청 2명 · 남은 자리 3)*

![단계 3 : student1 이 B, C 확정 → "정원이 마감되었습니다 : C" (롤백)](demo/docs/images/week12-rollback-student1.png)
*단계 3 : student3 이 C 를 먼저 마감 → student1 이 B, C 확정 → "정원이 마감되었습니다 : C" (롤백)*

![단계 3 : 일반 창 B 상세 - 남은 자리 5 그대로 (유령 메시지 없음)](demo/docs/images/week12-rollback-no-ghost.png)
*단계 3 : 같은 때 일반 창의 B 상세 - 남은 자리 5 그대로 (커밋되지 않아 메시지가 가지 않았다 = 유령 메시지 없음)*

![단계 4 : 같은 때 admin 화면 - 롤백된 신청은 알림 없음](demo/docs/images/week12-rollback-no-notification.png)
*단계 4 : 같은 때 admin 화면 - 롤백된 B 신청은 알림 없음 (C 는 student3 이 마감해 "마감" 표시)*

#### 10. 오류 해결표

| 증상 | 원인 → 해결 |
|---|---|
| "○ 실시간 연결 안 됨" | 의존성 누락 / WebSocketConfig 미복사 / 시큐리티 `/ws` 누락 |
| 서버가 안 켜짐 : `@EnableWebSocketMessageBroker` 를 못 찾음 | pom.xml 저장 후 Maven 다시 불러오기 |
| 남은 자리가 안 바뀜 | 화면은 `/topic/seats` 를 구독 — 보내는 주소 오타 확인 |
| 롤백됐는데 숫자가 줄어든다 | 서비스에서 바로 보내고 있다 → 이벤트 + 리스너 (단계 3) |
| 이벤트를 던졌는데 아무것도 안 감 | 그 메서드에 `@Transactional` 이 없다 (트랜잭션 없으면 리스너 실행 안 됨) |
| 알림이 모두에게 간다 | `convertAndSend` → `convertAndSendToUser` |
| 알림이 아무에게도 안 간다 | 받는 사람(to)이 이름이 아니라 로그인 아이디인지 확인 |

#### 11. 시험 대비 체크

- 폴링 · 롱 폴링 · SSE · WebSocket 의 차이는? 한 방향만 필요하면? (SSE)
- WebSocket 연결 과정과 상태 코드는? (`Upgrade: websocket` → 101)
- STOMP 의 구독 · 발행 · 브로커란? `/topic` · `/queue` · `/app` · `/user` 의 뜻은?
- `setAllowedOrigins("*")` 를 쓰면 안 되는 이유는? (다른 사이트 화면도 연결)
- record 와 `@Data` 클래스의 차이는?
- 유령 메시지란? 롤백이 되돌리지 못하는 것 3가지는? (파일, 메시지, 메일)
- `publishEvent()` 와 `@TransactionalEventListener` 의 역할, 기본 phase 는? (AFTER_COMMIT)
- 트랜잭션이 없는 메서드에서 이벤트를 던지면? (리스너가 실행되지 않는다)
- `convertAndSend` 와 `convertAndSendToUser` 의 차이는? 받는 사람은 이름? 아이디? (아이디)
- 창을 닫고 있던 사람의 알림은? 서버가 여러 대일 때 단순 브로커의 문제는?

### 12주차 연습문제 - 신청 취소도 실시간 & 댓글 알림

- ① 취소 실시간 : 11주차 연습 ① 신청 취소도 남은 자리가 바로 늘어나고, 모집글 쓴 사람에게 "OO님이 '…' 신청을 취소했습니다."
  - [EnrollmentService.java](demo/src/main/java/com/example/demo/model/service/EnrollmentService.java) `cancel()` : 이미 `@Transactional` → 이벤트 두 줄만 추가 (`publishEvent(SeatMessage.from(post))`, 내 글이 아니면 `publishEvent(new Notification(…취소…))`)
- ② 댓글 알림 : 내 글에 댓글이 달리면 글쓴이에게 "OO님이 '…' 에 댓글을 남겼습니다." (내 글에 내 댓글은 알림 없음)
  - [CommentService.java](demo/src/main/java/com/example/demo/model/service/CommentService.java) `write()` : `save()` 다음에 `publishEvent(new Notification(…댓글…))`
  - **함정** : 10주차 `CommentService.write()` 에는 `@Transactional` 이 없었다 → 트랜잭션이 없으면 `@TransactionalEventListener` 가 실행되지 않아 알림이 안 온다 → `write()` 에 `@Transactional` 추가

  | # | 하는 일 | 기대 결과 | 결과 |
  |---|---|---|---|
  | ① | 마감된 C 를 student3 이 취소 | 열어 둔 C 상세 : 마감 → 모집 중, 남은 자리 1 | ✓ |
  | ① | 같은 때 admin 화면 | "김학생님이 '…C…' 신청을 취소했습니다." | ✓ |
  | ② | student1 이 admin 의 글에 댓글 | admin 화면에 댓글 알림 | ✓ |
  | ② | admin 이 자기 글에 댓글 | 알림 없음 | ✓ |
  | ② | `@Transactional` 을 빼고 다시 | 알림 안 옴 (함정 확인) | ✓ |

#### 실행 화면

![① 취소 전 : C 상세 마감 (신청 1명, 남은 자리 0)](demo/docs/images/week12-ex1-before-cancel.png)
*① 취소 전 : 일반 창에 마감된 C 상세를 열어 둔다 (신청 1명 · 남은 자리 0)*

![① student3 이 C 취소 → 새로고침 없이 "모집 중", 남은 자리 1](demo/docs/images/week12-ex1-cancel-realtime.png)
*① student3 이 C 신청 취소 → 새로고침 없이 "마감" → "모집 중", 신청 0명 · 남은 자리 1*

![① 같은 때 admin 화면 - "김학생님이 '…C…' 신청을 취소했습니다."](demo/docs/images/week12-ex1-cancel-notification.png)
*① 같은 때 admin 화면 - "김학생님이 '[테스트] 모집글 C - 현직자 면접 특강 (정원 1명)' 신청을 취소했습니다.", 목록 C 도 "모집 0/1"*

![② student1 이 admin 의 글에 댓글 → admin 화면에 댓글 알림](demo/docs/images/week12-ex2-comment-notification.png)
*② student1 이 admin 의 글(A)에 댓글 → admin 화면에 "홍길동님이 '…A…' 에 댓글을 남겼습니다."*

## 13주차 - 동시성 제어와 선착순 신청

13주차 동시성 제어 + 선착순 신청 완료

- 단계 0 : 제공 코드 [rush.html](demo/src/main/resources/static/rush.html) · [rush.js](demo/src/main/resources/static/js/rush.js) (동시 신청 실험 화면 `/rush.html`), [sql/week13_concurrency.sql](demo/sql/week13_concurrency.sql) ①② 실행 (user01 ~ user30 / 1234, 모집글 D(정원 1) · E(정원 5) · F · G(정원 30, 연습))
- 단계 1 : [EnrollmentApiController.java](demo/src/main/java/com/example/demo/controller/EnrollmentApiController.java) `POST /api/enrollments?postIds=` (Basic 인증) → 11주차 `confirm()` 그대로 호출, `confirm()` 에 `isRecruit()` 서버 검사, [ApiExceptionHandler.java](demo/src/main/java/com/example/demo/controller/ApiExceptionHandler.java) `IllegalStateException` → 409
- 단계 2 : 잠금 없이 30명 동시 → 정원 초과 · 신청 인원 불일치 · Deadlock 500 · 중복 신청 (경쟁 상태, 갱신 분실)
- 단계 3 : [PostRepository.java](demo/src/main/java/com/example/demo/model/repository/PostRepository.java) `findByIdForUpdate()` = `@Lock(PESSIMISTIC_WRITE)` → `SELECT … FOR UPDATE`, `confirm()` 의 `findById` 를 교체 → 한 명씩 줄 서서 최신 남은 자리로 검사
- 단계 4 : [Enrollment.java](demo/src/main/java/com/example/demo/model/domain/Enrollment.java) `@UniqueConstraint(member_id, post_id)`, `save()` 를 try 로 감싸 `DataIntegrityViolationException` → `IllegalStateException("이미 신청한 모집글입니다")` → 409

  | 단계 1 (Postman) | 결과 |
  |---|---|
  | E · user01 | 200 "1개 모집글 신청이 확정되었습니다." ✓ |
  | E · user01 한 번 더 | 409 "이미 신청한 모집글입니다" ✓ |
  | D · user01 → D · user02 | 200 → 409 "정원이 마감되었습니다" ✓ |
  | 일반 글 · user02 | 409 "모집글이 아닙니다" ✓ |
  | E · No Auth | 401 ✓ |

  | 단계 4 결과 (잠금 + UNIQUE) | 성공 | 409 | 500 | 실제 · 중복 |
  |---|---|---|---|---|
  | D 에 30명 | 1 | 29 | 0 | 1 · 0 |
  | E 에 30명 | 5 | 25 | 0 | 5 · 0 |
  | user01 혼자 5번 | 1 | 4 | 0 | 1 · 0 |
  | 바구니 확정 (11주차) | 그대로 동작 | | | |

### 13주차 정리

> 실행 화면은 캡처용 서버(H2 메모리 DB)에 `13주차_동시성테스트.sql` 과 같은 데이터(user01 ~ user30, 모집글 D · E · F · G)를 넣고 찍었다. 코드가 이미 단계 4(잠금 + UNIQUE)까지 끝난 상태라, 단계 2 의 깨지는 결과는 PDF 의 실측 표로 정리했다.

#### 1. 오늘의 핵심 한 줄

- **동시성 버그는 동시에 보내 봐야 보인다** — 잠금(`FOR UPDATE`)으로 줄 세우고, 제약(`UNIQUE`)으로 마지막을 막는다.

#### 2. 실습 순서

| 단계 | 하는 일 | 문제 / 해결 |
|---|---|---|
| 0 | 제공 코드 · 테스트 SQL | `/rush.html`, user01 ~ user30 |
| 1 | 신청 API (Postman 으로 한 번) | 한 번씩 보내면 완벽하다 |
| 2 | 30명 동시 신청 | **정원 초과 · 숫자 불일치 · 500 · 중복** |
| 3 | 비관적 잠금 (`FOR UPDATE`) | 정원 정확, 500 사라짐 — 그래도 중복 |
| 4 | UNIQUE 제약 | 중복 막기 |

| 파일 | 오늘 | 단계 |
|---|---|---|
| EnrollmentApiController | 신청 API (새 파일) | 1 |
| ApiExceptionHandler | 409 응답 | 1 |
| PostRepository | 잠그고 읽기 메서드 | 3 |
| EnrollmentService | 모집글 검사 · 잠그고 읽기 · 중복 예외 | 1 · 3 · 4 |
| Enrollment | UNIQUE 제약 | 4 |

| `/rush.html` 칸 | 뜻 |
|---|---|
| 모집글 번호 | 신청할 모집글 (여러 개는 쉼표) |
| 누가 | 서로 다른 회원 user01 ~ / user01 혼자 여러 번 |
| 요청 수 | 1 ~ 30 (같은 순간 출발) |
| 결과 | 도착 순서, 200 성공 · 409 거절 · 500 서버 오류, 걸린 시간 |

| `13주차_동시성테스트.sql` | 하는 일 |
|---|---|
| ① · ② | 테스트 회원 user01 ~ user30 (비밀번호 1234), 모집글 D · E · F · G |
| ③ | 확인 쿼리 (정원 · 신청인원 · 실제신청 · 중복) |
| ④ | 초기화 (실험마다) |
| ⑤ | 단계 4 의 UNIQUE 제약 확인 |

#### 3. 신청 API 와 409 (단계 1)

```java
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentApiController {
    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping // POST /api/enrollments?postIds=3 (여러 개는 3,4) — 7주차 Basic 인증
    public Map<String, Object> enroll(@RequestParam List<Long> postIds, Principal principal) {
        int count = enrollmentService.confirm(principal.getName(), postIds); // 11주차 신청 확정 그대로
        return Map.of("username", principal.getName(), "message", count + "개 모집글 신청이 확정되었습니다.");
    }
}

// ApiExceptionHandler : 정원 마감 · 이미 신청 · 일반 글 → 409 Conflict
@ExceptionHandler(IllegalStateException.class)
public ResponseEntity<Map<String, String>> conflict(IllegalStateException e) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
}
```

- 바구니(세션) 없이 번호만 받아 `confirm()` 을 그대로 부른다 → 검사 규칙도 같다
- API 는 화면(담기 버튼)을 거치지 않는다 → `confirm()` 안에서 `if (!post.isRecruit())` "모집글이 아닙니다" 서버 검사

| 상황 | 상태 코드 | 본문 (JSON) |
|---|---|---|
| 신청 성공 | 200 | `{"username":"user01","message":"1개 모집글 신청이 확정되었습니다."}` |
| 정원 마감 · 이미 신청 · 일반 글 | 409 Conflict | `{"error":"정원이 마감되었습니다 : …"}` |
| 로그인 안 함 · 비밀번호 틀림 | 401 | (7주차) |

#### 4. 30명이 동시에 (단계 2) - 경쟁 상태 · 갱신 분실 · 교착 상태

| 단계 2 결과 (PDF 실측 예, 매번 조금씩 다름) | 정원 | 성공 | 409 | 500 | 신청인원 | 실제신청 |
|---|---|---|---|---|---|---|
| D | 1 | 2 | 24 | 4 | 1 | 2 (1인 경우도 있음) |
| E | 5 | 8 | 6 | 16 | 5 | 8 |

| # | 문제 | 보이는 모습 |
|---|---|---|
| ① | 정원 초과 | 정원 5 에 8명 |
| ② | 숫자가 안 맞는다 | 신청인원 5 ↔ 실제 8 — 화면은 "마감 5/5" 라서 아무도 모른다 |
| ③ | 500 서버 오류 | 터미널 : `Deadlock found when trying to get lock` |
| ④ | 중복 신청 | user01 혼자 5번 → 같은 사람이 2번 들어간다 |

- **경쟁 상태(Race Condition)** : 신청 코드는 ① 읽기 ② 마감인가? ③ 저장 · 인원 + 1 → 두 요청이 ①을 동시에 하면 둘 다 "남은 자리 1" 을 보고 통과
- **갱신 분실(Lost Update)** : 둘 다 0 → 1 로 고쳐서 두 번 더했는데 한 번만 남는다

| 순서 | 한 명씩 (A 끝나고 B) | 동시에 (A · B 함께) |
|---|---|---|
| B 가 읽은 남은 자리 | (A 저장 후) 0 | 1 (A 아직 저장 전) |
| 결과 | 1명, B 는 "정원 마감" | 2명, 신청인원 1 |

- **교착 상태(Deadlock)** : 신청 INSERT → 외래 키 검사 → 모집글 행에 **읽기 잠금** / 인원 UPDATE → **쓰기 잠금** 필요 → 두 트랜잭션이 서로의 잠금을 기다린다 → MySQL 이 알아채고 하나를 롤백 → `CannotAcquireLockException` → 500

| 잠금 | 걸리는 때 | 다른 사람은 |
|---|---|---|
| 읽기 (공유) | 외래 키 검사, `FOR SHARE` | 함께 읽기 ✓ · 고치기 ✘ |
| 쓰기 (배타) | `UPDATE`, `FOR UPDATE` | 잠그고 읽기 ✘ · 고치기 ✘ |

#### 5. 잠금 두 가지 - 낙관적 vs 비관적

| 구분 | 낙관적 잠금 (Optimistic) | 비관적 잠금 (Pessimistic, 오늘) |
|---|---|---|
| 생각 | "충돌은 드물 것이다" | "충돌이 잦을 것이다" |
| JPA 코드 | 엔티티에 `@Version` | `@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE` |
| 언제 막나 | 저장할 때 (버전 비교) | 읽을 때 (잠금) |
| 늦게 온 사람 | 실패 → 다시 시도해야 함 | 기다렸다가 최신 값으로 처리 |
| 어울리는 곳 | 충돌이 드문 곳 (글 수정, 내 정보) | 충돌이 잦은 곳 (선착순) |
| 대가 | 실패 처리 · 재시도 | 기다리는 시간 |

- 낙관적 잠금 SQL : `update posts set …, version=? where id=? and version=?` → 버전이 다르면 0줄 → 실패

| E (정원 5) 에 30명 — 방법별 (PDF 교수자 실측) | 성공 | 실제 신청 | 500 | 결과 |
|---|---|---|---|---|
| 잠금 없음 (단계 2) | 8 ~ 9 | 8 ~ 9 | 9 ~ 16 | 정원 초과 |
| 낙관적 (`@Version`) | 5 | 5 | 13 ~ 21 | 정원은 지키지만 절반 넘게 500 |
| 비관적 (단계 3) | 5 | 5 | 0 | 정원 정확, 25명 "정원 마감" |

#### 6. 비관적 잠금 - `SELECT … FOR UPDATE` (단계 3)

```java
// PostRepository : 먼저 잡은 트랜잭션이 끝날 때까지 다른 트랜잭션은 기다린다
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT p FROM Post p WHERE p.id = :id")
Optional<Post> findByIdForUpdate(@Param("id") Long id);

// EnrollmentService.confirm() : 모집글 읽는 줄 하나만 바꾼다
Post post = postRepository.findByIdForUpdate(postId) // 잠그고 읽는다 (다른 신청은 줄 서서 기다린다)
        .orElseThrow(() -> new IllegalStateException("삭제된 모집글이 바구니에 있습니다."));
```

| 구분 | `findById` (지금까지) | `findByIdForUpdate` (오늘) |
|---|---|---|
| SQL | `select ... where id=?` | `select ... where id=? for update` |
| 다른 사람이 잠갔으면 | 바로 읽는다 | 끝날 때까지 기다린다 |
| 읽는 값 | 트랜잭션 시작 무렵의 값 | 최신 값 |
| 잠금 풀림 | - | 커밋 · 롤백할 때 (트랜잭션 끝) |

| 구분 | 단계 2 (잠금 없음) | 단계 3 (잠금) |
|---|---|---|
| 두 요청이 동시에 읽으면 | 둘 다 "남은 자리 1" | 한 명은 기다린다 |
| 두 번째 요청이 보는 값 | 옛날 값 (1) | 앞사람이 저장한 뒤의 값 (0) |
| 결과 | 정원 초과 | "정원이 마감되었습니다" |

- 결과 (여러 번 반복해도 같음) : D 성공 1 · 409 29 · 500 0 / E 성공 5 · 409 25 · 500 0 → 모두 줄을 서니 교착 상태도 없다
- 실험 화면의 걸린 시간 : 브라우저는 한 사이트에 연결을 6개 정도만 동시에 열어 6개씩 묶여 도착
- **잠금의 대가 = 기다림** → 잠근 동안은 짧게, 잠근 채로 파일 · 메일 ✘ (12주차처럼 커밋 뒤에), MySQL 은 50초 넘게 기다리면 포기(`innodb_lock_wait_timeout`)

#### 7. 그래도 중복 신청 - 스냅숏 읽기

- 단계 3 에서 user01 혼자 5번 동시 → 5번 모두 200, 실제 신청 5 (모두 user01) · 중복 4 → 더블 클릭 · 새로고침 연타가 이런 상황
- MySQL 기본 격리 수준 = **REPEATABLE READ** : 한 트랜잭션 안에서는 같은 것을 읽으면 같은 값이 나오게 한다

| 같은 트랜잭션 안의 읽기 | 비유 | 보는 값 | `confirm()` 에서 |
|---|---|---|---|
| 보통 SELECT (스냅숏) | 첫 조회 때 찍은 사진 | 사진 찍은 순간의 값 | 회원 조회, **이미 신청 검사** |
| 잠금 읽기 (`FOR UPDATE`) | 창밖의 지금 모습 | 최신 (기다린 뒤) | 모집글 조회 → 정원 검사는 정확 |

- 잠근 행(모집글)만 최신이다 — 다른 표(신청 내역)의 검사는 옛날 사진을 본다 → 이 구멍은 **DB 규칙**으로 막는다

#### 8. UNIQUE 제약 - 마지막 방어선 (단계 4)

```java
@Table(name = "enrollments", uniqueConstraints = // 같은 회원 + 같은 모집글은 한 줄만 (DB 가 막는다)
        @UniqueConstraint(columnNames = {"member_id", "post_id"}))
public class Enrollment { ... }

// EnrollmentService.confirm() : 신청 내역 저장 줄을 감싼다
try {
    enrollmentRepository.save(enrollment);
} catch (DataIntegrityViolationException e) { // UNIQUE 위반 = 같은 신청이 동시에 들어왔다
    throw new IllegalStateException("이미 신청한 모집글입니다 : " + post.getTitle());
}
```

| 구분 | `existsBy...` (11주차) | UNIQUE (오늘) |
|---|---|---|
| 어디서 | 자바 코드 | DB |
| 동시에 오면 | 둘 다 통과할 수 있다 | 두 번째 INSERT 무조건 실패 |
| 역할 | 친절한 안내 | 마지막 방어선 |

| 흐름 | 결과 |
|---|---|
| UNIQUE 위반 → `DataIntegrityViolationException` | 그대로 두면 500 |
| → `IllegalStateException` 으로 바꿔 던지기 | 트랜잭션 롤백 (11주차와 같음) |
| → API | 409 "이미 신청한 모집글입니다" (단계 1 의 처리) |
| → 바구니 화면 | 빨간 안내 (11주차 CartController 의 처리) |

- 재시작 로그 : `alter table enrollments add constraint UK… unique (member_id, post_id)` (ddl-auto 가 추가)
- 중복 INSERT 로그 : `ErrorCode: 1062, SQLState: 23000` / `Duplicate entry '91-215' for key 'enrollments.UK…'`
- **주의** : 중복 줄이 남은 채 재시작하면 제약 추가가 오류 메시지 없이 조용히 실패한다 → SQL ④ 초기화 먼저 → 재시작 → ⑤ 로 확인

| 지킬 것 | 지키는 장치 | 주차 |
|---|---|---|
| 여러 개는 전부 or 전무 | `@Transactional` | 11 |
| 화면엔 확정된 사실만 | `@TransactionalEventListener` | 12 |
| 정원 (동시에 와도) | `FOR UPDATE` | 13 |
| 중복 (동시에 와도) | UNIQUE 제약 | 13 |

#### 9. 실무 : 서버가 여러 대라면

| 방법 | 줄 세우는 곳 | 서버 여러 대 |
|---|---|---|
| `synchronized` (자바) | 서버 한 대의 메모리 | ✘ 서버마다 따로 |
| `FOR UPDATE` (오늘) | DB 의 행 | ✓ (DB 하나를 함께 쓰면) |
| UNIQUE (오늘) | DB 의 인덱스 | ✓ |
| 분산 잠금 · 대기열 | 따로 둔 서버 (Redis 등) | ✓ (DB 부담도 줄인다) |

#### 10. 실행 화면

![단계 0 : 게시판 - 모집글 D(정원 1) · E(정원 5) · F · G(정원 30) + 일반 글](demo/docs/images/week13-board-before.png)
*단계 0 : 테스트 SQL 실행 후 게시판 - 모집글 D "모집 0/1" · E "모집 0/5" · F · G "모집 0/30" + 일반 글*

![단계 0 : 동시 신청 실험 화면 /rush.html](demo/docs/images/week13-rush-form.png)
*단계 0 : 동시 신청 실험 화면 `/rush.html` - 모집글 번호, 누가(서로 다른 회원 / user01 혼자), 요청 수, 동시에 보내기*

![단계 4 : D 에 30명 동시 → 성공 1 · 거절 29 · 서버 오류 0](demo/docs/images/week13-rush-d30.png)
*단계 3 · 4 : D(정원 1)에 서로 다른 회원 30명 동시 → 성공 1 · 거절(409) 29 · 서버 오류 0 - "정원이 마감되었습니다"*

![단계 4 : E 에 30명 동시 → 성공 5 · 거절 25 · 서버 오류 0](demo/docs/images/week13-rush-e30.png)
*단계 3 · 4 : E(정원 5)에 30명 동시 → 성공 5 · 거절 25 · 서버 오류 0 (도착 순서 1~5 가 200)*

![단계 4 : E 30명 결과 아래쪽 - 나머지는 모두 409](demo/docs/images/week13-rush-e30-bottom.png)
*단계 3 · 4 : 같은 결과 아래쪽 - 늦게 도착한 요청은 모두 409, 줄을 서서 기다린 만큼 걸린 시간이 늘어난다*

![단계 4 : user01 혼자 5번 → 성공 1 · "이미 신청한 모집글입니다" 4](demo/docs/images/week13-rush-user01-x5.png)
*단계 4 : E 에 user01 혼자 5번 동시 → 성공 1 · 409 "이미 신청한 모집글입니다" 4 · 서버 오류 0 (UNIQUE 제약)*

![단계 4 : 실험 뒤 게시판 - D · E 마감](demo/docs/images/week13-board-after.png)
*실험 뒤 게시판 - D · E "마감" (정원보다 많이 들어가지 않았다)*

![단계 4 : E 상세 - 정원 5 · 신청 5 · 남은 자리 0](demo/docs/images/week13-detail-e-full.png)
*E 상세 - "정원 5명 · 신청 5명 · 남은 자리 0" (신청 인원 = 실제 신청)*

#### 11. 오류 해결표

| 증상 | 원인 → 해결 |
|---|---|
| 실험 화면 결과가 모두 404 · 405 | 신청 API 주소 확인 (`/api/enrollments`, POST) |
| 모두 401 | `13주차_동시성테스트.sql` ① 미실행 (user01 ~ user30 없음) |
| 409 대신 500 "정원이 마감" | `ApiExceptionHandler` 에 `IllegalStateException` 처리 누락 |
| 잠금을 넣었는데 정원 초과 | `confirm()` 이 아직 `findById` / `@Transactional` 이 빠졌다 |
| `findByIdForUpdate` 실행 오류 | `@Query` 의 `:id` 와 `@Param("id")` 이름 확인 |
| UNIQUE 를 넣었는데 중복 | 중복 줄이 남은 채 재시작 → 제약이 조용히 안 생김 → ④ 초기화 → 재시작 → ⑤ 확인 |
| 중복 신청이 500 | `DataIntegrityViolationException` 을 잡아 바꾸지 않았다 |

#### 12. 오늘의 용어 · 시험 대비 체크

| 용어 | 한 줄 뜻 | 비유 |
|---|---|---|
| 경쟁 상태 | 검사 → 저장 사이의 틈에 다른 요청이 끼어든다 | 마지막 빵을 둘이 동시에 "있네!" |
| 갱신 분실 | 둘 다 옛날 값으로 고쳐서 한 번이 사라진다 | 두 번 더했는데 1 |
| 교착 상태 | 서로의 잠금을 기다리다 멈춘다 → MySQL 이 하나를 롤백 | 좁은 골목 |
| 낙관적 잠금 | 저장할 때 버전을 비교, 늦은 사람은 실패 | 공유 문서 "다른 사람이 수정함" |
| 비관적 잠금 | 읽을 때 잠근다 (`FOR UPDATE`), 늦은 사람은 기다림 | 화장실 열쇠 |
| 스냅숏 읽기 | 보통 SELECT 는 첫 조회 때의 사진을 본다 | 사진 vs 창밖 |
| UNIQUE 제약 | 같은 줄은 DB 가 두 번 거절 — 마지막 방어선 | 출입 명부 |
| 잠그는 순서 | 여러 개는 모두 같은 순서로 잠근다 | 번호표 순서대로 |

- 한 번씩 보내면 완벽한데 30명이 동시에 보내면 깨지는 이유는? (읽기 → 검사 → 저장 사이의 틈)
- 단계 2 의 문제 4가지는? (정원 초과, 숫자 불일치, 500 교착, 중복)
- 교착 상태가 생긴 이유는? (외래 키 검사의 읽기 잠금 + UPDATE 의 쓰기 잠금)
- 낙관적 잠금과 비관적 잠금의 차이, 선착순에 비관적 잠금을 쓰는 이유는?
- `@Lock(PESSIMISTIC_WRITE)` 가 만드는 SQL 은? 잠금은 언제 풀리나? (트랜잭션 끝)
- 잠금을 넣었는데도 중복 신청이 된 이유는? (REPEATABLE READ 스냅숏 읽기)
- `existsBy` 검사와 UNIQUE 제약의 역할 차이는? / `DataIntegrityViolationException` 을 바꿔 던지는 이유는? (500 → 409)
- 409 Conflict 는 언제 쓰나? / `synchronized` 로 안 되는 이유는? (서버 여러 대)

### 13주차 연습문제 - 잠그는 순서 & Postman 동시 요청

- 문제 : 모집글 F, G 를 함께 신청(`?postIds=F,G`)할 때 짝수 번째 회원은 G, F 순서로 보낸다 (실험 화면 "짝수 번째 회원은 모집글 순서를 거꾸로") → 정원 30 으로 넉넉한데 10명 안팎이 500 (교착 상태)
- 왜 교착 상태가 생기나 : `confirm()` 은 받은 순서대로 모집글을 `FOR UPDATE` 로 잠근다

  | 시간 | 홀수 회원 (F,G) | 짝수 회원 (G,F) |
  |---|---|---|
  | 1 | F 잠금 ✓ | G 잠금 ✓ |
  | 2 | G 잠금 → 짝수 회원이 풀 때까지 기다림 | F 잠금 → 홀수 회원이 풀 때까지 기다림 |
  | 3 | 서로를 기다리며 멈춤 → DB 가 하나를 롤백 → `CannotAcquireLockException` → 500 | |

- 해결 : 모두 같은 순서로 잠그면 교착이 없다 (번호표 순서대로) → [EnrollmentService.java](demo/src/main/java/com/example/demo/model/service/EnrollmentService.java) `confirm()` 에서 번호를 `TreeSet` 으로 정렬한 뒤 잠근다

  ```java
  // [13주차 연습문제 1] 잠그는 순서 : 번호 순으로 정렬(TreeSet)해서 모두 같은 순서로 잠근다
  Set<Long> orderedIds = new TreeSet<>(postIds); // 작은 번호부터, 중복 번호는 하나로
  for (Long postId : orderedIds) {
      Post post = postRepository.findByIdForUpdate(postId) ...
  }
  return orderedIds.size();
  ```

  | 구분 | 고치기 전 (받은 순서) | 고친 뒤 (`TreeSet` 번호 순) |
  |---|---|---|
  | 홀수 회원 (F,G) | F → G 잠금 | F → G 잠금 |
  | 짝수 회원 (G,F) | **G → F** 잠금 | F → G 잠금 (정렬) |
  | 먼저 F 를 잡지 못한 사람은 | G 를 쥔 채 F 를 기다린다 → 교착 | 아무것도 쥐지 않고 줄을 선다 → 교착 없음 |

  - `List` 대신 `TreeSet` : 정렬 + 중복 제거 → `?postIds=5,4,5` 처럼 같은 번호가 두 번 와도 1개로 센다 (돌려주는 개수도 `orderedIds.size()`)
  - 바구니 확정(11주차, `LinkedHashSet`)과 신청 API(13주차, `List`) 모두 같은 `confirm()` 을 거치므로 둘 다 해결된다

- 확인 (캡처용 H2 메모리 DB, `/rush.html` : 모집글 `4,5`(F,G) · 서로 다른 회원 · 30 · 짝수 번째 거꾸로)

  | # | 실험 | 기대 결과 | 결과 |
  |---|---|---|---|
  | 1 | 고치기 전 거꾸로 섞기 · 30 | 500 이 7 ~ 13개 | 성공 18 · 거절 0 · **500 12**, 터미널 `Deadlock detected` |
  | 2 | 고친 뒤 같은 실험 (초기화 후 3번 반복) | 30명 모두 성공, 500 없음 | 3번 모두 성공 30 · 거절 0 · 500 0, Deadlock 0회 ✓ |
  | 3 | 게시판 확인 | F · G 신청인원 30 = 실제 30 | F · G 모두 "마감" (30/30) ✓ |

- 테스트 : [LockOrderTests.java](demo/src/test/java/com/example/demo/LockOrderTests.java) (2개 추가 → 전체 96개 통과)
  - `mixedOrderConcurrentConfirmHasNoDeadlock` : 20명이 같은 순간 출발, 짝수 번째는 G,F → 실패 0, F · G 신청 인원 20 = 실제 신청 40줄 (고치기 전 코드로 돌리면 12건 실패)
  - `reversedOrderIsConfirmed` : `G, F, G` 순서로 보내도 2개 확정, F · G 각각 1명

#### 실행 화면

![연습 ① 고치기 전 : F,G 거꾸로 섞기 30명 → 성공 18 · 서버 오류 12](demo/docs/images/week13-ex1-before.png)
*연습 ① 고치기 전 : F,G 를 30명이 동시에(짝수 번째는 5,4) → 성공 18 · 거절 0 · 서버 오류(500) 12 - 정원이 넉넉한데도 교착 상태*

![연습 ① 고치기 전 게시판 : F · G 모집 18/30](demo/docs/images/week13-ex1-before-board.png)
*연습 ① 고치기 전 게시판 : 교착으로 롤백된 12명은 신청되지 않아 F · G "모집 18/30"*

![연습 ① 고친 뒤 : 같은 실험 → 성공 30 · 서버 오류 0](demo/docs/images/week13-ex1-after.png)
*연습 ① 고친 뒤 (`TreeSet`) : 같은 실험 → 성공 30 · 거절 0 · 서버 오류 0 (5,4 로 보낸 회원도 200)*

![연습 ① 고친 뒤 게시판 : F · G 마감 (30/30)](demo/docs/images/week13-ex1-after-board.png)
*연습 ① 고친 뒤 게시판 : F · G 모두 "마감" - 30명 모두 신청됨*

## Lighthouse 성능 점검

- 2026-09-16 로컬 서버 측정: 데스크톱 96점, 모바일 60점
- 가장 큰 저하 원인 1: 미사용 CSS 약 292 KiB(모바일 예상 절감 1.23초)
- 가장 큰 저하 원인 2: 미사용 JavaScript 약 85 KiB(모바일 예상 절감 0.40초)
- 원인: 원본 TemplateMo가 Bootstrap, Bootstrap Icons, Magnific Popup, jQuery 플러그인 전체를 불러오지만 현재 화면은 그중 일부만 사용합니다.
- 첫 화면 아래의 이미지는 `loading="lazy"`로 지연 로딩했습니다.
- Lighthouse 점수는 PC 상태와 네트워크 환경에 따라 달라질 수 있습니다.

## 실행

`demo` 폴더에서 실행합니다.

```powershell
.\mvnw.cmd spring-boot:run
```

브라우저에서 `http://localhost:8080`으로 접속합니다.

VS Code를 다시 연면 프로젝트 설정이 JDK 25를 새 터미널의 `JAVA_HOME`으로 지정합니다. 이미 열려 있던 터미널이라면 다음처럼 현재 세션만 맞춘 뒤 실행합니다.

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-25.0.4'
.\mvnw.cmd test
```
