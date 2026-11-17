```bash
"$HOME/java/jdk-25.0.2/bin/java" \
  -cp "$HOME/.m2/repository/org/hsqldb/hsqldb/2.7.4/hsqldb-2.7.4.jar" \
  org.hsqldb.util.DatabaseManagerSwing
```

```text
jdbc:hsqldb:file:/home/usuario/git/tpgr44/saluduydb;ifexists=true
```

```text
-Dsaluduy.db.url=jdbc:hsqldb:mem:saluduy_test
```