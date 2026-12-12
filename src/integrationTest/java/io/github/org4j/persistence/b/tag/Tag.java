package io.github.org4j.persistence.b.tag;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Tag {
  @Id Long id;
  String name;
}
