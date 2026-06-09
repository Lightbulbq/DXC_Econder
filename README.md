# DXC_Encoder

Simple Java encoder/decoder demonstrating a shift-based obfuscation scheme.

Features

- `Encoder` class with `public String encode(String plainText)` and `public String decode(String encodedText)`.
- Preserves characters not in the reference table.

Build & Run

```bash
javac Encoder.java
java Encoder
```

Behavior

- The first character of the encoded output is the randomly chosen offset character.
- The rest of the message is the shifted characters according to the reference table.

Example

- Input: `HELLO WORLD`
- Output (example): `EDAHHK SKNH/` (offset varies because it's chosen randomly)

License

- MIT-like: use as you wish.
