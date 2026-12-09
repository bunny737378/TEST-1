package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h97 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ h97(Object obj, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws JSONException {
        double dU;
        byte b = this.q;
        boolean z = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                JSONObject jSONObject = (JSONObject) obj2;
                String str = (String) obj;
                if (!z) {
                    return new k3b(str, jSONObject.get(str));
                }
                Object objG = jSONObject.get(str);
                if (objG instanceof JSONObject) {
                    objG = v7h.q0((JSONObject) objG, true);
                } else if (objG instanceof JSONArray) {
                    objG = dq4.G((JSONArray) objG);
                }
                return new k3b(str, objG);
            case 1:
                t8g t8gVar = (t8g) obj2;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                long jQ0 = ph4Var.Q0();
                float fB = ysf.b(ph4Var.i());
                t8gVar.getClass();
                float f = fB / 2.0f;
                if (z) {
                    long j = t8gVar.h;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jQ0 >> 32)) - f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jQ0 & 4294967295L)) - f)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
                    float f2 = fB * 0.25f;
                    ph4.H(ph4Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), null, 0.0f, 240);
                } else {
                    ph4.X0(ph4Var, t8gVar.g, f, jQ0, 0.0f, null, 0, 120);
                }
                return woi.a;
            case 2:
                k03 k03Var = (k03) obj2;
                k03Var.f(z);
                return new lpb((xs7) obj, k03Var);
            case 3:
                omb ombVar = (omb) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                if (z) {
                    fFloatValue = ((int) (((vjg) ombVar).Q >> 32)) - fFloatValue;
                }
                return Float.valueOf(fFloatValue);
            default:
                float fFloatValue2 = ((Float) obj).floatValue();
                float fFloatValue3 = ((Number) ((ok5) obj2).b()).floatValue();
                zk4 zk4Var = ktc.a;
                if (z) {
                    dU = ((double) (zsk.u((int) (fFloatValue2 / (fFloatValue3 / 2.0f)), 0, 19) + 1)) / 2.0d;
                    if (dU < 1.0d) {
                        dU = 1.0d;
                    }
                } else {
                    dU = zsk.u((int) (fFloatValue2 / fFloatValue3), 0, 9) + 1;
                }
                return Double.valueOf(dU);
        }
    }

    public /* synthetic */ h97(boolean z, Object obj, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
    }
}
