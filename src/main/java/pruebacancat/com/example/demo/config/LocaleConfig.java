package pruebacancat.com.example.demo.config;

import java.util.Locale;
import java.util.Enumeration;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

@Configuration
public class LocaleConfig implements WebMvcConfigurer {

    private static final Set<String> IDIOMAS = Set.of("es", "en", "pt");

    private Locale detectarIdioma(HttpServletRequest request) {

        Enumeration<Locale> locales = request.getLocales();

        while (locales.hasMoreElements()) {

            Locale locale = locales.nextElement();

            if (IDIOMAS.contains(locale.getLanguage())) {

                return Locale.forLanguageTag(locale.getLanguage());
            }
        }

        return Locale.forLanguageTag("es");
    }

    @Bean
    public LocaleResolver localeResolver() {

        SessionLocaleResolver resolver = new SessionLocaleResolver() {

            @Override
            public Locale resolveLocale(HttpServletRequest request) {

                Locale idiomaNavegador = detectarIdioma(request);

                HttpSession session = request.getSession();

                String idiomaAnterior = (String) session.getAttribute(
                        "idiomaNavegador");

                if (!idiomaNavegador.getLanguage().equals(idiomaAnterior)) {

                    session.removeAttribute(LOCALE_SESSION_ATTRIBUTE_NAME);

                    session.setAttribute(
                            "idiomaNavegador",
                            idiomaNavegador.getLanguage()
                    );
                }

                return super.resolveLocale(request);
            }
        };

        resolver.setDefaultLocaleFunction(this::detectarIdioma);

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