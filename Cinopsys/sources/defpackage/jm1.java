package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;

    public /* synthetic */ jm1(float f, float f2, zz zzVar) {
        this.q = (byte) 3;
        this.t = f;
        this.u = f2;
        this.v = zzVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z;
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        Object obj2 = this.v;
        float f = this.u;
        float f2 = this.t;
        switch (b) {
            case 0:
                xqe xqeVar = (xqe) obj2;
                wg4 wg4Var = (wg4) obj;
                wg4Var.a(f2, yqe.q);
                Set set = xqeVar.a;
                yqe yqeVar = yqe.u;
                if (set.contains(yqeVar) && ((z = xqeVar.d) || f > f2 / 2.0f)) {
                    wg4Var.a(f2 - (z ? Math.min(f2 / 2.0f, f) : f2 / 2.0f), yqeVar);
                }
                if (f != 0.0f) {
                    wg4Var.a(Math.max(0.0f, f2 - f), yqe.t);
                }
                break;
            case 1:
                hod hodVar = (hod) obj2;
                god godVar = (god) obj;
                godVar.getClass();
                int[] iArr = {-1, 1};
                while (i < 2) {
                    float f3 = iArr[i];
                    float f4 = (6.4f * f3) + 50.0f;
                    hodVar.r();
                    hodVar.n(f3 * f2, f4, 30.4f);
                    float f5 = 22.4f + f;
                    godVar.e(f4, f5);
                    float f6 = 30.3f + f;
                    godVar.h(f4 + 2.1f, 28.0f, f4 + 1.4f, f6);
                    godVar.h(f4, 31.3f + f, f4 - 1.4f, f6);
                    godVar.h(f4 - 2.1f, 28.0f, f4, f5);
                    godVar.m();
                    hodVar.m();
                    godVar.e(f4, 48.6f);
                    godVar.h(f4 + 2.3f, 41.5f, f4 + 1.5f, 38.8f);
                    godVar.h(f4, 37.8f, f4 - 1.5f, 38.8f);
                    godVar.h(f4 - 2.3f, 41.5f, f4, 48.6f);
                    godVar.m();
                    i++;
                }
                break;
            case 2:
                float[] fArr = (float[]) obj2;
                god godVar2 = (god) obj;
                godVar2.getClass();
                while (i < 2) {
                    float f7 = fArr[i];
                    float fT = zsk.t((19.2f * f2) - 9.6f, -9.0f, 9.0f);
                    float fSqrt = ((float) Math.sqrt(92.16f - (fT * fT))) * 0.86f;
                    float f8 = fT * 0.707f;
                    float f9 = f7 + f8;
                    float f10 = f8 + f;
                    float f11 = fSqrt * 0.707f;
                    godVar2.e(f9 - f11, f10 + f11);
                    godVar2.d(f9 + f11, f10 - f11);
                    i++;
                }
                break;
            default:
                zz zzVar = (zz) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue = (((Number) zzVar.getValue()).floatValue() * (f2 - 1.0f)) + 1.0f;
                xcdVar.o(fFloatValue);
                xcdVar.p(fFloatValue);
                xcdVar.D(((Number) zzVar.getValue()).floatValue() * xcdVar.K.b() * f);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ jm1(float f, xqe xqeVar, float f2) {
        this.q = (byte) 0;
        this.t = f;
        this.v = xqeVar;
        this.u = f2;
    }

    public /* synthetic */ jm1(Object obj, float f, float f2, byte b) {
        this.q = b;
        this.v = obj;
        this.t = f;
        this.u = f2;
    }
}
