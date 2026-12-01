import java.util.*;

class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> uniqueEmails = new HashSet<>();

        for (String email : emails) {
            StringBuilder normalized = new StringBuilder();

            for (int i = 0; i < email.length(); i++) {
                char c = email.charAt(i);

                if (c == '@') {
                    normalized.append(email.substring(i));
                    break;
                }

                if (c == '+') {
                    int atIndex = email.indexOf('@', i);
                    normalized.append(email.substring(atIndex));
                    break;
                }

                if (c != '.') {
                    normalized.append(c);
                }
            }

            uniqueEmails.add(normalized.toString());
        }

        return uniqueEmails.size();
    }
}
