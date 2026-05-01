package app.bcgap.store.data.repository

import app.bcgap.store.R
import app.bcgap.store.data.model.Article
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ArticleRepository {
    private val articles = listOf(
        Article(
            id = 1,
            title = "How to Choose the Right Everyday Shoes",
            readingTime = "6–7 minutes",
            content = """
                Choosing the right everyday shoes is more important than most people think. The right pair can improve comfort, posture, and even long-term joint health. Many people focus only on appearance, but functionality should come first. Your daily routine plays a big role in determining what type of shoe you actually need. Walking long distances requires different support than sitting in an office all day. Understanding this difference helps you avoid discomfort and unnecessary foot strain.

                One of the key factors in choosing shoes is fit. Shoes that are too tight can cause blisters and long-term foot issues. Shoes that are too loose may lead to instability and lack of support. It is best to try shoes in the afternoon when your feet are slightly swollen. This gives a more realistic idea of how they will feel during the day. Always make sure there is enough space for your toes to move comfortably.

                Another important aspect is cushioning and support. Some shoes are designed with extra padding for shock absorption. This is especially useful if you walk on hard surfaces like concrete. Arch support is also crucial for maintaining proper alignment of your feet. People with flat feet or high arches should choose shoes designed for their specific structure. Ignoring support needs can lead to long-term discomfort.

                The material of the shoe also matters. Breathable materials like mesh help keep your feet cool and dry. Leather provides durability and a more structured fit, but may require a break-in period. Synthetic materials can offer a balance between comfort and affordability. Weather conditions should also influence your choice of material. For example, waterproof shoes are essential in rainy climates.

                Finally, consider versatility and style. A good everyday shoe should match multiple outfits and occasions. Neutral colors like black, white, or gray are often the most flexible. However, comfort should always come before aesthetics. Investing in a high-quality pair often saves money in the long run. A well-chosen shoe can last for years with proper care.
            """.trimIndent(),
            imageRes = R.drawable.article_1
        ),
        Article(
            id = 2,
            title = "Proper Care for Leather Shoes",
            readingTime = "6 minutes",
            content = """
                Leather shoes are known for their durability and classic appearance, but they require proper care. Without maintenance, leather can crack, fade, or lose its shape over time. Regular cleaning is essential to preserve both appearance and structure. Many people underestimate how quickly dirt and moisture can damage leather. Establishing a simple care routine can significantly extend the life of your shoes. Even a few minutes of maintenance can make a noticeable difference.

                The first step in caring for leather shoes is cleaning them properly. Use a soft brush or cloth to remove surface dirt after each wear. Avoid using harsh chemicals that can damage the leather’s natural oils. A slightly damp cloth is usually enough for light cleaning. For deeper cleaning, specialized leather cleaners are recommended. Always let the shoes dry naturally, away from direct heat sources.

                Conditioning is another essential part of leather shoe care. Leather can dry out over time, especially in dry or cold climates. A good leather conditioner restores moisture and keeps the material flexible. Apply it evenly using a soft cloth and allow it to absorb fully. This process helps prevent cracking and extends the shoe’s lifespan. Conditioning should be done every few weeks depending on usage.

                Polishing helps maintain the shoe’s shine and provides an extra layer of protection. Choose a polish that matches the shoe color for best results. Apply it in small circular motions and buff with a clean cloth. Polishing not only improves appearance but also protects against minor scratches. However, over-polishing should be avoided as it can clog the leather pores. A balanced routine is key to maintaining natural texture.

                Proper storage is equally important for leather shoes. Always store them in a cool, dry place away from sunlight. Using shoe trees helps maintain their shape and prevents creasing. Avoid stacking shoes on top of each other to prevent deformation. If shoes get wet, allow them to dry slowly and naturally. Good storage habits ensure your leather shoes remain in excellent condition for years.
            """.trimIndent(),
            imageRes = R.drawable.article_2
        ),
        Article(
            id = 3,
            title = "Seasonal Shoe Selection and Maintenance Tips",
            readingTime = "7 minutes",
            content = """
                Different seasons require different types of footwear. Wearing the wrong shoes for the weather can lead to discomfort and damage. In summer, breathable and lightweight shoes are essential. In winter, insulation and water resistance become more important. Spring and autumn often require versatile shoes that can handle changing conditions. Understanding seasonal needs helps you build a practical shoe collection.

                Summer shoes should prioritize ventilation and comfort. Materials like mesh and canvas allow air circulation and reduce sweating. Open designs like sandals or lightweight sneakers are popular choices. However, protection should not be ignored, especially for long walks. UV exposure and heat can also affect shoe materials over time. Regular cleaning helps prevent odor and bacteria buildup.

                Winter shoes require insulation and protection from moisture. Waterproof materials are essential for snow and rain. Thick soles provide better grip on slippery surfaces. Insulated lining helps keep feet warm in low temperatures. It is also important to dry winter shoes properly after use. Neglecting moisture can lead to long-term damage and odor issues.

                During transitional seasons like spring and autumn, flexibility is key. Weather can change quickly, so adaptable footwear is important. Lightweight boots or durable sneakers are often ideal choices. Layered clothing and shoe protection sprays can help manage unpredictable conditions. These seasons are also a good time to rotate and clean your shoe collection. Proper rotation extends the life of all your shoes.

                Maintenance habits should also change with the seasons. In wet months, waterproofing treatments are especially useful. In dry months, dust and UV protection become more important. Regular inspection of soles and stitching helps catch early wear and tear. Rotating shoes prevents excessive strain on a single pair. A seasonal approach to shoe care ensures long-lasting comfort and durability.
            """.trimIndent(),
            imageRes = R.drawable.article_3
        )
    )

    fun observeArticles(): Flow<List<Article>> = flowOf(articles)

    fun getArticleById(id: Int): Article? = articles.find { it.id == id }
}
