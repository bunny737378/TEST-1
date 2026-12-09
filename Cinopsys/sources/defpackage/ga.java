package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ga implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ ga(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                ac3 ac3Var = pa.a;
                float fS = c2i.s(fFloatValue);
                if (Math.abs(fS) > 90.0f) {
                    fS -= Math.signum(fS) * 180.0f;
                }
                return new b35(ul8.R(fS), Math.abs(c2i.s(fFloatValue)) > 90.0f);
            case 1:
                et5Var.b();
                return Boolean.TRUE;
            case 2:
                et5Var.b();
                return Boolean.TRUE;
            case 3:
                return Float.valueOf((float) Math.sin(((double) dg.n(((Number) et5Var.b()).floatValue(), 0.24f, 0.06f)) * 3.141592653589793d));
            case 4:
                return Float.valueOf(dg.l(((Number) et5Var.b()).floatValue()));
            case 5:
                return Float.valueOf((1.0f - dg.n(((Number) et5Var.b()).floatValue(), 0.7f, 0.04f)) * dg.n(((Number) et5Var.b()).floatValue(), 0.17f, 0.04f));
            case 6:
                et5Var.b();
                return Boolean.TRUE;
            case 7:
                et5Var.b();
                return Boolean.TRUE;
            case 8:
                return Boolean.valueOf(((Number) et5Var.b()).floatValue() >= 1.0f);
            case 9:
                return Float.valueOf(((Number) et5Var.b()).floatValue());
            case 10:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 11:
                et5Var.b();
                return woiVar;
            case 12:
                et5Var.b();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 14:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 15:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 16:
                try {
                    return (ey3) et5Var.b();
                } catch (IllegalStateException e) {
                    Log.e("[Purchases] - ERROR", "Error creating signature verifier: " + e.getMessage() + ". Disabling signature verification.");
                    return null;
                }
            case 17:
                et5Var.b();
                return Boolean.TRUE;
            case 18:
                et5Var.b();
                return Boolean.TRUE;
            case 19:
                et5Var.b();
                return Boolean.TRUE;
            case 20:
                et5Var.b();
                return woiVar;
            case 21:
                et5Var.b();
                return Boolean.TRUE;
            case 22:
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 23:
                et5Var.b();
                return woiVar;
            case 24:
                et5Var.b();
                return woiVar;
            case 25:
                et5Var.b();
                return woiVar;
            case 26:
                et5Var.b();
                return woiVar;
            case 27:
                et5Var.b();
                return woiVar;
            case 28:
                et5Var.b();
                return woiVar;
            default:
                et5Var.b();
                return Boolean.TRUE;
        }
    }
}
