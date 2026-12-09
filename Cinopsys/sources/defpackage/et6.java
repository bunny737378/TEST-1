package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class et6 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ et6(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        x30 x30Var;
        String str;
        String str2;
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                float fY0 = ei7Var.y0(4.5f);
                ph4.C0(ei7Var, ht6.c, (ysf.b(ei7Var.q.i()) - fY0) / 2.0f, 0L, new gdg(fY0, 0.0f, 0, 0, null, 30), 108);
                return woiVar;
            case 1:
                String str3 = (String) obj;
                str3.getClass();
                return xcg.x1(1, str3);
            case 2:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                float fY1 = ph4Var.y0(1.5f);
                float f = fIntBitsToFloat / 2.0f;
                float f2 = (f - (fY1 / 2.0f)) / 1.12f;
                ew ewVarA = hw.a();
                while (i < 120) {
                    double d = (((double) i) * 6.283185307179586d) / 120.0d;
                    float fD = lra.D((float) Math.cos(8.0d * d), 0.12f, 1.0f, f2);
                    float fCos = (((float) Math.cos(d)) * fD) + f;
                    float fSin = (fD * ((float) Math.sin(d))) + f;
                    if (i == 0) {
                        ewVarA.j(fCos, fSin);
                    } else {
                        ewVarA.i(fCos, fSin);
                    }
                    i++;
                }
                ewVarA.f();
                ph4.d1(ph4Var, ewVarA, ht6.d, 0.0f, null, 60);
                ph4.d1(ph4Var, ewVarA, ht6.e, 0.0f, new gdg(fY1, 0.0f, 0, 1, null, 22), 52);
                ew ewVarA2 = hw.a();
                ewVarA2.j(0.339f * fIntBitsToFloat, 0.507f * fIntBitsToFloat);
                ewVarA2.i(0.451f * fIntBitsToFloat, 0.619f * fIntBitsToFloat);
                ewVarA2.i(0.661f * fIntBitsToFloat, 0.381f * fIntBitsToFloat);
                ph4.d1(ph4Var, ewVarA2, ht6.f, 0.0f, new gdg(fIntBitsToFloat * 0.09f, 0.0f, 1, 1, null, 18), 52);
                return woiVar;
            case 3:
            case 16:
            case 17:
            case 20:
                return woiVar;
            case 4:
                ((Float) obj).getClass();
                return woiVar;
            case 5:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 6:
                ((q0h) obj).f(null);
                return woiVar;
            case 7:
                String str4 = (String) obj;
                str4.getClass();
                return z07.c(str4);
            case 8:
                String str5 = (String) obj;
                str5.getClass();
                return z07.c(str5);
            case 9:
                ((kib) obj).getClass();
                return woiVar;
            case 10:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                long[] jArr = (long[]) obj2;
                Object obj3 = list.get(1);
                obj3.getClass();
                int iIntValue = ((Integer) obj3).intValue();
                Object obj4 = list.get(2);
                obj4.getClass();
                int iIntValue2 = ((Integer) obj4).intValue();
                Object obj5 = list.get(3);
                obj5.getClass();
                int iIntValue3 = ((Integer) obj5).intValue();
                Object obj6 = list.get(4);
                obj6.getClass();
                List list2 = (List) obj6;
                int length = jArr.length / 4;
                p3a p3aVar = new p3a(length);
                while (i < length) {
                    Object objN0 = ql2.N0(i, list2);
                    if (objN0 != null) {
                        x30.a.getClass();
                        x30Var = (x30) ((gt5) w30.b.u).j(objN0);
                    } else {
                        x30Var = null;
                    }
                    p3aVar.b(x30Var);
                    i++;
                }
                e3a e3aVar = new e3a(jArr.length);
                e3aVar.c(e3aVar.b, jArr);
                return new l47(p3aVar, e3aVar, iIntValue, iIntValue2, iIntValue3);
            case 11:
                ((l8e) obj).getClass();
                return woiVar;
            case 12:
                return Integer.valueOf((-((Integer) obj).intValue()) / 3);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 14:
                Map map = rj7.a;
                return Boolean.TRUE;
            case 15:
            case 19:
                ((Integer) obj).getClass();
                return null;
            case 18:
                List list3 = (List) obj;
                return new do7(((Number) list3.get(0)).intValue(), ((Number) list3.get(1)).intValue());
            case 21:
                List list4 = (List) obj;
                return new fp7((int[]) list4.get(0), (int[]) list4.get(1));
            case 22:
                return woiVar;
            case 23:
                return woiVar;
            case 24:
                return woiVar;
            case 25:
                zr7 zr7Var = (zr7) obj;
                zr7Var.getClass();
                if (zr7Var instanceof wr7) {
                    str = ((wr7) zr7Var).a;
                    str2 = "movie_";
                } else if (zr7Var instanceof yr7) {
                    str = ((yr7) zr7Var).a;
                    str2 = "show_";
                } else if (zr7Var instanceof xr7) {
                    str = ((xr7) zr7Var).a;
                    str2 = "own_";
                } else {
                    if (!(zr7Var instanceof vr7)) {
                        qp3.c();
                        return null;
                    }
                    str = ((vr7) zr7Var).a;
                    str2 = "liked_";
                }
                return bjb.p(str2, str);
            case 26:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                return ka4Var.a;
            case 27:
                gu7 gu7Var = (gu7) obj;
                gu7Var.getClass();
                return gu7Var.a + ":" + gu7Var.d;
            case 28:
                ((l8e) obj).getClass();
                return woiVar;
            default:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
        }
    }
}
