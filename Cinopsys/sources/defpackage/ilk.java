package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ilk {
    public static final Locale a = Locale.ROOT;

    public static String a(Object obj) {
        String simpleName;
        if (obj == null) {
            return "null";
        }
        try {
            if (!obj.getClass().isArray()) {
                String string = obj.toString();
                return string != null ? string : e("toString() returned null", obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            return obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
        } catch (RuntimeException e) {
            try {
                simpleName = e.toString();
            } catch (RuntimeException e2) {
                simpleName = e2.getClass().getSimpleName();
            }
            return e(simpleName, obj);
        }
    }

    public static void b(Formattable formattable, StringBuilder sb, glk glkVar) {
        String simpleName;
        int i = glkVar.a;
        int i2 = i & 162;
        if (i2 != 0) {
            i2 = ((i & 32) != 0 ? 1 : 0) | ((i & 128) != 0 ? 2 : 0) | ((i & 2) != 0 ? 4 : 0);
        }
        int length = sb.length();
        Formatter formatter = new Formatter(sb, a);
        try {
            formattable.formatTo(formatter, i2, glkVar.b, glkVar.c);
        } catch (RuntimeException e) {
            sb.setLength(length);
            try {
                Appendable appendableOut = formatter.out();
                try {
                    simpleName = e.toString();
                } catch (RuntimeException e2) {
                    simpleName = e2.getClass().getSimpleName();
                }
                appendableOut.append(e(simpleName, formattable));
            } catch (IOException unused) {
            }
        }
    }

    public static void c(StringBuilder sb, Number number, glk glkVar) {
        boolean zF = glkVar.f();
        long jLongValue = number.longValue();
        if (number instanceof Long) {
            d(sb, jLongValue, zF);
            return;
        }
        if (number instanceof Integer) {
            d(sb, jLongValue & 4294967295L, zF);
            return;
        }
        if (number instanceof Byte) {
            d(sb, jLongValue & 255, zF);
            return;
        }
        if (number instanceof Short) {
            d(sb, jLongValue & 65535, zF);
            return;
        }
        if (!(number instanceof BigInteger)) {
            ds.r("unsupported number type: ".concat(String.valueOf(number.getClass())));
            return;
        }
        String string = ((BigInteger) number).toString(16);
        if (zF) {
            string = string.toUpperCase(a);
        }
        sb.append(string);
    }

    public static void d(StringBuilder sb, long j, boolean z) {
        if (j == 0) {
            sb.append('0');
            return;
        }
        String str = true != z ? "0123456789abcdef" : "0123456789ABCDEF";
        for (int iNumberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j)) & (-4); iNumberOfLeadingZeros >= 0; iNumberOfLeadingZeros -= 4) {
            sb.append(str.charAt((int) ((j >>> iNumberOfLeadingZeros) & 15)));
        }
    }

    public static String e(String str, Object obj) {
        String name = obj.getClass().getName();
        int iIdentityHashCode = System.identityHashCode(obj);
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 2 + String.valueOf(iIdentityHashCode).length() + 2 + String.valueOf(str).length() + 1);
        sb.append('{');
        sb.append(name);
        sb.append('@');
        sb.append(iIdentityHashCode);
        sb.append(": ");
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
