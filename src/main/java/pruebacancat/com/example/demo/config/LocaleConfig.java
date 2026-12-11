package pruebacancat.com.example.demo.config;

import java.util.Locale;
import java.util.Enumeration;
import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

@Configuration
public class LocaleConfig implements WebMvcConfigurer {

    @Bean
    public LocaleResolver localeResolver() {

        SessionLocaleResolver resolver = new SessionLocaleResolver();

        resolver.setDefaultLocaleFunction(request -> {

            Set<String> idiomas = Set.of("es", "en", "pt");

            Enumeration<Locale> locales = request.getLocales();

            while (locales.hasMoreElements()) {

                Locale locale = locales.nextElement();

                if (idiomas.contains(locale.getLanguage())) {

                    return Locale.forLanguageTag(locale.getLanguage());
                }
            }

            return Locale.forLanguageTag("es");
        });

        return resolver;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {

        LocaleChangeInterceptor interceptor = new LocaleChangeInterceptor();

        interceptor.setParamName("lang");
        interceptor.setIgnoreInvalidLocale(true);

        return interceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(localeChangeInterceptor());
    }
}