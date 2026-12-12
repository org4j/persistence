package io.github.org4j.persistence;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.context.annotation.Import;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ModulePersistenceRegistrar.class)
public @interface EnableModulePersistence {

  String schema();

  String prefix();

  String changelog();

  /** One class from each package that holds the module's entities: its own, a library's. */
  Class<?>[] entities();
}
