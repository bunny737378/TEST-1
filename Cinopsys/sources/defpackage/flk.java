package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum flk {
    /* JADX INFO: Fake field, exist only in values array */
    STRING('s', 1, "-#", true),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN('b', 2, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR('c', 3, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    DECIMAL('d', 4, "-0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    OCTAL('o', 4, "-#0(", false),
    HEX('x', 4, "-#0(", true),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT('f', 5, "-#0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT('e', 5, "-#0+ (", true),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL('g', 5, "-0+ ,(", true),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT_HEX('a', 5, "-#0+ ", true);

    public static final flk[] x = new flk[26];
    public final char q;
    public final int t;
    public final int u;
    public final String v;

    static {
        for (flk flkVar : values()) {
            x[(flkVar.q | ' ') - 97] = flkVar;
        }
    }

    flk(char c, int i, String str, boolean z) {
        this.q = c;
        this.t = i;
        glk glkVar = glk.e;
        int i2 = true != z ? 0 : 128;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iCharAt = ((int) ((glk.d >>> ((str.charAt(i3) - ' ') * 3)) & 7)) - 1;
            if (iCharAt < 0) {
                ds.i("invalid flags: ".concat(str));
                throw null;
            }
            i2 |= 1 << iCharAt;
        }
        this.u = i2;
        StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 1);
        sb.append('%');
        sb.append(c);
        this.v = sb.toString();
    }

    public static flk a(char c) {
        flk flkVar = x[(c | ' ') - 97];
        if ((c & ' ') != 0) {
            return flkVar;
        }
        if (flkVar == null || (flkVar.u & 128) == 0) {
            return null;
        }
        return flkVar;
    }

    public final char b() {
        return this.q;
    }

    public final int c() {
        return this.t;
    }

    public final String d() {
        return this.v;
    }
}
