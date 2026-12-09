package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vsa implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ d5g u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ float z;

    public /* synthetic */ vsa(float f, ngi ngiVar, ngi ngiVar2, j52 j52Var, d5g d5gVar, d5g d5gVar2, zz zzVar) {
        this.q = (byte) 2;
        this.z = f;
        this.t = ngiVar;
        this.u = ngiVar2;
        this.v = j52Var;
        this.w = d5gVar;
        this.x = d5gVar2;
        this.y = zzVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float f;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        d5g d5gVar = this.u;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj5;
                cyb cybVar = (cyb) obj;
                cybVar.getClass();
                ((e4a) d5gVar).setValue(cybVar);
                e4aVar.setValue(Boolean.TRUE);
                i53.A((hc3) obj6, null, null, new eta(cybVar, (List) obj4, (List) obj3, (do7) obj2, this.z, e4aVar, null, (byte) 0), 3);
                break;
            case 1:
                e4a e4aVar2 = (e4a) obj5;
                cyb cybVar2 = (cyb) obj;
                cybVar2.getClass();
                ((e4a) d5gVar).setValue(cybVar2);
                e4aVar2.setValue(Boolean.TRUE);
                i53.A((hc3) obj6, null, null, new eta(cybVar2, (List) obj4, (List) obj3, (do7) obj2, this.z, e4aVar2, null, (byte) 1), 3);
                break;
            default:
                ngi ngiVar = (ngi) obj6;
                ngi ngiVar2 = (ngi) d5gVar;
                j52 j52Var = (j52) obj5;
                zz zzVar = (zz) obj2;
                ph4 ph4Var = (ph4) obj;
                long j = ((wl2) ((d5g) obj4).getValue()).a;
                long j2 = ((wl2) ((d5g) obj3).getValue()).a;
                float fY0 = ph4Var.y0(2.0f);
                float f2 = this.z;
                gdg gdgVar = new gdg(f2, 0.0f, 0, 0, null, 30);
                float f3 = f2 / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                boolean zA = ili.a(j, j2);
                zb5 zb5Var = zb5.a;
                if (zA) {
                    f = 0.0f;
                    ph4.H(ph4Var, j, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY0)) & 4294967295L), zb5Var, 0.0f, 226);
                } else {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
                    float f4 = fIntBitsToFloat - (f2 * 2.0f);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                    float fMax = Math.max(0.0f, fY0 - f2);
                    f = 0.0f;
                    ph4.H(ph4Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), zb5Var, 0.0f, 224);
                    float f5 = fIntBitsToFloat - f2;
                    float f6 = fY0 - f3;
                    ph4.H(ph4Var, j2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), gdgVar, 0.0f, 224);
                }
                long j3 = ((wl2) zzVar.getValue()).a;
                float fFloatValue = ((Number) ngiVar.B.getValue()).floatValue();
                float fFloatValue2 = ((Number) ngiVar2.B.getValue()).floatValue();
                gdg gdgVar2 = new gdg(f2, 0.0f, 2, 0, null, 26);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                float fW = tl8.w(0.4f, 0.5f, fFloatValue2);
                float fW2 = tl8.w(0.7f, 0.5f, fFloatValue2);
                float fW3 = tl8.w(0.5f, 0.5f, fFloatValue2);
                float fW4 = tl8.w(0.3f, 0.5f, fFloatValue2);
                ew ewVar = j52Var.a;
                ew ewVar2 = j52Var.c;
                ewVar.m();
                ew ewVar3 = j52Var.a;
                ewVar3.j(0.2f * fIntBitsToFloat2, fW3 * fIntBitsToFloat2);
                ewVar3.i(fW * fIntBitsToFloat2, fW2 * fIntBitsToFloat2);
                ewVar3.i(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fW4);
                gw gwVar = j52Var.b;
                gwVar.c(ewVar3);
                ewVar2.m();
                gwVar.b(f, gwVar.a.getLength() * fFloatValue, ewVar2);
                ph4.d1(ph4Var, ewVar2, j3, 0.0f, gdgVar2, 52);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vsa(hc3 hc3Var, e4a e4aVar, e4a e4aVar2, List list, List list2, do7 do7Var, float f, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = e4aVar;
        this.v = e4aVar2;
        this.w = list;
        this.x = list2;
        this.y = do7Var;
        this.z = f;
    }
}
