package pgdp.vehicles;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;

/**
 * The tests use reflection so that this task compiles even while your classes are still empty.
 * You never need to change this file.
 */
final class Reflect {
    private static final String PKG = "pgdp.vehicles.";

    private Reflect() {
    }

    static Class<?> type(String name) {
        try {
            return Class.forName(PKG + name);
        } catch (ClassNotFoundException e) {
            return fail("Type " + name + " is missing");
        }
    }

    static Object construct(String name, Class<?>[] params, Object... args) {
        Class<?> type = type(name);
        try {
            Constructor<?> c = type.getDeclaredConstructor(params);
            c.setAccessible(true);
            return c.newInstance(args);
        } catch (NoSuchMethodException e) {
            return fail(name + " needs a constructor " + name + signature(params));
        } catch (InvocationTargetException e) {
            throw rethrow(e);
        } catch (ReflectiveOperationException e) {
            return fail("Cannot create " + name + ": " + e);
        }
    }

    static Method method(Class<?> type, String name, Class<?>... params) {
        try {
            return type.getMethod(name, params);
        } catch (NoSuchMethodException e) {
            return fail(type.getSimpleName() + " needs a public method " + name + signature(params));
        }
    }

    static Object call(Object target, String name, Class<?>[] params, Object... args) {
        try {
            return method(target.getClass(), name, params).invoke(target, args);
        } catch (InvocationTargetException e) {
            throw rethrow(e);
        } catch (IllegalAccessException e) {
            return fail("Cannot call " + name + ": " + e);
        }
    }

    static Field field(Class<?> type, String name) {
        try {
            Field f = type.getDeclaredField(name);
            f.setAccessible(true);
            return f;
        } catch (NoSuchFieldException e) {
            return fail("The attribute \"" + name + "\" is missing in " + type.getSimpleName());
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static Object constant(String enumName, String constant) {
        Class type = type(enumName);
        if (!type.isEnum()) {
            fail(enumName + " must be an enum");
        }
        try {
            return Enum.valueOf(type, constant);
        } catch (IllegalArgumentException e) {
            return fail(enumName + "." + constant + " is missing");
        }
    }

    /** A stand-in object for an interface: abstract methods answer {@code accepts}, default methods run your code. */
    static Object powered(String interfaceName, boolean accepts) {
        Class<?> type = type(interfaceName);
        if (!type.isInterface()) {
            fail(interfaceName + " must be an interface");
        }
        InvocationHandler handler = (proxy, m, args) -> {
            if (m.isDefault()) {
                return InvocationHandler.invokeDefault(proxy, m, args);
            }
            return switch (m.getName()) {
                case "acceptsEnergySource" -> accepts;
                case "toString" -> "Machine";
                case "hashCode" -> System.identityHashCode(proxy);
                case "equals" -> proxy == args[0];
                default -> throw new UnsupportedOperationException(m.getName());
            };
        };
        return Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, handler);
    }

    static String output(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static RuntimeException rethrow(InvocationTargetException e) {
        Throwable cause = e.getCause();
        if (cause instanceof RuntimeException r) {
            return r;
        }
        if (cause instanceof Error err) {
            throw err;
        }
        return new RuntimeException(cause);
    }

    private static String signature(Class<?>[] params) {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < params.length; i++) {
            sb.append(i == 0 ? "" : ", ").append(params[i].getSimpleName());
        }
        return sb.append(")").toString();
    }
}
