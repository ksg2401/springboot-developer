package me.scpark.springdeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest // @Transactional 롤백 효과
public class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @Test
    @Sql("/insert-members.sql")

    void getAllMembers(){
        // given(준비)
        // when (실행)
        List<Member> members =  memberRepository.findAll(); // select * from member;

        //then (검증)
        assertThat(members.size()).isEqualTo(3);
    }

    @Test
    @Sql("/insert-members.sql")

    void getMemberById(){
        //given

        //when
        Member member = memberRepository.findById(2L).get();
        //then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Test
    @Sql("/insert-members.sql")

    void getMemberByName(){
        //given

        //when

        // 이름이 'c'인 member 검색 : select * from member where name =:name;
        Member member = memberRepository.findByName("C").get();

        //then
        assertThat(member.getId()).isEqualTo(3);
    }

    @DisplayName("레코드 삽입 테스트")
    @Test
    void saveMember(){
        // given
        Member m = new Member("scpark");

        // when : 레코드 삽입 테스트
        Member savedMember = memberRepository.save(m);
        // 1. Member 객체 m에 primary key인 id가 없으면 :
        //  insert into member(name) values('scpark')
        // 2. Member  객체 m에 primary key가 이미 설정되어 있으면
        //     update member set name = 'scpark' where id = 1;
        // save 메서드가 성공하면 삽입된 또는 update된 레코드를 Member 객체로 반환
        // 3. return new Member(부여된 id, "scpark");


        //then
        // Optional<Member>
        assertThat(savedMember.getId()).isNotNull();// 삽입에 성공했는지 체크.
        // MemberRepository의 findById() 메서드는
        // 1. select * from member where id = :id
        // 2. return new Optional<Member>(1L, "scpark");

//        Long id = savedMember.getId();
//        Optional<Member> result = memberRepository.findById(id);
//        // select * from member where id = :id
//        Member member = result.get();
//        String name = member.getName();
//        assertThat(name).isEqualTo("scpark");

        //위의 줄을 한줄로 요약함
        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("scpark");

    }

    @DisplayName("2개의 레코드를 한 번에 삽입하는 테스트")
    @Test
    void saveMembers(){
        //given
        List<Member> members = List.of(new Member("HongGilDong"),
                new Member("Park MunSu"));

        //when
        memberRepository.saveAll(members);

        // then 2개를 넣었을 경우 2개가 다 들어갔는지 확인
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll(){
        //given
        //when
        memberRepository.deleteAll();

        //then
        assertThat(memberRepository.findAll().size()).isZero();
    }

    @Sql("/insert-members.sql")
    @DisplayName("Update Test")
    @Test
    void update(){
        //given
        Member member = memberRepository.findById(2L).get();
        //when
        member.changeName("scpark");
//        memberRepository.save(member);
        //then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("scpark");
    }
}

