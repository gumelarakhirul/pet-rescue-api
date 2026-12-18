# Pet Rescue API

A Maven-based Java API with separate controllers for pets and rescue records.

## Start here

[Open `src/main`](src/main)

Review the pet and rescue controllers alongside [the mobile client](https://github.com/gumelarakhirul/pet-rescue-mobile). Use [pom.xml](pom.xml) to check Java and dependency requirements.

## Request validation

Run `mvn -Dtest=RequestValidationTest test` with Java 17 and Maven. These tests exercise Jakarta Validation directly without starting the API or connecting to SQL Server.

| Resource | Required input |
| --- | --- |
| `POST /api/pets` | Nonblank `namaPet` (100 characters maximum), `jenisPet` and `statusPet` (50 each). Optional `fotoPet` allows up to 255. |
| `POST /api/rescues` | Positive integer `idPet` and nonblank `lngLoc` and `latLoc` strings of up to 50 characters each. |

The coordinate field constraints check presence and length. They do not establish geographic validity.
