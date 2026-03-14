import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ObjectDebugger {

    public static void inspect(Object obj) {

        if (obj == null) {
            System.out.println("Объект равен null");
            return;
        }

        Class<?> type = obj.getClass();

        DebugLogger.info("Отладка объекта класса: " + type.getName());

        System.out.println("Поля класса:");

        for (Field field : type.getDeclaredFields()) {

            try {
                field.setAccessible(true);
                System.out.println(field.getName() + " = " + field.get(obj));
            } catch (Exception e) {
                System.out.println(field.getName() + " (нет доступа)");
            }

        }

        System.out.println("Методы класса:");

        for (Method method : type.getDeclaredMethods()) {
            System.out.println(method.getName() + "()");
        }

    }
}
