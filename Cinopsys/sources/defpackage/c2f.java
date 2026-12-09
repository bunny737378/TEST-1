package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c2f implements u4b {
    public final f7e a;
    public final String b;

    public c2f(f7e f7eVar, String str) {
        this.a = f7eVar;
        this.b = str;
    }

    @Override // defpackage.u4b
    public final Object a(sa3 sa3Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i >= charSequence.length()) {
            return Integer.valueOf(i);
        }
        final char cCharAt = charSequence.charAt(i);
        f7e f7eVar = this.a;
        if (cCharAt == '-') {
            f7eVar.p(sa3Var, Boolean.TRUE);
            return Integer.valueOf(i + 1);
        }
        if (cCharAt != '+') {
            return new m4b(i, new et5() { // from class: b2f
                @Override // defpackage.et5
                public final Object b() {
                    return "Expected " + this.q.b + " but got " + cCharAt;
                }
            });
        }
        f7eVar.p(sa3Var, Boolean.FALSE);
        return Integer.valueOf(i + 1);
    }

    public final String toString() {
        return this.b;
    }
}
