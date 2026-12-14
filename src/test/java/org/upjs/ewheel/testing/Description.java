package org.upjs.ewheel.testing;

import org.junit.jupiter.api.DisplayNameGenerator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Description {

    String value();

    final class Generator extends DisplayNameGenerator.Standard {
        @Override
        public String generateDisplayNameForMethod(Class<?> testClass, Method testMethod) {
            Description description = testMethod.getAnnotation(Description.class);
            return description == null ? super.generateDisplayNameForMethod(testClass, testMethod)
                    : description.value();
        }
    }
}
