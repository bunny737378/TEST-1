package defpackage;

import com.google.api.client.googleapis.GoogleUtils;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class x1 {
    public static final String b = new x1().toString();
    public final String a;

    public x1() {
        String property = System.getProperty("java.version");
        String str = null;
        if (property != null) {
            String strA = a(property, null);
            if (strA != null) {
                str = strA;
            } else {
                Matcher matcher = Pattern.compile("^(\\d+)[^\\d]?").matcher(property);
                if (matcher.find()) {
                    str = matcher.group(1) + ".0.0";
                }
            }
        }
        String property2 = System.getProperty("os.name");
        String property3 = System.getProperty("os.version");
        String str2 = GoogleUtils.a;
        StringBuilder sb = new StringBuilder("gl-java/");
        sb.append(a(str, str));
        sb.append(" gdcl/");
        sb.append(a(str2, str2));
        if (property2 != null && property3 != null) {
            sb.append(" ");
            sb.append(property2.toLowerCase().replaceAll("[^\\w\\d\\-]", "-"));
            sb.append("/");
            sb.append(a(property3, property3));
        }
        this.a = sb.toString();
    }

    public static String a(String str, String str2) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+\\.\\d+\\.\\d+).*").matcher(str);
        return matcher.find() ? matcher.group(1) : str2;
    }

    public final String toString() {
        String property = System.getProperty("org.graalvm.nativeimage.imagecode");
        String str = this.a;
        if (property != null && property.equals("runtime")) {
            String[] strArrSplit = str.split(" ");
            if (strArrSplit.length > 0 && strArrSplit[0].startsWith("gl-java")) {
                strArrSplit[0] = tb2.q(new StringBuilder(), strArrSplit[0], "-graalvm");
                v1 v1Var = new v1(" ", false);
                Iterator it = Arrays.asList(strArrSplit).iterator();
                StringBuilder sb = new StringBuilder();
                try {
                    if (it.hasNext()) {
                        Object next = it.next();
                        Objects.requireNonNull(next);
                        sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                        while (it.hasNext()) {
                            sb.append((CharSequence) v1Var.q);
                            Object next2 = it.next();
                            Objects.requireNonNull(next2);
                            sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                        }
                    }
                    return sb.toString();
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            }
        }
        return str;
    }
}
