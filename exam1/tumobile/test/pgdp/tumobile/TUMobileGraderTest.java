package pgdp.tumobile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

/** Grades YOUR TUMobileTest: it runs it once against a correct car and once against each faulty car. */
@DisplayName("Exam 1 · Task 3 · TUMobile (15 P.)")
class TUMobileGraderTest {
    private static final Map<CarFactory.Variant, String> FAULTS = Map.ofEntries(
            Map.entry(CarFactory.Variant.NULL_CAR, "the factory returns no car"),
            Map.entry(CarFactory.Variant.NULL_ENGINE, "a car without engine"),
            Map.entry(CarFactory.Variant.NULL_FUELTANK, "a car without fuel tank"),
            Map.entry(CarFactory.Variant.MISSING_WHEEL, "a car with a missing wheel"),
            Map.entry(CarFactory.Variant.ENGINE_ZERO_CONSUMPTION, "an engine without consumption"),
            Map.entry(CarFactory.Variant.ENGINE_NEGATIVE_CONSUMPTION, "an engine with negative consumption"),
            Map.entry(CarFactory.Variant.TANK_NEGATIVE_FUEL_LEVEL, "a tank with a negative fuel level"),
            Map.entry(CarFactory.Variant.FILL_WRONG_OVERFLOW, "fill returns the wrong overflow"),
            Map.entry(CarFactory.Variant.FILL_ACCEPTS_NEGATIVE, "fill accepts a negative amount"),
            Map.entry(CarFactory.Variant.CONSUME_ACCEPTS_NEGATIVE, "consume accepts a negative amount"),
            Map.entry(CarFactory.Variant.DIFFERENT_DIAMETER, "wheels with different diameters"),
            Map.entry(CarFactory.Variant.DIFFERENT_WIDTH, "wheels with different widths"),
            Map.entry(CarFactory.Variant.SAME_WHEEL, "one wheel mounted twice"),
            Map.entry(CarFactory.Variant.WRONG_RANGE, "getRange computes the wrong value"),
            Map.entry(CarFactory.Variant.WRONG_MAX_RANGE, "getMaxRange computes the wrong value"));

    private static TestExecutionSummary runStudentTests(CarFactory.Variant variant) {
        CarFactory.Variant before = CarFactory.variant;
        CarFactory.variant = variant;
        try {
            Launcher launcher = LauncherFactory.create();
            SummaryGeneratingListener listener = new SummaryGeneratingListener();
            launcher.execute(LauncherDiscoveryRequestBuilder.request()
                    .selectors(selectClass(TUMobileTest.class)).build(), listener);
            return listener.getSummary();
        } finally {
            CarFactory.variant = before;
        }
    }

    private static void assertValidCarPasses() {
        String source;
        try {
            source = Files.readString(Path.of("test/pgdp/tumobile/TUMobileTest.java"));
        } catch (IOException e) {
            throw new AssertionError("Cannot read TUMobileTest.java", e);
        }
        for (String forbidden : new String[] {"new Car(", "new Engine(", "new Fueltank(", "new Wheel(", "new CarFactory("}) {
            assertFalse(source.contains(forbidden), "TUMobileTest must not create its own objects: " + forbidden);
        }
        assertFalse(source.contains("@ParameterizedTest"), "Only @Test is allowed.");
        TestExecutionSummary valid = runStudentTests(CarFactory.Variant.VALID);
        assertTrue(valid.getTestsFoundCount() > 0, "TUMobileTest contains no tests.");
        assertEquals(0, valid.getTotalFailureCount(),
                "Your tests must all pass for a correctly built car, but " + valid.getTotalFailureCount() + " failed.");
    }

    @TestFactory
    Stream<DynamicTest> detectsFaultyCars() {
        return Arrays.stream(CarFactory.Variant.values())
                .filter(v -> v != CarFactory.Variant.VALID)
                .map(v -> DynamicTest.dynamicTest("detects " + FAULTS.get(v) + " (1 P.)", () -> {
                    assertValidCarPasses();
                    long failed = runStudentTests(v).getTotalFailureCount();
                    assertTrue(failed > 0, "You did not detect: " + FAULTS.get(v) + ". All your tests passed.");
                }));
    }
}
