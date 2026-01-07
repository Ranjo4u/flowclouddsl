package org.flowcloud.dsl.formatting2

import org.eclipse.xtext.formatting2.AbstractFormatter2
import org.eclipse.xtext.formatting2.IFormattableDocument
import org.flowcloud.dsl.flowCloudDSL.Model

/**
 * Minimal formatter stub.
 * You can improve formatting rules later.
 */
class FlowCloudDSLFormatter extends AbstractFormatter2 {
  override protected void configureFormatting(IFormattableDocument document) {
    // no-op for starter
  }

  def dispatch void format(Model model, extension IFormattableDocument document) {
    // no-op
  }
}
