package org.flowcloud.dsl.generator

import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext

/**
 * Xtext generator hook.
 * Starter implementation writes a placeholder.
 * For the coursework, you will implement YAML generation here or delegate to the Groovy generator module.
 */
class FlowCloudDSLGenerator extends AbstractGenerator {
  override doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
    fsa.generateFile('generated/README.txt', 'Generation hook works. Implement YAML generation next.')
  }
}
