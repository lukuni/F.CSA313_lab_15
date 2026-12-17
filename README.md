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

Шууд push татгалзагдсан нотолгоо: `results/direct-push-rejected.txt`

## 3. Code review-ийн олдвор (PR #3)

| № | Ангилал | Байршил | Олдвор | Шийдвэр |
|---|---|---|---|---|
| 1 | Correctness | `Calculator.java:39` | `b == 0` үед 0 буцаах нь зөв үү? `divide` шиг exception шидэх нь илүү тууштай биш үү? | **Няцаасан.** 0 буцаах нь даалгаврын заасан зан төлөв. Энэ шийдвэрийг `percentOfZeroDenominatorReturnsZero` тест баримтжуулсан. |
| 2 | Tests/BVA | `Calculator.java:41` | `a` эсвэл `b` сөрөг үеийн тест байхгүй. | **Зассан.** `percentOfNegativeNumerator`, `percentOfNegativeDenominator` тест нэмсэн. |

## 4. CI түүх: улаан → улаан → ногоон

PR: https://github.com/lukuni/F.CSA313_lab_15/pull/3
(Лабын хоёр дахь PR тул үр дүнгийн файлууд `pr2-*` нэртэй.)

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

## 5. Maven lifecycle

Maven-ийн default lifecycle нь дараалсан phase-уудтай: `validate` → `compile` → `test` → `package` → `verify` → `install` → `deploy`. Аль нэг phase-ийг дуудахад түүний өмнөх бүх phase ажиллана. Иймээс `mvn verify` нь кодыг compile хийж, тест ажиллуулж, package хийсний дараа чанарын шалгалтуудыг гүйцэтгэнэ. Аль нэг шалгалт амжилтгүй болбол build зогсож, CI улаан болно. Энэ лабд эхлээд Checkstyle, дараа нь JaCoCo-ийн coverage шалгалт build-ийг зогсоосон.

## 6. Дүгнэлт

Энэ лабаар `main` салбарыг ruleset-ээр хамгаалж, өөрчлөлтийг зөвхөн pull request болон CI-ийн шалгалтаар оруулах урсгалыг туршсан. CI эхний удаад method-ийн нэр, хаалт, хоосон зайн зөрчлийг Checkstyle-аар барьсан. Style зассаны дараа line coverage 0.70 байсан тул шаардлагатай 0.80-д хүрэхгүй гэж дахин унасан. Review дээр сөрөг утгын тест дутуу байгааг олж, тест нэмж зассан. Харин `b == 0` үеийн санал дээр даалгаврын заасан зан төлөвийг үндэслэн няцааж, шийдвэрийг тестээр баримтжуулсан. CI нь дүрмээр шалгаж болох алдааг автоматаар барьдаг бол review нь зан төлөвийн сонголт, дутуу тохиолдлыг хэлэлцэхэд хэрэгтэй байсан. Манай ruleset approval шаарддаггүй тул review хийсэн эсэхийг GitHub албаддаггүй нь анхаарах сул тал юм.
