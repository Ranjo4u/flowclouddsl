package org.flowcloud.dsl.tests;

import com.google.inject.Injector;
import org.eclipse.xtext.junit4.IInjectorProvider;
import org.flowcloud.dsl.FlowCloudDSLStandaloneSetup;

/**
 * JUnit4 injector provider for FlowCloudDSL.
 */
public class FlowCloudDSLInjectorProvider implements IInjectorProvider {

    private Injector injector;

    @Override
    public Injector getInjector() {
        if (injector == null) {
            injector = new FlowCloudDSLStandaloneSetup().createInjectorAndDoEMFRegistration();
        }
        return injector;
    }
}
