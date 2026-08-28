import org.junit.Assert;
import org.junit.Test;
import java.util.List;
public class FizzBuzzTest {

    public static final String FIZZ = "Fizz";
    public static final String BUZZ = "Buzz";

    @Test
    public void should_returnNumbers_whenNotAMultipleOf3Or5(){
        FizzBuzz game=new FizzBuzz();
        List<String> numberList=game.getNumbers();
        Assert.assertEquals("1",numberList.get(0));
        Assert.assertEquals("2",numberList.get(1));
        Assert.assertEquals("7",numberList.get(6));
        Assert.assertEquals("13",numberList.get(12));
    }
    @Test
    public void should_returnFizz_whenNotAMultipleOf3(){
        FizzBuzz game=new FizzBuzz();
        List<String> numberList=game.getNumbers();
        Assert.assertEquals(FIZZ,numberList.get(2));
        Assert.assertEquals(FIZZ,numberList.get(5));
        Assert.assertEquals(FIZZ,numberList.get(8));
        Assert.assertEquals(FIZZ,numberList.get(11));
    }@Test
    public void should_returnBuzz_whenNotAMultipleOf5(){
        FizzBuzz game=new FizzBuzz();
        List<String> numberList=game.getNumbers();
        Assert.assertEquals(BUZZ,numberList.get(4));
        Assert.assertEquals(BUZZ,numberList.get(9));
        Assert.assertEquals(BUZZ,numberList.get(19));
        Assert.assertEquals(BUZZ,numberList.get(24));
    }@Test
    public void should_returnFizzBuzz_whenNotAMultipleOf3And5(){
        FizzBuzz game=new FizzBuzz();
        List<String> numberList=game.getNumbers();
        Assert.assertEquals(FIZZ+BUZZ,numberList.get(14));
        Assert.assertEquals(FIZZ+BUZZ,numberList.get(29));
        Assert.assertEquals(FIZZ+BUZZ,numberList.get(59));
        Assert.assertEquals(FIZZ+BUZZ,numberList.get(89));
    }

}
