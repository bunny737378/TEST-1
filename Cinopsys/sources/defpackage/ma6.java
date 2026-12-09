package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ma6 {
    public static final dh0 a = qt.L("()<>@,;:\\\"/[]?={} \t\n\r");

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[LOOP:2: B:25:0x0052->B:29:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0060 A[SYNTHETIC] */
    public static final boolean a(String str) {
        int length;
        int i;
        if (str.length() != 0) {
            if (str.length() < 2) {
                length = str.length();
                for (i = 0; i < length; i++) {
                    if (!a.a(str.charAt(i))) {
                    }
                }
                break;
            }
            if (str.length() == 0) {
                vbd.m("Char sequence is empty.");
                return false;
            }
            if (str.charAt(0) != '\"' || xcg.Y0(str) != '\"') {
                length = str.length();
                while (i < length) {
                    if (!a.a(str.charAt(i))) {
                    }
                }
                break;
                break;
            }
            int i2 = 1;
            do {
                int iT0 = xcg.T0(str, '\"', i2, 4);
                if (iT0 == str.length() - 1) {
                    break;
                }
                int i3 = 0;
                for (int i4 = iT0 - 1; str.charAt(i4) == '\\'; i4--) {
                    i3++;
                }
                if (i3 % 2 == 0) {
                    length = str.length();
                    while (i < length) {
                        if (!a.a(str.charAt(i))) {
                        }
                    }
                    break;
                    break;
                }
                i2 = iT0 + 1;
            } while (i2 < str.length());
            return false;
        }
        return true;
    }

    public static final String b(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                sb.append("\\\\");
            }
        }
        sb.append("\"");
        return sb.toString();
    }
}
