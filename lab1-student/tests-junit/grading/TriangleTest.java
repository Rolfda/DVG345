package grading;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import figures.*;
import geometry.Point2;

public class TriangleTest {
	@Test 
	@DisplayName("Triangel: Ogiltiga hörn avvisas")
	void invalidVertices() {
		assertThrows(IllegalArgumentException.class, () -> 
		new Triangle(new Point2(0, 0), new Point2(0, 0), new Point2(1, 1)));
	}

	@Test
	@DisplayName("Triangel: getCenter")
	void centerTest() {
		Triangle triangle = new Triangle(new Point2(0, 0), new Point2(50, 40), new Point2(40, 140));
		Point2 center = triangle.getCenter();
		assertEquals(center, new Point2(30, 60));
	}
}
