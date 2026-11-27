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
