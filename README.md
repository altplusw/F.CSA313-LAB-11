# Лаб 11 — PIT mutation testing

**Д.Бүрэнтөгс · B222270092**

```text
$ java -version
openjdk version "17.0.21.1" 2026-11-17 LTS
OpenJDK Runtime Environment Microsoft-16059596 (build 17.0.21.1+2-LTS)
OpenJDK 64-Bit Server VM Microsoft-16059596 (build 17.0.21.1+2-LTS, mixed mode, sharing)

$ mvn -version
Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)
Maven home: <toolchain>\apache-maven-3.9.11
Java version: 17.0.21.1, vendor: Microsoft, runtime: <toolchain>\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Эхний хэмжилт

JaCoCo дээр мөрийн хамралт **25/25 (100%)**, салааны хамралт **38/41** гарсан. PIT дээр **63-аас 17 (27%)** мутант баригдсан. Тестүүд бүх мөрийг ажиллуулсан ч буцаасан утгыг яг тулгаагүй учраас буруу хариу гарсан олон тохиолдлыг алджээ.

![JaCoCo эхний тайлан](results/jacoco-start.png)

[JaCoCo CSV](results/jacoco-start.csv) · [Maven verify](results/mvn-verify-start.txt) · [PIT эхний гүйлт](results/pit-start.txt)

## A. Амьд үлдсэн 46 мутант

Нэг мөрөнд ижил шалтгаантай мутациудыг нэгтгээд тоог нь бичив.

| Мөр | PIT-ийн тайлбар | Тоо | Ангилал | Үндэслэл ба хийх зүйл |
|---|---|---:|---|---|
| 20 | changed conditional boundary | 2 | Тест дутуу | 0 эсвэл 100 дээр алдаа шиддэг болж болох тул яг энэ хоёр утгыг шалгана. |
| 23 | changed conditional boundary | 1 | Тест дутуу | Яг 90 оноо B болж болох тул 90 дээр A-г шалгана. |
| 24 | changed conditional boundary | 1 | Тест дутуу | Яг 80 оноо C болж болох тул 80 дээр B-г шалгана. |
| 25 | changed conditional boundary | 1 | Тест дутуу | Яг 70 оноо D болж болох тул 70 дээр C-г шалгана. |
| 26 | changed conditional boundary | 1 | Тест дутуу | Яг 60 оноо F болж болох тул 60 дээр D-г шалгана. |
| 23–26 | removed conditional - replaced comparison check with false / true | 8 | Тест дутуу | Нөхцөл тогтмол болбол зарим оноонд буруу дүн гарна, тиймээс хүрээ бүрийн үсгийг яг тулгана. |
| 23–27 | replaced return value with "" | 5 | Тест дутуу | Хоосон мөр null биш тул хуучин шалгалтыг давна, иймээс A–F утгыг яг шалгана. |
| 36 | Changed switch default to be first case | 1 | Тест дутуу | F-г default-аар 0 оноо өгөхийн оронд эхний салаагаар бодвол голч буруу гарна, тиймээс F-ийн голчийг 0 гэж шалгана. |
| 38, 40 | Replaced double addition with subtraction | 2 | Тест дутуу | B эсвэл D-ийн оноог хасахад голч буурсан ч муждаа үлдэж болох тул дунджийг яг тулгана. |
| 44 | replaced double return with 0.0d | 1 | Тест дутуу | Үргэлж 0 буцаахад хуучин мужийн шалгалт өнгөрөх тул 0-ээс өөр зөв дундаж шалгана. |
| 48 | changed conditional boundary | 2 | Тест дутуу | Голч 0 эсвэл кредит 0 дээр алдаа шидэж болох тул энэ хоёр заагийг тусгаж шалгана. |
| 48 | removed conditional - replaced comparison check with true | 1 | Тест дутуу | Голчийн доод хязгаарыг алгасахад сөрөг голч зөвшөөрөгдөх тул сөрөг оролтод алдаа шидэхийг шалгана. |
| 51 | removed conditional - replaced equality check with false / true | 2 | Тест дутуу | Сахилгын төлөвийг үл харгалзвал тэтгэлэг буруу олгогдоно, тиймээс өндөр голчтой хоёр төлөвийн хариуг яг тулгана. |
| 52 | changed conditional boundary | 2 | Тест дутуу | Голч 3.8 эсвэл кредит 15 дээр 100% алдагдаж болох тул яг зааг дээр шалгана. |
| 52 | removed conditional - replaced comparison check with false / true | 4 | Тест дутуу | Голч, кредитийн аль нэг шалгалт өөрчлөгдвөл 100% буруу олгогдож эсвэл олгогдохгүй тул заагийн хоёр талыг шалгана. |
| 52 | replaced int return with 0 | 1 | Тест дутуу | 0 нь хэвийн мужид байгаа ч 100% авах ёстой тул 100-г яг шалгана. |
| 53 | changed conditional boundary | 2 | Тест дутуу | Голч 3.4 эсвэл кредит 12 дээр 70% алдагдаж болох тул яг зааг дээр шалгана. |
| 53 | removed conditional - replaced comparison check with false / true | 4 | Тест дутуу | Голч, кредитийн аль нэг шалгалт өөрчлөгдвөл 70% буруу олгогдож эсвэл олгогдохгүй тул заагийн хоёр талыг шалгана. |
| 53 | replaced int return with 0 | 1 | Тест дутуу | 0 нь хэвийн мужид байгаа ч 70% авах ёстой тул 70-г яг шалгана. |
| 54 | changed conditional boundary | 1 | Тест дутуу | Яг 3.0 дээр 50%-ийн оронд 0 гарч болох тул 3.0-г шалгана. |
| 54 | removed conditional - replaced comparison check with false / true | 2 | Тест дутуу | Нөхцөл тогтмол бол 50% эсвэл 0% буруу гарах тул 3.0 болон түүнээс бага голчийг шалгана. |
| 54 | replaced int return with 0 | 1 | Тест дутуу | 50% авах ёстой тохиолдолд 0 буцаах тул 50-г яг шалгана. |

## B. Тестээ сайжруулсан нь

| Хэмжилт | Барьсан мутант | Mutation Coverage | PIT гаралт |
|---|---:|---:|---|
| Эхлэл | 17/63 | 27% | [pit-start.txt](results/pit-start.txt) |
| B1 · Яг утга шалгасан | 45/63 | 71% | [pit-B1.txt](results/pit-B1.txt) |
| B2 · Зааг утга нэмсэн | 63/63 | 100% | [pit-B2.txt](results/pit-B2.txt) |

B1-д өмнөх оролтуудаа хэвээр хэрэглээд `assertNotNull` болон мужийн шалгалтыг `assertEquals` болгосон. Жишээ нь 95 оноо A, 3.9 голч ба 16 кредиттэй үед 100% гарахыг шууд шалгасан.

B2-т дүнгийн зааг болон доорх оноо, A–F дүн бүрийн голч, тэтгэлгийн голч ба кредитийн заагийг нэмсэн. Жишээ нь 90 дээр A, 89.99 дээр B, 3.8 голч ба 15 кредиттэй үед 100%, 14 кредиттэй үед 70% гарахыг шалгасан. Эцэст нь PIT-ийн Test Strength 100% болсон.

![PIT эцсийн тайлан](results/pit-B2.png)

## C. Гараар хийсэн мутаци

`scholarship()` доторх `gpa >= 3.8`-ыг түр `gpa > 3.8` болгож `mvn test` ажиллуулав. 32 тестээс `scholarship_fullAwardAtExactCutoffs` ганцаараа унасан. Яг 3.8 голчтой, 15 кредиттэй үед 100%-ийн салааг алгасаад 70% руу орсон.

```text
ScholarshipCalculatorTest.scholarship_fullAwardAtExactCutoffs:77 expected: <100> but was: <70>
```

[Гар мутацийн бүтэн гаралт](results/mvn-test-manual-mutant.txt). Туршилтын дараа `git restore src/main` ажиллуулсан.

Equivalent мутантын жишээ гэвэл `gpa()` доторх `default: break;` мөрийг `default: total += 0; break;` болгох. Нийлбэр 0-ээс эхлээд A–D-ийн эерэг оноогоор л нэмэгддэг учраас F дээр 0 нэмсэн ч нийлбэр болон буцаах голч ижил байна.

## Дүгнэлт

Мөрийн хамралт кодын хэдэн мөр ажилласныг харуулдаг. Mutation score нь кодыг бага зэрэг өөрчлөхөд тестүүд хэдэн өөрчлөлтийг барьсныг харуулдаг. Эхэнд мөрийн хамралт 100% байсан ч 46 мутант амьд үлдсэн. Яг хариуг тулгахад 28 мутант нэмж баригдсан. Үлдсэн 18-ыг заагийн тестүүд барьсан. AI-аар тест бичүүлэхэд ч сул assertion үлдэж болох тул PIT ажиллуулаад амьд мутантуудыг нь шалгах хэрэгтэй. Заагийн оролт эсвэл хүлээх утга дутсан бол тэр хэсгийн тестийг нэмээд дахин хэмжиж болно.

## Дахин ажиллуулах

```bash
mvn clean verify
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```
