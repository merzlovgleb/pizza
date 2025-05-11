package ru.mai.base.pizza.demo

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class DemoService(
    private val authorRepository: AuthorRepository,
    private val bookRepository: BookRepository,
) {
    val logger = LoggerFactory.getLogger(this::class.java)

    fun run(vararg args: String?) {
        val author = Author()
        authorRepository.save(author)

        val book1 = Book(title = "dsadas", author = author)
        val book2 = Book(title = "dsadascx", author = author)
        bookRepository.saveAll(listOf(book1, book2))

        println("Authors:")
        authorRepository.findAllWithOutNProblem().forEach { println(it) }

//        println("Books:")
//        bookRepository.findAll().forEach { println(it) }
    }
}
