package org.springframework.boot.logging.log4j2;

import org.apache.logging.log4j.util.PropertySource;

import java.util.function.BiConsumer;

/**
 * Log4j 2.14.1 uyumluluk shim'i.
 *
 * Spring Boot 4.x'in orijinal SpringBootPropertySource sınıfı yeni Log4j2 API'siyle
 * derlendi; 2.14.1 PropertiesUtil::reload bu sınıfı servis olarak yüklediğinde
 * IncompatibleClassChangeError fırlatıyor. Bu sınıf aynı FQCN ile BOOT-INF/classes'a
 * girerek Spring Boot'un sürümünün önüne geçer ve uyumlu bir no-op sağlar.
 */
public class SpringBootPropertySource implements PropertySource {

    @Override
    public int getPriority() {
        return -100;
    }

    @Override
    public void forEach(BiConsumer<String, String> action) {
        // no-op: Log4j 2.14.1 ile uyumluluk için boş bırakıldı
    }

    @Override
    public CharSequence getNormalForm(Iterable<? extends CharSequence> tokens) {
        return PropertySource.Util.join(tokens);
    }
}
