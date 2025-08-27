public class VersionComparator {

    public int compareVersion(String version1, String version2) {
        String[] parts1 = version1.split("\\.");
        String[] parts2 = version2.split("\\.");

        int len1 = parts1.length;
        int len2 = parts2.length;
        int maxLength = Math.max(len1, len2);

        for (int i = 0; i < maxLength; i++) {
            int num1 = 0;
            int num2 = 0;

            // Get value from version1 if available
            if (i < len1) {
                num1 = Integer.parseInt(parts1[i]);
            }

            // Get value from version2 if available
            if (i < len2) {
                num2 = Integer.parseInt(parts2[i]);
            }

            if (num1 < num2) {
                return -1;
            } else if (num1 > num2) {
                return 1;
            }
        }

        return 0; // All parts are equal
    }

    public static void main(String[] args) {
        VersionComparator vc = new VersionComparator();

        System.out.println(vc.compareVersion("1.0.1", "1"));      // 1
        System.out.println(vc.compareVersion("1.01", "1.001"));   // 0
        System.out.println(vc.compareVersion("1.0", "1.0.0"));    // 0
        System.out.println(vc.compareVersion("1.2", "1.10"));     // -1
        System.out.println(vc.compareVersion("2.0", "1.9.9"));    // 1
    }
}
