package org.example;
import java.util.*;

public class Main {

    public static final class Context {
        public List<Manufacturer> previousManufacturers;
        public Product product;

        public Context(List<Manufacturer> previousManufacturers, Product product) {
            this.previousManufacturers = previousManufacturers;
            this.product = product;
        }
    }

    static final class Pipeline {
        public List<PipelineStep> steps = new ArrayList<>();

        public void execute(Context context) {
            for (PipelineStep step : steps ) {
                step.execute(context);
            }
        }
        public String describeSteps() {
            StringBuilder sb = new StringBuilder("Pipeline steps:\n");
            for (PipelineStep s : steps) {
                s.introspect(sb);
            }
            return sb.toString();
        }

        public void printSteps() {
            System.out.print(describeSteps());
        }

        public boolean replaceFirstInstance(Class<? extends PipelineStep> typeToReplace, PipelineStep newStep) {
            for (int i = 0; i < steps.size(); i++) {
                if (typeToReplace.isInstance(steps.get(i))) {
                    steps.set(i, newStep);
                    return true;
                }
            }
            return false;
        }

        public int replaceAll(Class<? extends PipelineStep> typeToReplace, PipelineStep newStep) {
            int counter = 0;
            for (int i = 0; i < steps.size(); i++) {
                if (typeToReplace.isInstance(steps.get(i))) {
                    steps.set(i, newStep);
                    counter++;
                }
            }
            return counter;
        }

        public int removeAll(Class<? extends PipelineStep> typeToRemove) {
            int before = steps.size();
            steps.removeIf(typeToRemove::isInstance);
            return before - steps.size();
        }
    }
    interface PipelineStep {
        void execute(Context context);
        void introspect(StringBuilder sb);
    }

    static class ChangeManufacturerPipelineStep implements PipelineStep {
        public Manufacturer manufacturer;

        @Override
        public void execute(Context context) {
            Functions.changeManufacturerAdapter(context, manufacturer);
        }
        @Override
        public void introspect(StringBuilder sb) {
            sb.append("[Pipeline] Change manufacturer -> ").append(manufacturer.getName()).append('\n');
        }

        public ChangeManufacturerPipelineStep(Manufacturer manufacturer) {
            this.manufacturer = manufacturer;
        }


    }

    static class ChangeNamePipelineStep implements PipelineStep {
        public String name;
        @Override
        public void execute(Context context) {
            Functions.changeProductNameAdapter(context, name);

        }
        @Override
        public void introspect(StringBuilder sb) {
            sb.append("[Pipeline] Change product name -> ").append(name).append('\n');
        }

        public ChangeNamePipelineStep(String name) {
            this.name = name;
        }
    }

//    static class PrintManufacturersPipelineStep implements PipelineStep {
//        @Override
//        public void execute(Context context) {
//            Functions.printManufacturersAdapter(context);
//        }
//        @Override
//        public void introspect(StringBuilder sb) {
//            sb.append("[Pipeline] Print manufacturers").append('\n');
//        }
//
//    }
//
//    static class PrintProductNamesPipelineStep implements PipelineStep {
//        @Override
//        public void execute(Context context) {
//            Functions.printProductNameAdapter(context);
//        }
//        @Override
//        public void introspect(StringBuilder sb) {
//            sb.append("[Pipeline] Print product names").append('\n');
//        }
//    }

    // singletone
    static final class PrintManufacturersPipelineStep implements PipelineStep {
        public static final PrintManufacturersPipelineStep INSTANCE = new PrintManufacturersPipelineStep();
        private PrintManufacturersPipelineStep() {}

        @Override
        public void execute(Context context) {
            Functions.printManufacturersAdapter(context);
        }
        @Override
        public void introspect(StringBuilder sb) {
            sb.append("[Pipeline] Print manufacturers").append('\n');
        }
    }

    // singletone
    static final class PrintProductNamesPipelineStep implements PipelineStep {
        public static final PrintProductNamesPipelineStep INSTANCE = new PrintProductNamesPipelineStep();
        private PrintProductNamesPipelineStep() {}

        @Override
        public void execute(Context context) {
            Functions.printProductNameAdapter(context);
        }
        @Override
        public void introspect(StringBuilder sb) {
            sb.append("[Pipeline] Print product names").append('\n');
        }


    }
    public static Pipeline createPipeline() {
        Pipeline pipeline = new Pipeline();

        Manufacturer manufacturer1 = new Manufacturer("Intel");
        Manufacturer manufacturer2 = new Manufacturer("AMD");

        PipelineStep step1 = new ChangeManufacturerPipelineStep(manufacturer1);
        PipelineStep step2 = new ChangeNamePipelineStep("Processor");
        PipelineStep step3 = new ChangeManufacturerPipelineStep(manufacturer2);

        PipelineStep step4 = new PrintManufacturersPipelineStep();
        PipelineStep step5 = new PrintProductNamesPipelineStep();

        PipelineStep[] arr = {step1, step2, step3, step4, step5};

        for (PipelineStep p : arr) {
            pipeline.steps.add(p);
        }

        return pipeline;
    }


    public static void main(String[] args) {
        List<Manufacturer> previousManufacturers = new ArrayList<>();

        // creating context
        Product product = new Product();
        product.setName("Processor");
        Context context = new Context(previousManufacturers, product);

        Pipeline pipeline = createPipeline();
        pipeline.execute(context);


        pipeline.printSteps();
        System.out.println(pipeline.removeAll(ChangeManufacturerPipelineStep.class));
    }
}