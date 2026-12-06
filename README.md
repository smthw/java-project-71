# Вычислитель отличий (Java)

[![hexlet-check](https://github.com/smthw/java-project-71/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/smthw/java-project-71/actions)
[![Java CI](https://github.com/smthw/java-project-71/actions/workflows/build.yml/badge.svg)](https://github.com/smthw/java-project-71/actions/workflows/build.yml)

## Описание

Gendiff — консольная утилита для сравнения двух конфигурационных файлов.
Программа определяет добавленные, удалённые, изменённые и неизменённые свойства.

## Возможности

- Поддержка входных форматов JSON и YAML.
- Поддержка массивов и вложенных объектов.
- Вывод результата в форматах stylish, plain и json.
- Использование stylish в качестве формата по умолчанию.

## Используемые технологии

- Java
- Gradle
- Picocli
- Jackson
- JUnit 5
- JaCoCo
- Spotless
- GitHub Actions

## Установка

Клонировать репозиторий:

```bash
git clone https://github.com/smthw/java-project-71.git
cd java-project-71/app
```

Собрать проект:

```bash
make build
```

Установить приложение:

```bash
make install
```

## Использование

Получить справку:

```bash
./build/install/app/bin/app --help
```

Сравнить файлы с форматом вывода по умолчанию:

```bash
./build/install/app/bin/app src/test/resources/f1.json src/test/resources/f2.json
```

Использовать формат plain:

```bash
./build/install/app/bin/app -f plain src/test/resources/f1.json src/test/resources/f2.json
```

Использовать формат json:

```bash
./build/install/app/bin/app -f json src/test/resources/f1.yml src/test/resources/f2.yml
```

## Демонстрация работы

[![asciicast](https://asciinema.org/a/3u2DdpyP8PBmsA3S.svg)](https://asciinema.org/a/3u2DdpyP8PBmsA3S)

[![asciicast](https://asciinema.org/a/p3WVy8qaV3BHOv6j.svg)](https://asciinema.org/a/p3WVy8qaV3BHOv6j)

[![asciicast](https://asciinema.org/a/a0FkHri2n5mkHpom.svg)](https://asciinema.org/a/a0FkHri2n5mkHpom)

[![asciicast](https://asciinema.org/a/amDb0D4UIZXcm7gx.svg)](https://asciinema.org/a/amDb0D4UIZXcm7gx)

[![asciicast](https://asciinema.org/a/jAQBTXuDBt83oxaF.svg)](https://asciinema.org/a/jAQBTXuDBt83oxaF)