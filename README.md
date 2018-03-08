<div align="center">

# 🔐 Classical & Modern Cryptography in Java

**Java implementations of 20 ciphers and crypto primitives: Caesar, Vigenère, Playfair, Hill, Bifid, Trifid, Polybius, Affine, Vernam, Permutation, AES, DES, RSA, ElGamal, Paillier, DSA, ECDSA, ECDH, MD5, SHA-1, Base64.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![2018](https://img.shields.io/badge/2018-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A collection of small, self-contained Java programs, one folder per algorithm, written to learn how classical ciphers and modern public-key / symmetric schemes work.

## ✨ Features

- Classical ciphers: Caesar, Vigenère, Affine, Playfair, Hill, Polybius, Bifid, Trifid, Vernam, permutation
- Symmetric: AES and DES with file-based encrypt/decrypt round trip (`CryptoFiles/`)
- Public-key: RSA, ElGamal, Paillier (homomorphic), DSA and ECDSA signatures, ECDH key exchange
- Hashes and encodings: MD5, SHA-1, Base64

## 🚀 Getting Started

```bash
cd rsa
javac -d out $(find . -name "*.java")
java -cp out <MainClass>   # each folder is a standalone project; ECDSA/ECDH need the Bouncy Castle jar
```

## 📁 Project Structure

```text
classical-cryptography-java/
├── aes/
│   └── AES/
├── Affine/
│   └── Affine/
├── base64/
│   └── base64/
├── bifid/
│   └── Bifid/
├── des/
│   └── DES/
├── dsa/
│   └── Dsa/
├── ecdh/
│   └── Paillier/
├── ECDSA/
│   └── ECDSA/
├── elgamal/
│   └── ElGamal/
├── hill/
│   └── HillCrypt/
├── md5/
│   └── sha1Example/
├── Paillier/
│   └── Paillier/
├── Permutasyon/
│   └── Permutation/
├── playfair/
│   └── Playfair/
└── … (7 more)
```

## 🎓 Context

Personal learning project. Demo keys in the code are toy values for illustration only, not for real use.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
