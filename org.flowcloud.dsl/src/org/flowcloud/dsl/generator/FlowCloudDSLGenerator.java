package org.flowcloud.dsl.generator;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.generator.IGenerator2;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;

/**
 * Starter generator hook for Eclipse/Xtext "Generate" action.
 * The CLI generator lives in the separate org.flowcloud.dsl.generator Gradle module.
 */
public class FlowCloudDSLGenerator implements IGenerator2 {

    @Override
    public void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        // Intentionally left blank.
        // Use org.flowcloud.dsl.generator.FlowCloudGenerator (Groovy) for YAML generation.
    }
}
