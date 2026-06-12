package app.storyloom.official.data.repository

import app.storyloom.official.data.model.Product
import app.storyloom.official.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "The Very Hungry Caterpillar",
            description = "Eric Carle's beloved classic follows a tiny caterpillar as he eats his way through a week of colourful foods. A perfect introduction to counting, days of the week, and nature for the very youngest readers.",
            category = ProductCategory.CHILDRENS,
            price = 6.99,
            imageUrl = "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=600",
        ),
        Product(
            id = 2,
            title = "Harry Potter and the Philosopher's Stone",
            description = "J.K. Rowling's world-changing debut novel introduces the orphan Harry Potter to a secret world of magic and wonder. A timeless coming-of-age story beloved by readers of all ages.",
            category = ProductCategory.FICTION,
            price = 9.99,
            imageUrl = "https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=600",
        ),
        Product(
            id = 3,
            title = "Sapiens: A Brief History of Humankind",
            description = "Yuval Noah Harari's landmark exploration of how Homo sapiens came to dominate the planet. Combines history, science, and philosophy into a compelling narrative that challenges our assumptions about who we are.",
            category = ProductCategory.NON_FICTION,
            price = 12.99,
            imageUrl = "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f?w=600",
        ),
        Product(
            id = 4,
            title = "Oxford Primary Dictionary",
            description = "The essential reference for primary school children aged 7–11. Clear, child-friendly definitions, example sentences, and illustrated entries make learning vocabulary a joy rather than a chore.",
            category = ProductCategory.EDUCATIONAL,
            price = 8.49,
            imageUrl = "https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?w=600",
        ),
        Product(
            id = 5,
            title = "Where the Wild Things Are",
            description = "Maurice Sendak's masterpiece of children's literature follows young Max to a land of wild creatures. A poetic exploration of imagination, adventure, and the comfort of home.",
            category = ProductCategory.CHILDRENS,
            price = 7.49,
            imageUrl = "https://images.unsplash.com/photo-1535905557558-afc4877a26fc?w=600",
        ),
        Product(
            id = 6,
            title = "Pride and Prejudice",
            description = "Jane Austen's sparkling comedy of manners follows the witty Elizabeth Bennet as she navigates society, love, and the insufferable Mr Darcy. One of the most beloved novels in the English language.",
            category = ProductCategory.FICTION,
            price = 5.99,
            imageUrl = "https://images.unsplash.com/photo-1474932430478-367dbb6832c1?w=600",
        ),
        Product(
            id = 7,
            title = "Thinking, Fast and Slow",
            description = "Nobel laureate Daniel Kahneman reveals the two systems that drive the way we think — and the hidden biases that influence every decision we make. Essential reading for anyone interested in the mind.",
            category = ProductCategory.NON_FICTION,
            price = 11.99,
            imageUrl = "https://images.unsplash.com/photo-1506880018603-83d5b814b5a6?w=600",
        ),
        Product(
            id = 8,
            title = "Key Stage 2 Maths Complete Study",
            description = "A comprehensive revision guide covering all Key Stage 2 maths topics with clear explanations, worked examples, and practice questions. Fully aligned with the National Curriculum.",
            category = ProductCategory.EDUCATIONAL,
            price = 10.49,
            imageUrl = "https://images.unsplash.com/photo-1509228468518-180dd4864904?w=600",
        ),
        Product(
            id = 9,
            title = "The Gruffalo",
            description = "Julia Donaldson and Axel Scheffler's perfect picture book follows a quick-witted mouse who outwits fearsome woodland predators by inventing a terrifying imaginary creature — only to come face to face with the real thing.",
            category = ProductCategory.CHILDRENS,
            price = 6.49,
            imageUrl = "https://images.unsplash.com/photo-1471970394675-613138e45da3?w=600",
        ),
        Product(
            id = 10,
            title = "Atomic Habits",
            description = "James Clear's revolutionary guide to building good habits and breaking bad ones. Packed with proven strategies backed by science, this book has helped millions of readers make tiny changes that deliver remarkable results.",
            category = ProductCategory.NON_FICTION,
            price = 13.99,
            imageUrl = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?w=600",
        ),
        Product(
            id = 11,
            title = "The Lion, the Witch and the Wardrobe",
            description = "C.S. Lewis's enchanting fantasy transports four siblings through a wardrobe into the magical kingdom of Narnia, where an evil witch has imprisoned the land in eternal winter. A classic of imaginative literature.",
            category = ProductCategory.FICTION,
            price = 7.99,
            imageUrl = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?w=600",
        ),
        Product(
            id = 12,
            title = "GCSE Science Revision Guide",
            description = "Everything students need to succeed in GCSE Combined Science. Covers all three sciences — biology, chemistry, and physics — with clear notes, diagrams, and exam-style practice questions.",
            category = ProductCategory.EDUCATIONAL,
            price = 14.99,
            imageUrl = "https://images.unsplash.com/photo-1532094349884-543559c63cf4?w=600",
        ),
    )

    fun observeById(id: Int): Flow<Product?> = flowOf(products.find { it.id == id })

    fun getById(id: Int): Product? = products.find { it.id == id }

    fun observeAll(): Flow<List<Product>> = flowOf(products)

    suspend fun getAll(): List<Product> = products
}
