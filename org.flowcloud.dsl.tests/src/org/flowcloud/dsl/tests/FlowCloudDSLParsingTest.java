package org.flowcloud.dsl.tests;

import com.google.inject.Inject;
import org.eclipse.xtext.junit4.InjectWith;
import org.eclipse.xtext.junit4.XtextRunner;
import org.eclipse.xtext.junit4.util.ParseHelper;
import org.flowcloud.dsl.flowCloudDSL.Pipeline;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(XtextRunner.class)
@InjectWith(FlowCloudDSLInjectorProvider.class)
public class FlowCloudDSLParsingTest {

    @Inject
    private ParseHelper<Pipeline> parseHelper;

    @Test
    public void parsesMinimalPipeline() throws Exception {
        String input = String.join("\n",
                "pipeline ci",
                "  triggers { push }",
                "  job build on ubuntu-latest {",
                "    step checkout uses actions/checkout@v4",
                "    step tests run \"./gradlew test\"",
                "  }" );

        Pipeline p = parseHelper.parse(input);
        Assert.assertNotNull(p);
        Assert.assertEquals("ci", p.getName());
        Assert.assertEquals(1, p.getJobs().size());
        Assert.assertEquals("build", p.getJobs().get(0).getName());
    }
}
