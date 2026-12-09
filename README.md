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
- 13주차 - 동시성 제어 + 선착순 신청 완료 (`EnrollmentApiController` 신청 API `POST /api/enrollments?postIds=`, `ApiExceptionHandler` `IllegalStateException` → 409, 모집글 아닌 글 서버 검사, `/rush.html` 30명 동시 신청 실험, `PostRepository.findByIdForUpdate()` `@Lock(PESSIMISTIC_WRITE)` 비관적 잠금(`SELECT … FOR UPDATE`)으로 정원 초과·교착 500 해결, `Enrollment` `(member_id, post_id)` UNIQUE 제약 + `DataIntegrityViolationException` → "이미 신청" 409 로 중복 신청 방지)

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
  | 2 | "스터디" 검색 | 13개, 2페이지, 페이지 링크에 keyword 유지 | ✓ |
  | 2 | `' OR 1=1 --` 검색 | 0개 (파라미터 바인딩 → SQL 인젝션 안 됨) | ✓ |
  | 3 | 로그인 안 함 → 상세 | 댓글은 보이고 "로그인하면 댓글을 쓸 수 있습니다." | ✓ |
  | 3 | 빈 댓글 / 500자 초과 | "댓글은 1~500자로 입력하세요." | ✓ |
  | 4 | student1 이 student3 의 댓글 삭제 | 403 | ✓ |
  | 4 | admin 이 남의 댓글 삭제 | 삭제됨 | ✓ |
  | 5 | 댓글 달린 글 삭제 | 댓글도 함께 삭제 (500 아님) | ✓ |
  | 6 | 글·댓글 있는 회원 삭제 | 400 + "작성한 글이나 댓글이 있는 회원은 삭제할 수 없습니다." | ✓ |

- 테스트 : [PagingCommentTests.java](demo/src/test/java/com/example/demo/PagingCommentTests.java) (18개) - 페이징(첫 페이지·2페이지·잘못된 page), 검색(제목+내용, 검색 결과 페이징, 결과 없음, SQL 인젝션), 댓글 쓰기(비로그인 차단, 작성자 자동 지정, 빈 댓글·500자 초과, CSRF 403), 댓글 삭제(남의 댓글 403, 본인·관리자 삭제, 없는 댓글 404), 댓글 수 표시, cascade 글 삭제, 글·댓글 있는 회원 삭제 방지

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
  | ② | 범위 "작성자" + "관리자" 검색 | 관리자가 쓴 글만, 선택 상자 "작성자" 유지 | ✓ |
  | ② | 작성자 검색 결과 2페이지 | `type=writer` 가 유지되어 2페이지도 작성자 검색 결과 | ✓ |

- 테스트 : [PagingCommentTests.java](demo/src/test/java/com/example/demo/PagingCommentTests.java)에 3개 추가 (내가 쓴 글 페이징, 작성자 검색, 작성자 검색 2페이지 유지) → 총 21개

## 13주차 - 동시성 제어와 선착순 신청

- 단계 0 : 제공 코드 [rush.html](demo/src/main/resources/static/rush.html) · [rush.js](demo/src/main/resources/static/js/rush.js) (동시 신청 실험 화면 `/rush.html`), [sql/week13_concurrency.sql](demo/sql/week13_concurrency.sql) ①② 실행 (user01 ~ user30 / 1234, 모집글 D(정원 1) · E(정원 5) · F · G)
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
