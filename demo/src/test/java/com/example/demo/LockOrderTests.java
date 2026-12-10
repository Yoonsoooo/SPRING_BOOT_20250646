package com.example.demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.repository.CommentRepository;
import com.example.demo.model.repository.EnrollmentRepository;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;
import com.example.demo.model.service.EnrollmentService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

// 13주차 연습문제 1 : 잠그는 순서 (테스트용 H2 메모리 DB 사용)
// F,G 를 함께 신청할 때 짝수 번째 회원은 G,F 순서로 보내도 교착 상태(500)가 생기지 않아야 한다
@SpringBootTest
class LockOrderTests {

	static final int USERS = 20;

	@Autowired
	EnrollmentService enrollmentService;

	@Autowired
	MemberRepository memberRepository;

	@Autowired
	PostRepository postRepository;

	@Autowired
	EnrollmentRepository enrollmentRepository;

	@Autowired
	CommentRepository commentRepository;

	Member admin;
	Post f;
	Post g;

	@BeforeEach
	void setUp() {
		cleanUp();
		memberRepository.deleteAll();
		admin = memberRepository.save(member("admin", "관리자", "ADMIN"));
		for (int i = 1; i <= USERS; i++) {
			memberRepository.save(member(String.format("user%02d", i), "테스트" + i, "USER"));
		}
		f = saveRecruit("모집글 F", 30);
		g = saveRecruit("모집글 G", 30);
	}

	@AfterEach
	void tearDown() { // 다른 테스트의 memberRepository.deleteAll() 이 FK 때문에 실패하지 않도록
		cleanUp();
	}

	private void cleanUp() { // FK 순서 : 신청 · 댓글 → 글
		enrollmentRepository.deleteAll();
		commentRepository.deleteAll();
		postRepository.deleteAll();
	}

	// 거꾸로 보낸 G,F 도 정상 확정 (번호 순으로 처리), 같은 번호가 두 번 와도 1개로 센다
	@Test
	void reversedOrderIsConfirmed() {
		int count = enrollmentService.confirm("user01", List.of(g.getId(), f.getId(), g.getId()));

		assertEquals(2, count);
		assertEquals(1, postRepository.findById(f.getId()).orElseThrow().getAppliedCount());
		assertEquals(1, postRepository.findById(g.getId()).orElseThrow().getAppliedCount());
	}

	// 실험 화면과 같은 상황 : 20명이 동시에, 짝수 번째는 G,F 순서 → 모두 성공, 500(교착) 없음, 인원 = 실제
	@Test
	void mixedOrderConcurrentConfirmHasNoDeadlock() throws Exception {
		ExecutorService pool = Executors.newFixedThreadPool(USERS);
		CountDownLatch start = new CountDownLatch(1);
		List<Future<?>> results = new ArrayList<>();
		for (int i = 1; i <= USERS; i++) {
			String username = String.format("user%02d", i);
			List<Long> ids = (i % 2 == 0) ? List.of(g.getId(), f.getId()) : List.of(f.getId(), g.getId());
			results.add(pool.submit(() -> {
				start.await(); // 모두 같은 순간 출발
				return enrollmentService.confirm(username, ids);
			}));
		}
		start.countDown();

		int failed = 0;
		for (Future<?> result : results) {
			try {
				result.get(30, TimeUnit.SECONDS);
			} catch (Exception e) {
				failed++; // 고치기 전에는 Deadlock → CannotAcquireLockException
			}
		}
		pool.shutdown();

		assertEquals(0, failed);
		assertEquals(USERS, postRepository.findById(f.getId()).orElseThrow().getAppliedCount());
		assertEquals(USERS, postRepository.findById(g.getId()).orElseThrow().getAppliedCount());
		assertEquals(USERS * 2, enrollmentRepository.count());
	}

	private Post saveRecruit(String title, Integer capacity) {
		Post post = new Post();
		post.setTitle(title);
		post.setContent("내용");
		post.setAuthor(admin);
		post.setCapacity(capacity);
		post.setCreatedAt(LocalDateTime.now());
		return postRepository.save(post);
	}

	private Member member(String username, String name, String role) {
		Member member = new Member();
		member.setUsername(username);
		member.setPassword("$2a$10$abcdefghijklmnopqrstuuJ0t2ZbH0Yt7oD8Yp6q1nC1i6Gm8lQ5e");
		member.setName(name);
		member.setRole(role);
		return member;
	}
}
