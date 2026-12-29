package sandbox;

public final class SyntheticVerification {
    public static void main(String[] args) throws Exception {
        String label = ReleaseLabel.read();
        if (!label.matches("sandbox-[a-z0-9-]+")) {
            throw new AssertionError("Invalid synthetic release label: " + label);
        }
        String version = System.getProperty("sandbox.version", "");
        if (!version.matches("[0-9]+\\.[0-9]+\\.[0-9]+")) {
            throw new AssertionError("Invalid version.properties: " + version);
        }
        System.out.println("Verified packaged release label " + label + " at version " + version);
    }
}
