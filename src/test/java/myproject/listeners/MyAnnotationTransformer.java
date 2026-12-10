package myproject.listeners;

import org.testng.IAnnotationTransformer;

/**
 * TestNG annotation transformer hook.
 *
 * <p>An {@link IAnnotationTransformer} can rewrite TestNG annotations at runtime
 * (for example, add retry logic to every @Test). This class is currently an
 * empty placeholder, so it changes nothing. To use it, register it in the
 * TestNG suite XML with a {@code <listeners>} entry.
 */
public class MyAnnotationTransformer implements IAnnotationTransformer {


}
