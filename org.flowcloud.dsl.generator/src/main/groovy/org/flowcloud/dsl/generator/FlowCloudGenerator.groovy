package org.flowcloud.dsl.generator

import org.eclipse.xtext.resource.XtextResourceSet
import org.flowcloud.dsl.FlowCloudDSLStandaloneSetup

/**
 * Starter compiler: FlowCloudDSL (.fcdsl) -> GitHub Actions workflow YAML.
 *
 * This is intentionally minimal. It proves end-to-end parsing + generation.
 * You will extend it in Iterations 2–3 (triggers, env, matrix, more steps, etc.).
 */
class FlowCloudGenerator {

    static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: FlowCloudGenerator <input.fcdsl> <output.yml>")
            System.exit(1)
        }

        def inputPath = args[0]
        def outputPath = args[1]

        // Initialise Xtext runtime
        def injector = new FlowCloudDSLStandaloneSetup().createInjectorAndDoEMFRegistration()
        def resourceSet = injector.getInstance(XtextResourceSet)

        def resource = resourceSet.getResource(org.eclipse.emf.common.util.URI.createFileURI(new File(inputPath).absolutePath), true)
        if (!resource.errors.isEmpty()) {
            System.err.println("Parse errors:")
            resource.errors.each { e -> System.err.println("- ${e.message}") }
            System.exit(2)
        }

        def model = resource.contents[0]
        def yaml = generateYaml(model)

        def outFile = new File(outputPath)
        outFile.parentFile?.mkdirs()
        outFile.text = yaml
        println("Generated: ${outFile.absolutePath}")
    }

    /**
     * Generates a very small subset of GitHub Actions YAML.
     *
     * Expected model shape (from grammar): Model -> Pipeline -> Jobs -> Steps.
     */
    static String generateYaml(Object model) {
        // Use Groovy's dynamic access so this keeps working even before you add generated EMF classes to IDE.
        def pipeline = model.pipeline
        def sb = new StringBuilder()

        sb.append("name: ").append(pipeline.name).append("\n")
        sb.append("on:\n")
        if (pipeline.triggers?.triggers) {
            pipeline.triggers.triggers.each { t ->
                def kind = t.eClass().name.toLowerCase().replace('trigger','')
                sb.append("  ").append(kind).append(":\n")
            }
        } else {
            sb.append("  push:\n")
        }

        sb.append("jobs:\n")
        pipeline.jobs.each { job ->
            sb.append("  ").append(job.name).append(":\n")
            sb.append("    runs-on: ").append(job.runsOn ?: 'ubuntu-latest').append("\n")
            sb.append("    steps:\n")
            job.steps.each { step ->
                def cls = step.eClass().name
                if (cls.equalsIgnoreCase('UsesStep')) {
                    sb.append("      - name: ").append(step.name ?: step.action).append("\n")
                    sb.append("        uses: ").append(step.action).append("\n")
                } else if (cls.equalsIgnoreCase('RunStep')) {
                    sb.append("      - name: ").append(step.name ?: 'Run').append("\n")
                    sb.append("        run: ").append(step.command).append("\n")
                }
            }
        }

        return sb.toString()
    }
}
