package defpackage;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rid implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Object w;

    public /* synthetic */ rid(byte b, long j, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = j;
        this.w = obj3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        byte b = this.q;
        long j = this.v;
        woi woiVar = woi.a;
        Object obj2 = this.w;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                Shader shader = (Shader) obj2;
                yid yidVar = (yid) obj;
                yidVar.getClass();
                wid.d(yidVar, (hy5) obj4, ((t7e) obj3).e, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                if (shader != null) {
                    yidVar.b("mask", shader);
                }
                return woiVar;
            case 1:
                Shader shader2 = (Shader) obj2;
                yid yidVar2 = (yid) obj;
                yidVar2.getClass();
                wid.d(yidVar2, (hy5) obj4, ((t7e) obj3).f, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                if (shader2 != null) {
                    yidVar2.b("mask", shader2);
                }
                return woiVar;
            default:
                long j2 = this.v;
                ew ewVar = (ew) obj2;
                ph4 ph4Var = (ph4) obj;
                float fB = ((lg5) obj4).b();
                float fMax = (Math.max(Math.min(1.0f, fB) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                float fT = zsk.t(Math.abs(fB) - 1.0f, 0.0f, 2.0f);
                float fPow = (((0.4f * fMax) - 0.25f) + (fT - (((float) Math.pow(fT, 2.0d)) / 4.0f))) * 0.5f;
                float f = fPow * 360.0f;
                float f2 = ((0.8f * fMax) + fPow) * 360.0f;
                ef0 ef0Var = new ef0(fPow, f, f2, Math.min(1.0f, fMax));
                float fFloatValue = ((Number) ((zz) obj3).getValue()).floatValue();
                long jQ0 = ph4Var.Q0();
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).z(fPow, jQ0);
                    b1d b1dVarF = qgl.f((ph4Var.y0(2.5f) / 2.0f) + ph4Var.y0(5.5f), qt.w(ph4Var.i()));
                    try {
                        ph4.V(ph4Var, j2, f, f2 - f, b1dVarF.g(), b1dVarF.f(), fFloatValue, new gdg(ph4Var.y0(2.5f), 0.0f, 0, 0, null, 26), 768);
                        jO = jO;
                        leg.c0(ph4Var, ewVar, b1dVarF, j2, fFloatValue, ef0Var);
                        lra.v(ai2VarE0, jO);
                        return woiVar;
                    } catch (Throwable th) {
                        th = th;
                        jO = jO;
                        lra.v(ai2VarE0, jO);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
        }
    }
}
