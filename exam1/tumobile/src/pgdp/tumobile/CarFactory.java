package pgdp.tumobile;

/**
 * Given. Do not change this class, and do not look for the faulty cars in here:
 * your tests have to find them from the outside, like in the real exam.
 */
public final class CarFactory {
    private static final CarFactory instance = new CarFactory();

    enum Variant {
        VALID, NULL_CAR, NULL_ENGINE, NULL_FUELTANK, MISSING_WHEEL, ENGINE_ZERO_CONSUMPTION,
        ENGINE_NEGATIVE_CONSUMPTION, TANK_NEGATIVE_FUEL_LEVEL, FILL_WRONG_OVERFLOW, FILL_ACCEPTS_NEGATIVE,
        CONSUME_ACCEPTS_NEGATIVE, DIFFERENT_DIAMETER, DIFFERENT_WIDTH, SAME_WHEEL, WRONG_RANGE, WRONG_MAX_RANGE
    }

    static Variant variant = Variant.VALID;

    private CarFactory() {
    }

    public static CarFactory getInstance() {
        return instance;
    }

    public Car getAssembledCar() {
        Engine engine = new Engine(6.5);
        Fueltank tank = new Fueltank(50, 20);
        Wheel[] w = {new Wheel(40, 20, 2.2), new Wheel(40, 20, 2.3), new Wheel(40, 20, 2.2), new Wheel(40, 20, 2.4)};
        switch (variant) {
            case NULL_CAR -> {
                return null;
            }
            case NULL_ENGINE -> engine = null;
            case NULL_FUELTANK -> tank = null;
            case MISSING_WHEEL -> w[3] = null;
            case ENGINE_ZERO_CONSUMPTION -> engine = new Engine(0);
            case ENGINE_NEGATIVE_CONSUMPTION -> engine = new Engine(-4);
            case TANK_NEGATIVE_FUEL_LEVEL -> tank = new Fueltank(50, -5);
            case FILL_WRONG_OVERFLOW -> tank = new Fueltank(50, 20) {
                @Override
                public double fill(double amount) {
                    super.fill(amount);
                    return 0;
                }
            };
            case FILL_ACCEPTS_NEGATIVE -> tank = new Fueltank(50, 20) {
                @Override
                public double fill(double amount) {
                    if (amount < 0) {
                        setFuelLevel(getFuelLevel() + amount);
                        return 0;
                    }
                    return super.fill(amount);
                }
            };
            case CONSUME_ACCEPTS_NEGATIVE -> tank = new Fueltank(50, 20) {
                @Override
                public double consume(double amount) {
                    if (amount < 0) {
                        setFuelLevel(getFuelLevel() - amount);
                        return 0;
                    }
                    return super.consume(amount);
                }
            };
            case DIFFERENT_DIAMETER -> w[2] = new Wheel(42, 20, 2.2);
            case DIFFERENT_WIDTH -> w[1] = new Wheel(40, 22, 2.3);
            case SAME_WHEEL -> w[3] = w[0];
            case WRONG_RANGE, WRONG_MAX_RANGE -> {
                boolean range = variant == Variant.WRONG_RANGE;
                return new Car(engine, tank, w[0], w[1], w[2], w[3]) {
                    @Override
                    public double getRange() {
                        return range ? super.getMaxRange() : super.getRange();
                    }

                    @Override
                    public double getMaxRange() {
                        return range ? super.getMaxRange() : getFueltank().getCapacity() / getEngine().getConsumption();
                    }
                };
            }
            default -> {
            }
        }
        return new Car(engine, tank, w[0], w[1], w[2], w[3]);
    }
}
