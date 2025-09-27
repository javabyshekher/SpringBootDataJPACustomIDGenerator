package in.ashokit.generator;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

import java.util.Random;

public class MyIdGenerator implements IdentifierGenerator {

    @Override
    public Object generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) {
        // generate a random number with four digits
        // generate each digit randomly
        Random random = new Random();
        int r1 = random.nextInt(10);
        int r2 = random.nextInt(10);
        int r3 = random.nextInt(10);
        int r4 = random.nextInt(10);
        String str = r1 + "" + r2 + "" + r3 + "" + r4;
        Long id = Long.parseLong(str);
        return id;
    }
}
