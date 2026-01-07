package org.flowcloud.dsl.formatting2;

import org.eclipse.xtext.formatting2.AbstractFormatter2;
import org.eclipse.xtext.formatting2.IFormattableDocument;
import org.flowcloud.dsl.flowCloudDSL.Pipeline;

/**
 * Minimal formatter to satisfy Xtext generator bindings.
 * You can extend this later with real formatting rules.
 */
public class FlowCloudDSLFormatter extends AbstractFormatter2 {

    @Override
    protected void configureFormatting(IFormattableDocument document) {
        // No-op starter: keep default formatting.
    }

    protected void format(Pipeline pipeline, IFormattableDocument document) {
        // No-op starter.
    }
}
