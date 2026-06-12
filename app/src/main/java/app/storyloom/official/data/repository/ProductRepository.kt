package app.storyloom.official.data.repository

import app.storyloom.official.data.model.Product
import app.storyloom.official.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Nineteen Eighty-Four",
            description = "George Orwell's chilling vision of a totalitarian future where every thought is watched. A landmark of dystopian fiction that remains hauntingly relevant today.",
            category = ProductCategory.FICTION,
            price = 8.49,
            imageUrl = "https://images.unsplash.com/photo-1495446815901-a7297e633e8d?w=600",
        ),
        Product(
            id = 2,
            title = "Charlotte's Web",
            description = "E.B. White's gentle tale of an unlikely friendship between a pig named Wilbur and a clever spider named Charlotte. A tender story about loyalty, kindness, and the magic of words.",
            category = ProductCategory.CHILDRENS,
            price = 6.29,
            imageUrl = "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=600",
        ),
        Product(
            id = 3,
            title = "A Short History of Nearly Everything",
            description = "Bill Bryson takes readers on a witty, sweeping tour of science — from the Big Bang to the rise of civilisation — making the biggest ideas in the universe feel wonderfully accessible.",
            category = ProductCategory.NON_FICTION,
            price = 11.49,
            imageUrl = "https://images.unsplash.com/photo-1532012197267-da84d127e765?w=600",
        ),
        Product(
            id = 4,
            title = "Collins GCSE English Revision Guide",
            description = "A clear, structured guide to GCSE English Language and Literature, packed with annotated extracts, model answers, and exam technique tips to build confidence before the big day.",
            category = ProductCategory.EDUCATIONAL,
            price = 9.99,
            imageUrl = "https://images.unsplash.com/photo-1519682337058-a94d519337bc?w=600",
        ),
        Product(
            id = 5,
            title = "Matilda",
            description = "Roald Dahl's much-loved story of a brilliant little girl with unloving parents, a cruel headmistress, and a kind teacher who helps her discover her extraordinary gift.",
            category = ProductCategory.CHILDRENS,
            price = 6.99,
            imageUrl = "https://images.unsplash.com/photo-1551029506-0807df4e2031?w=600",
        ),
        Product(
            id = 6,
            title = "The Hobbit",
            description = "J.R.R. Tolkien's beloved adventure follows reluctant hero Bilbo Baggins on a journey to reclaim a dwarven kingdom from a fearsome dragon. The perfect gateway into Middle-earth.",
            category = ProductCategory.FICTION,
            price = 8.99,
            imageUrl = "https://images.unsplash.com/photo-1476275466078-4007374efbbe?w=600",
        ),
        Product(
            id = 7,
            title = "Quiet: The Power of Introverts",
            description = "Susan Cain's groundbreaking exploration of introversion challenges the idea that the world only rewards the loudest voices, and celebrates the strengths of quieter minds.",
            category = ProductCategory.NON_FICTION,
            price = 10.99,
            imageUrl = "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?w=600",
        ),
        Product(
            id = 8,
            title = "KS2 Mental Maths Workbook",
            description = "Daily practice sheets designed to sharpen mental arithmetic skills for Key Stage 2 pupils, with progressively challenging exercises aligned to the National Curriculum.",
            category = ProductCategory.EDUCATIONAL,
            price = 7.49,
            imageUrl = "https://images.unsplash.com/photo-1524578271613-d550eed05c1d?w=600",
        ),
        Product(
            id = 9,
            title = "The Tiger Who Came to Tea",
            description = "Judith Kerr's timeless picture book about an unexpected and very hungry visitor who turns an ordinary afternoon into a delightful adventure for Sophie and her mummy.",
            category = ProductCategory.CHILDRENS,
            price = 6.49,
            imageUrl = "https://images.unsplash.com/photo-1503095396549-807759245b35?w=600",
        ),
        Product(
            id = 10,
            title = "To Kill a Mockingbird",
            description = "Harper Lee's powerful coming-of-age story set in the Deep South, seen through the eyes of young Scout Finch as her father defends a man unjustly accused of a terrible crime.",
            category = ProductCategory.FICTION,
            price = 7.99,
            imageUrl = "https://images.unsplash.com/photo-1605870445919-838d190e8e1b?w=600",
        ),
        Product(
            id = 11,
            title = "Educated: A Memoir",
            description = "Tara Westover's extraordinary true story of growing up off the grid in rural Idaho and her relentless pursuit of education, leading her all the way to Cambridge University.",
            category = ProductCategory.NON_FICTION,
            price = 12.49,
            imageUrl = "https://images.unsplash.com/photo-1483279013481-d5d3815c2196?w=600",
        ),
        Product(
            id = 12,
            title = "The Times Student Atlas",
            description = "A beautifully illustrated atlas covering world geography, climate, and culture, designed to support classroom learning and spark curiosity about the wider world.",
            category = ProductCategory.EDUCATIONAL,
            price = 13.49,
            imageUrl = "https://images.unsplash.com/photo-1582281298055-e25b84a30b0b?w=600",
        ),
    )

    fun observeById(id: Int): Flow<Product?> = flowOf(products.find { it.id == id })

    fun getById(id: Int): Product? = products.find { it.id == id }

    fun observeAll(): Flow<List<Product>> = flowOf(products)

    suspend fun getAll(): List<Product> = products
}
