package com.hamed.breeds.domain

data class Breed(val name: String, val subBreeds: List<String> = emptyList())
