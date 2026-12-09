package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c2h {
    public static final okb f = new okb((byte) 20);
    public final egi a;
    public final t5h b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public c2h(egi egiVar, t5h t5hVar, boolean z, boolean z2, boolean z3) {
        this.a = egiVar;
        this.b = t5hVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NonMeasureInputs(textFieldState=");
        sb.append(this.a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", singleLine=");
        ee6.t(sb, this.c, ", softWrap=", this.d, ", isKeyboardTypePhone=");
        return lra.r(sb, this.e, ")");
    }
}
