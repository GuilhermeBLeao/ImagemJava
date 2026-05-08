# Imagem Java

Projeto Java com interface gráfica Swing para exibir uma imagem relacionada ao Java.

## Descrição

O programa abre uma janela (`JFrame`) com fundo branco e carrega a imagem `java.png` a partir da pasta de recursos.

## Código principal

```text
src/main/ImagemJava.java
src/resources/java.png
```

## Como executar

```bash
javac -d out src/main/ImagemJava.java
xcopy src\resources out\resources\ /E /I /Y
java -cp out main.ImagemJava
```

## Tecnologias utilizadas

- Java
- Swing
- AWT

## Objetivo

Praticar criação de janelas com Swing, carregamento de imagens por recursos e organização de arquivos em pacotes.

