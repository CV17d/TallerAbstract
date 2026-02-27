// Example of Abstract Factory pattern for an Insurance System (Life and Auto)

interface Validator {
    boolean isValid();
}

interface Calculator {
    double calculate();
}

interface InsuranceFactory {
    Validator createValidator();
    Calculator createCalculator();
}

class LifeInsuranceValidator implements Validator {

    private final int age;
    private final boolean hasPreExistingConditions;

    public LifeInsuranceValidator(int age, boolean hasPreExistingConditions) {
        this.age = age;
        this.hasPreExistingConditions = hasPreExistingConditions;
    }

    @Override
    public boolean isValid() {
        System.out.println("Validando seguro de VIDA en base a la salud...");
        if (age > 70) {
            System.out.println("Solicitud rechazada: edad mayor a 70 años.");
            return false;
        }
        if (hasPreExistingConditions) {
            System.out.println("Solicitud rechazada: existen condiciones preexistentes graves.");
            return false;
        }
        System.out.println("Solicitud aceptada: el estado de salud es adecuado.");
        return true;
    }
}

class LifeInsuranceCalculator implements Calculator {

    private final int age;
    private final double basePremium;

    public LifeInsuranceCalculator(int age, double basePremium) {
        this.age = age;
        this.basePremium = basePremium;
    }

    @Override
    public double calculate() {
        System.out.println("Calculando prima del seguro de VIDA en base a la edad...");
        double riskFactor;

        if (age < 30) {
            riskFactor = 1.1;
        } else if (age <= 50) {
            riskFactor = 1.5;
        } else {
            riskFactor = 2.0;
        }

        double premium = basePremium * riskFactor;
        System.out.println("La prima calculada para el seguro de VIDA es: " + premium);
        return premium;
    }
}

class LifeInsuranceFactory implements InsuranceFactory {

    private final int age;
    private final boolean hasPreExistingConditions;
    private final double basePremium;

    public LifeInsuranceFactory(int age, boolean hasPreExistingConditions, double basePremium) {
        this.age = age;
        this.hasPreExistingConditions = hasPreExistingConditions;
        this.basePremium = basePremium;
    }

    @Override
    public Validator createValidator() {
        return new LifeInsuranceValidator(age, hasPreExistingConditions);
    }

    @Override
    public Calculator createCalculator() {
        return new LifeInsuranceCalculator(age, basePremium);
    }
}

class AutoInsuranceValidator implements Validator {

    private final boolean hasAccidentHistory;
    private final int vehicleInspectionScore;

    public AutoInsuranceValidator(boolean hasAccidentHistory, int vehicleInspectionScore) {
        this.hasAccidentHistory = hasAccidentHistory;
        this.vehicleInspectionScore = vehicleInspectionScore;
    }

    @Override
    public boolean isValid() {
        System.out.println("Validando seguro de AUTO en base al peritaje...");
        if (hasAccidentHistory) {
            System.out.println("Solicitud rechazada: historial de accidentes reportado.");
            return false;
        }
        if (vehicleInspectionScore < 70) {
            System.out.println("Solicitud rechazada: el peritaje del vehículo es deficiente.");
            return false;
        }
        System.out.println("Solicitud aceptada: el vehículo cumple con el peritaje requerido.");
        return true;
    }
}

class AutoInsuranceCalculator implements Calculator {

    private final String vehicleModel;
    private final double basePremium;

    public AutoInsuranceCalculator(String vehicleModel, double basePremium) {
        this.vehicleModel = vehicleModel;
        this.basePremium = basePremium;
    }

    @Override
    public double calculate() {
        System.out.println("Calculando prima del seguro de AUTO en base al modelo del vehículo...");
        double modelFactor;

        if (vehicleModel.equalsIgnoreCase("SEDAN")) {
            modelFactor = 1.0;
        } else if (vehicleModel.equalsIgnoreCase("SUV")) {
            modelFactor = 1.3;
        } else if (vehicleModel.equalsIgnoreCase("SPORT")) {
            modelFactor = 1.8;
        } else {
            modelFactor = 1.2;
        }

        double premium = basePremium * modelFactor;
        System.out.println("La prima calculada para el seguro de AUTO es: " + premium);
        return premium;
    }
}

class AutoInsuranceFactory implements InsuranceFactory {

    private final boolean hasAccidentHistory;
    private final int vehicleInspectionScore;
    private final String vehicleModel;
    private final double basePremium;

    public AutoInsuranceFactory(boolean hasAccidentHistory,
                                int vehicleInspectionScore,
                                String vehicleModel,
                                double basePremium) {
        this.hasAccidentHistory = hasAccidentHistory;
        this.vehicleInspectionScore = vehicleInspectionScore;
        this.vehicleModel = vehicleModel;
        this.basePremium = basePremium;
    }

    @Override
    public Validator createValidator() {
        return new AutoInsuranceValidator(hasAccidentHistory, vehicleInspectionScore);
    }

    @Override
    public Calculator createCalculator() {
        return new AutoInsuranceCalculator(vehicleModel, basePremium);
    }
}

class InsuranceProcessor {

    private final InsuranceFactory insuranceFactory;

    public InsuranceProcessor(InsuranceFactory insuranceFactory) {
        this.insuranceFactory = insuranceFactory;
    }

    public void processInsurance() {
        System.out.println("--------------------------------------------------");
        System.out.println("Iniciando procesamiento de solicitud de seguro...");
        Validator validator = insuranceFactory.createValidator();

        if (!validator.isValid()) {
            System.out.println("No se puede continuar con el cálculo de la prima porque la solicitud fue rechazada.");
            System.out.println("--------------------------------------------------");
            return;
        }

        Calculator calculator = insuranceFactory.createCalculator();
        double premium = calculator.calculate();
        System.out.println("Proceso finalizado. La prima final del seguro es: " + premium);
        System.out.println("--------------------------------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("=== DEMO DEL PATRÓN ABSTRACT FACTORY: SISTEMA DE SEGUROS ===");

        System.out.println("\nEjemplo 1: Procesando seguro de VIDA...");
        InsuranceFactory lifeFactory = new LifeInsuranceFactory(
                35,
                false,
                1000.0
        );
        InsuranceProcessor lifeProcessor = new InsuranceProcessor(lifeFactory);
        lifeProcessor.processInsurance();

        System.out.println("\nEjemplo 2: Procesando seguro de AUTO...");
        InsuranceFactory autoFactory = new AutoInsuranceFactory(
                false,
                85,
                "SUV",
                800.0
        );
        InsuranceProcessor autoProcessor = new InsuranceProcessor(autoFactory);
        autoProcessor.processInsurance();
    }
}

