# Password encoding using BCryptPasswordEncoder

It's a bad practice to store passwords in plaintext in either the code or in the database. So, we keep it in encrypted/encoded format.

Once we add the spring-security dependency, a number of password encoder options are provided to us and BCrypt is one of the popular choices.

## What does BCrypt do?

It is not a simple encoding like Base64 which anyone can decode.

It is also not like key based encryption where the encrypted text can stil be decrypted to plaintext if you have the key.

BCrypt Encoder is ** hashing based ** which means once encrypted/encoded there is not way to see it back in plaintext.

Inside the code, it reads plaintext, applies hashing function and matches the result with its own encoded value.

It's safe, secure and easy.

## Simple use-case

This code is a simple use case of new user registration where a new user sends in his/her username and password which we store in datbase.

The password is encrypted and stored in the database in encryoted format. So, even if somebody gets access to the database, they won't be able to read the password text.

For the sake of simplicity, we have used H2 database.
