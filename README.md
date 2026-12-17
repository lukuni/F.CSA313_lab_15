# F.CSA313 Лаб 15: Code review ба CI

- **Оюутны нэр:** Ч.Оюумаа
- **Оюутны код:** B232270133
- **Репо:** https://github.com/lukuni/F.CSA313_lab_15

## 1. Орчин (`results/versions.txt`)

```text
openjdk version "27.0.1.1" 2026-11-17
OpenJDK Runtime Environment Homebrew (build 27.0.1.1)
OpenJDK 64-Bit Server VM Homebrew (build 27.0.1.1, mixed mode, sharing)
Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8)
Maven home: /opt/homebrew/Cellar/maven/3.10.2/libexec
Java version: 27.0.1.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk/27.0.1.1/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "mac os x", version: "26.1", arch: "aarch64", family: "mac"
```

## 2. `main` салбарын хамгаалалт (ruleset `protect-main`, active)

| Дүрэм | Тохиргоо |
|---|---|
| Pull request шаардах | Тийм. Шаардах approval: 0 |
| Required status check | `build` |
| Салбар `main`-тэй шинэчлэгдсэн байх | Тийм (strict) |
| Force push хориглох | Тийм (`non_fast_forward`) |
| Review thread заавал resolve хийх | Үгүй |
| Зөвшөөрөх merge арга | merge, squash, rebase |

`main` руу шууд push хийхэд татгалзсан (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Required status check "build" is expected.
remote: - Changes must be made through a pull request.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

Bypass list хоосон. Эхэндээ ruleset-д target branch тохируулаагүй байсан тул `aea7489`, `87f17f9` commit-ууд `main` руу шууд орсон. Үүнийг force push хийлгүй [PR #1](https://github.com/lukuni/F.CSA313_lab_15/pull/1)-ээр зассан.

GitHub-ийн дугаарлалт лабынхаас нэгээр зөрнө:

| Лаб | GitHub | Агуулга |
|---|---|---|
| PR #1 | [#2](https://github.com/lukuni/F.CSA313_lab_15/pull/2) | `multiply`, `divide` |
| PR #2 | [#3](https://github.com/lukuni/F.CSA313_lab_15/pull/3) | `percentOf`, улаан CI |

## 3. Code review-ийн олдвор

Ганцаараа хийсэн хувилбар: өөрийн PR-аа checklist-ийн дагуу шалгаж, AI туслахаар нэмэлт review хийлгэсэн.

| № | PR | Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|---|---|
| 1 | #2 | `multiply(Integer.MAX_VALUE, 2)` int overflow болох ч тест байхгүй (`Calculator.java:22`) | Correctness | **Зассан.** Overflow-г баримтласан тест нэмсэн. |
| 2 | #2 | `divide(Integer.MIN_VALUE, -1)` overflow болох ч тест байхгүй (`Calculator.java:34`) | Correctness | **Зассан.** Энэ тохиолдлыг баримтласан тест нэмсэн. |
| 3 | #3 | `b == 0` үед 0 буцаах нь зөв үү, `divide` шиг exception шидэх нь тууштай биш үү (`Calculator.java:39`) | Correctness | **Няцаасан.** 0 буцаах нь даалгаврын заасан зан төлөв. `percentOfZeroDenominatorReturnsZero` тест баримтжуулсан. |
| 4 | #3 | `a` эсвэл `b` сөрөг үеийн тест байхгүй (`Calculator.java:41`) | Tests/BVA | **Зассан.** `percentOfNegativeNumerator`, `percentOfNegativeDenominator` тест нэмсэн. |

### AI review (`review-ai.md`)

AI туслах PR #2 дээр 6 мөр гаргасны 5 нь үйлдэл шаардсан олдвор байсан. Тэдгээрийн 2-ыг (`divide` overflow, хуучирсан Javadoc) хүлээн авч, 3-ыг (exception-ий мессеж шалгах, `ArithmeticException`, оролтын шалгалт) няцаасан. Худал дохио 3/5 буюу 60% болсон нь Лекц 15-ын ~25%-иас өндөр боловч цөөн олдвор дээрх тооцоо юм. `divide` overflow-г би болон AI хоёул олсон, харин `multiply` overflow миний review-д, хуучирсан Javadoc AI-ийн review-д гарсан.

## 4. CI түүх: улаан → улаан → ногоон

PR: https://github.com/lukuni/F.CSA313_lab_15/pull/3
(Лабын PR #2 тул үр дүнгийн файлууд `pr2-*` нэртэй.)

| Commit | `build` | Тайлбар |
|---|---|---|
| `9901ca5` | failure | Checkstyle |
| `956c7bc` | failure | JaCoCo coverage |
| `e10f043` | success | Ногоон |
| `a2d4909` | success | Review-ийн дараах засвар |

### Улаан 1: Checkstyle (`results/pr2-1-ci-log.txt`)

```text
[ERROR] Calculator.java:37:19: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
[ERROR] Calculator.java:38:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] Calculator.java:39:17: '*' is not followed by whitespace. [WhitespaceAround]
[ERROR] Calculator.java:39:17: '*' is not preceded with whitespace. [WhitespaceAround]
[ERROR] Calculator.java:39:23: '/' is not followed by whitespace. [WhitespaceAround]
[ERROR] Calculator.java:39:23: '/' is not preceded with whitespace. [WhitespaceAround]
```

(Замыг товчилсон.)

### Улаан 2: JaCoCo (`results/pr2-2-ci-log.txt`)

```text
[INFO] You have 0 Checkstyle violations.
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

## 5. Яагаад эхний логт JaCoCo гараагүй вэ (Maven lifecycle)

Maven-ийн default lifecycle дараалсан phase-уудтай: `validate` → `compile` → `test` → `package` → `verify` → `install` → `deploy`. `mvn verify` нь `verify` хүртэлх phase-уудыг дарааллаар нь ажиллуулдаг бөгөөд аль нэг нь унавал build зогсоно. Энэ төсөлд Checkstyle `validate` phase дээр ажилладаг тул эхний commit дээр build тэндээ зогсож, тест болон JaCoCo огт ажиллаагүй. Style зассаны дараа build цааш явж, coverage шалгалт дээр унасан.

## 6. Дүгнэлт

PR #2 дээр CI ногоон байсан ч review-гээр `multiply`, `divide`-ийн overflow-г баримтлах тест дутууг олсон. PR #3 дээр сөрөг утгын тест дутууг олж зассан бол `b == 0` үеийн саналыг үндэслэлтэй няцаасан. CI харин нэршил, хаалт, хоосон зайн 6 зөрчлийг мөр, баганатай нь барьсан. Мөн line coverage 0.70 нь шаардлагатай 0.80-д хүрээгүйг хэмжиж, merge-ийг хаасан. CI дүрмээр шалгаж болох зүйлийг тогтмол шалгадаг бол review нь зан төлөвийн сонголтыг асуудаг тул хоёр нь бие биеэ нөхдөг. PR бүр жижиг, нэг зорилготой, CI хэдхэн арван секундэд хариу өгдөг байсан тул алдааг олж засах эргэлт түргэн байсан. Энэ PR, review, CI-ийн процессыг би курсын төслүүддээ хэрэглэх нь зүйтэй гэж үзэж байна. Хамтрагчтай ажиллах үедээ шаардах approval-ыг 1 болгож, review-г заавал хийдэг болгоно.
