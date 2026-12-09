package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xib implements u4b {
    public final String a;

    public xib(String str) {
        str.getClass();
        this.a = str;
        if (str.length() <= 0) {
            ds.i("Empty string is not allowed");
            throw null;
        }
        if (qsh.t(str.charAt(0))) {
            ds.g(lra.p("String '", str, "' starts with a digit"));
            throw null;
        }
        if (qsh.t(str.charAt(str.length() - 1))) {
            ds.g(lra.p("String '", str, "' ends with a digit"));
            throw null;
        }
    }

    @Override // defpackage.u4b
    public final Object a(sa3 sa3Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        String str = this.a;
        if (str.length() + i > charSequence.length()) {
            return new m4b(i, new ok5(this, (byte) 20));
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (charSequence.charAt(i + i2) != str.charAt(i2)) {
                return new m4b(i, new jm6(this, charSequence, i, i2));
            }
        }
        return Integer.valueOf(str.length() + i);
    }

    public final String toString() {
        return tb2.p(new StringBuilder("'"), this.a, '\'');
    }
}
