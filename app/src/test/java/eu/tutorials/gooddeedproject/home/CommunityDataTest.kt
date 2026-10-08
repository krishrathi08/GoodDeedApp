package eu.tutorials.gooddeedproject.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

class CommunityDataTest {
    @Test
    fun postDefaults() {
        val post = Post()
        assertEquals(0, post.likes)
        assertNull(post.taggedEventId)
        assertEquals(PostType.USER, post.type)
    }

    @Test
    fun postWithCommentsStartsUnliked() {
        val item = PostWithComments(post = Post(id = "p1"))
        assertFalse(item.isLiked)
        assertEquals(0, item.comments.size)
    }
}
