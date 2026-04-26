import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletRegistration;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";
    private static final int MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    private static final int MAX_REQUEST_SIZE = 10 * 1024 * 1024; // 10MB

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[]{com.st.bai1.config.WebConfig.class};
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{com.st.bai1.config.WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        MultipartConfigElement multipartConfigElement =
                new MultipartConfigElement(UPLOAD_DIR, MAX_FILE_SIZE, MAX_REQUEST_SIZE, 0);
        registration.setMultipartConfig(multipartConfigElement);
    }
}
