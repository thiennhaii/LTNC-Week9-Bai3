import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {
    @Test
    public void testAdd() {
        MathUtils mathUtils = new MathUtils();
        int sum = mathUtils.add(5, 7);
        // Cố tình sửa kỳ vọng thành 13 thay vì 12
        assertEquals(13, sum, "5 + 7 phải bằng 13");
    }
}