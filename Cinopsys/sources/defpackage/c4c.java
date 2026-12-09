package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c4c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ c4c(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0185 A[PHI: r5
      0x0185: PHI (r5v3 float) = (r5v1 float), (r5v4 float) binds: [B:48:0x0183, B:42:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.et5
    public final Object b() {
        float f;
        byte b = this.q;
        woi woiVar = woi.a;
        float f2 = 1.0f;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                et5Var.b();
                return woiVar;
            case 1:
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                f = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
                if (f <= 1.0f) {
                    f2 = f;
                }
                return Float.valueOf(f2);
            case 2:
                float fFloatValue2 = ((Number) et5Var.b()).floatValue();
                f = fFloatValue2 >= 0.0f ? fFloatValue2 : 0.0f;
                if (f <= 1.0f) {
                    f2 = f;
                }
                return Float.valueOf(f2);
            case 3:
                et5Var.b();
                return woiVar;
            case 4:
                et5Var.b();
                return woiVar;
            case 5:
                et5Var.b();
                return Boolean.TRUE;
            case 6:
                et5Var.b();
                return woiVar;
            case 7:
                return Float.valueOf((1.0f - nl4.e.b(jlg.n(((Number) et5Var.b()).floatValue(), 0.78f, 0.07f))) * nl4.d.b(jlg.n(((Number) et5Var.b()).floatValue(), 0.08f, 0.08f)));
            case 8:
                return Float.valueOf(zsk.t((1.0f - ((Number) et5Var.b()).floatValue()) / 0.13999999f, 0.0f, 1.0f));
            case 9:
                return Float.valueOf(jlg.n(((Number) et5Var.b()).floatValue(), 0.56f, 0.03f));
            case 10:
                return Float.valueOf((1.0f - jlg.n(((Number) et5Var.b()).floatValue(), 0.38f, 0.04f)) * jlg.n(((Number) et5Var.b()).floatValue(), 0.0f, 0.03f));
            case 11:
                return Float.valueOf((1.0f - jlg.n(((Number) et5Var.b()).floatValue(), 0.38f, 0.04f)) * jlg.n(((Number) et5Var.b()).floatValue(), 0.0f, 0.03f));
            case 12:
                return Float.valueOf((1.0f - jlg.n(((Number) et5Var.b()).floatValue(), 0.62f, 0.04f)) * jlg.n(((Number) et5Var.b()).floatValue(), 0.4f, 0.05f));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Float.valueOf(zsk.t((1.0f - ((Number) et5Var.b()).floatValue()) / 0.16000003f, 0.0f, 1.0f));
            case 14:
                return Float.valueOf(jlg.n(((Number) et5Var.b()).floatValue(), 0.0f, 0.03f));
            case 15:
                return Float.valueOf((float) Math.sin(((double) jlg.n(((Number) et5Var.b()).floatValue(), 0.6f, 0.08f)) * 3.141592653589793d));
            case 16:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 17:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            default:
                et5Var.b();
                return woiVar;
        }
    }
}
