package org.flowcloud.dsl;

import org.eclipse.xtext.ISetup;

/**
 * Initialization support for running the DSL without Eclipse.
 */
public class FlowCloudDSLStandaloneSetup extends FlowCloudDSLStandaloneSetupGenerated implements ISetup {
	public static void doSetup() {
		new FlowCloudDSLStandaloneSetup().createInjectorAndDoEMFRegistration();
	}
}
