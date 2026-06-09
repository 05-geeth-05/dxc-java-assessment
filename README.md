# Encoder Assessment

## Overview

This project implements a simple character-based encoding and decoding system in Java.

The program uses a predefined reference table containing uppercase letters, numbers, and special characters. During encoding, a random offset character is selected from the table and prepended to the encoded message. The remaining characters are shifted based on the selected offset. During decoding, the offset character is extracted and used to reconstruct the original message.

## Features

* Random offset generation for each encoded message
* Encoding of supported characters using a custom reference table
* Decoding back to the original message
* Handles unsupported characters without modification
* Clean and object-oriented implementation in Java

## Reference Table

ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./

## How It Works

### Encoding

1. Select a random offset from the reference table.
2. Store the offset character as the first character of the encoded message.
3. For each character in the input:

   * Find its position in the reference table.
   * Shift its position using the generated offset.
   * Append the transformed character to the encoded output.
4. Return the encoded string.

### Decoding

1. Read the first character to determine the offset.
2. For each remaining character:

   * Find its position in the reference table.
   * Reverse the shift using the offset.
   * Append the original character to the decoded output.
3. Return the decoded string.

## Example

Input:
HELLO WORLD

Encoded Output:
(Randomized for every execution)

Decoded Output:
HELLO WORLD

## Project Structure

Encoder.java

## Compilation and Execution

Compile:

javac Encoder.java

Run:

java Encoder

## Technologies Used

* Java
* Object-Oriented Programming
* StringBuilder
* Random Number Generation

## Author

Geethan Baskaran
