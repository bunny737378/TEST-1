package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tz5 {
    public static final tz5 i;
    public static final tz5 j;
    public final float a;
    public final float b;
    public final float c;
    public final qra d;
    public final qra e;
    public final float f;
    public final float g;
    public final u1d h;

    static {
        nra nraVar = new nra(64.0f, Float.valueOf(0.65f));
        Float fValueOf = Float.valueOf(1.0f);
        r2 r2VarA = pra.a(nraVar, new nra(176.0f, fValueOf), new nra(220.0f, fValueOf));
        r2 r2VarA2 = pra.a(new nra(64.0f, new cf4(20.0f)), new nra(176.0f, new cf4(24.0f)), new nra(220.0f, new cf4(25.0f)));
        i = new tz5(0.0f, 0.15f, 48.0f, new pra(r2VarA), new pra(r2VarA2), 0.0f, new t1d(20.0f), 33);
        j = new tz5(0.85f, 0.35f, 56.0f, new ora(fValueOf), new ora(new cf4(1.25f)), 0.76f, new t1d(28.0f), 96);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r5 <= 1.0f) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tz5(float r5, float r6, float r7, defpackage.qra r8, defpackage.qra r9, float r10, float r11, defpackage.u1d r12) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz5.<init>(float, float, float, qra, qra, float, float, u1d):void");
    }

    public static tz5 a(tz5 tz5Var, ora oraVar, ora oraVar2, int i2) {
        float f = tz5Var.a;
        float f2 = (i2 & 2) != 0 ? tz5Var.b : 0.3f;
        float f3 = tz5Var.c;
        qra qraVar = oraVar;
        if ((i2 & 8) != 0) {
            qraVar = tz5Var.d;
        }
        qra qraVar2 = qraVar;
        qra qraVar3 = oraVar2;
        if ((i2 & 16) != 0) {
            qraVar3 = tz5Var.e;
        }
        qra qraVar4 = qraVar3;
        tz5Var.getClass();
        float f4 = tz5Var.f;
        float f5 = tz5Var.g;
        u1d u1dVar = tz5Var.h;
        tz5Var.getClass();
        qraVar2.getClass();
        qraVar4.getClass();
        u1dVar.getClass();
        return new tz5(f, f2, f3, qraVar2, qraVar4, f4, f5, u1dVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz5)) {
            return false;
        }
        tz5 tz5Var = (tz5) obj;
        return Float.compare(this.a, tz5Var.a) == 0 && Float.compare(this.b, tz5Var.b) == 0 && cf4.c(this.c, tz5Var.c) && e77.i(this.d, tz5Var.d) && e77.i(this.e, tz5Var.e) && Float.compare(this.f, tz5Var.f) == 0 && Float.compare(this.g, tz5Var.g) == 0 && e77.i(this.h, tz5Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + fk2.b(this.g, fk2.b(this.f, (this.e.hashCode() + ((this.d.hashCode() + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31)) * 31)) * 961, 31), 31);
    }

    public final String toString() {
        String strD = cf4.d(this.c);
        StringBuilder sbT = cg5.t("GlassOptics(refractionStrength=", this.a, ", refractionHeightFraction=", this.b, ", refractionDisplacement=");
        sbT.append(strD);
        sbT.append(", depth=");
        sbT.append(this.d);
        sbT.append(", blurRadius=");
        sbT.append(this.e);
        sbT.append(", progressive=null, refractionFoldStrength=");
        sbT.append(this.f);
        sbT.append(", refractionDetailIntensity=");
        sbT.append(this.g);
        sbT.append(", refractionProfile=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }

    public tz5(float f, float f2, float f3, qra qraVar, qra qraVar2, float f4, t1d t1dVar, int i2) {
        this((i2 & 1) != 0 ? 0.7f : f, f2, f3, qraVar, qraVar2, 0.0f, f4, t1dVar);
    }
}
