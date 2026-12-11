package utils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.hs.utils.ImageLoader;

public class TestImageLoader {

	private String folderTrue = "images";
	private String folderFalse = "videos";
	private String name = "coin.png";

	@Test
	void testLoad() {
		assertTrue(ImageLoader.load(folderTrue, name).isSuccess());
		assertFalse(ImageLoader.load(folderFalse + "2", name).isSuccess());
	}
	
	@Test
	void testUrl() {
		assertNotNull(ImageLoader.getUrl("/" + folderTrue + "/" + name));
	}
}
