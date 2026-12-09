package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i4c implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ i4c(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long j;
        byte b = this.q;
        float f = 0.4f;
        long j2 = 4294967295L;
        woi woiVar = woi.a;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                l8e l8eVar = (l8e) obj;
                Object objB = et5Var.b();
                Float f2 = (Float) (Float.isNaN(((Number) objB).floatValue()) ? null : objB);
                j8e.q(l8eVar, new a3c(f2 != null ? f2.floatValue() : 0.0f, new ti2(0.0f, 1.0f), 0));
                return woiVar;
            case 1:
                l8e l8eVar2 = (l8e) obj;
                Object objB2 = et5Var.b();
                Float f3 = (Float) (Float.isNaN(((Number) objB2).floatValue()) ? null : objB2);
                j8e.q(l8eVar2, new a3c(f3 != null ? f3.floatValue() : 0.0f, new ti2(0.0f, 1.0f), 0));
                return woiVar;
            case 2:
                et5Var.b();
                return woiVar;
            case 3:
                ((ud7) obj).getClass();
                et5Var.b();
                return woiVar;
            case 4:
                ((ud7) obj).getClass();
                et5Var.b();
                return woiVar;
            case 5:
                ((ud7) obj).getClass();
                et5Var.b();
                return woiVar;
            case 6:
                ((ud7) obj).getClass();
                et5Var.b();
                return woiVar;
            case 7:
                ((Boolean) obj).booleanValue();
                et5Var.b();
                return woiVar;
            case 8:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 9:
                ((xcd) obj).f(((Boolean) et5Var.b()).booleanValue());
                return woiVar;
            case 10:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                float fE = (bbg.e(((Number) et5Var.b()).floatValue()) * 0.25f) + 1.0f;
                xcdVar2.o(fE);
                xcdVar2.p(fE);
                return woiVar;
            case 11:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fE2 = bbg.e(((Number) et5Var.b()).floatValue());
                if (fE2 > 0.0f) {
                    float f4 = fE2 * 0.55f;
                    float f5 = (fE2 * 0.5f) + 0.55f;
                    ph4.C0(ph4Var, new xpc(bn1.O(new wl2(wl2.c(f4, bbg.b)), new wl2(0L)), null, ph4Var.Q0(), ysf.b(ph4Var.i()) * f5), ysf.b(ph4Var.i()) * f5, 0L, null, 124);
                }
                return woiVar;
            case 12:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                oy1 oy1Var = ei7Var.q;
                ei7Var.a();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                    for (nn4 nn4Var : bbg.c) {
                        float f6 = nn4Var.c;
                        float fT = zsk.t((fFloatValue - f6) / (1.0f - f6), 0.0f, 1.0f);
                        if (fT <= 0.0f || fT >= 1.0f) {
                            j = j2;
                        } else {
                            float f7 = 1.0f - fT;
                            float f8 = f7 * f7;
                            j = j2;
                            ph4.X0(ei7Var, wl2.c(f8, -64609193033728L), cg5.a(fT, f, 1.0f, ei7Var.y0(nn4Var.d + 0.0f)), (((long) Float.floatToRawIntBits((((fT * 0.3f) + 1.0f) * ei7Var.y0(nn4Var.a + 0.0f)) + Float.intBitsToFloat((int) (oy1Var.Q0() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (oy1Var.i() & j2)) * 0.35f) - (ei7Var.y0(nn4Var.b + 0.0f) * (1.0f - f8)))) & j), 0.0f, null, 0, 120);
                        }
                        j2 = j;
                        f = 0.4f;
                    }
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                float fE3 = (bbg.e(((Number) et5Var.b()).floatValue()) * 0.4f) + 1.0f;
                xcdVar3.o(fE3);
                xcdVar3.p(fE3);
                return woiVar;
            case 14:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 15:
                xcd xcdVar5 = (xcd) obj;
                xcdVar5.getClass();
                float fFloatValue2 = ((Number) et5Var.b()).floatValue();
                xcdVar5.c(zsk.t(fFloatValue2, 0.0f, 1.0f));
                xcdVar5.o(fFloatValue2);
                xcdVar5.p(fFloatValue2);
                return woiVar;
            case 16:
                xcd xcdVar6 = (xcd) obj;
                xcdVar6.getClass();
                xcdVar6.D(Float.intBitsToFloat((int) (xcdVar6.I & 4294967295L)) * (1.0f - ((Number) et5Var.b()).floatValue()));
                return woiVar;
            case 17:
                xcd xcdVar7 = (xcd) obj;
                xcdVar7.getClass();
                float fSin = 1.0f - (((float) Math.sin(((double) jlg.n(((Number) et5Var.b()).floatValue(), 0.05f, 0.05f)) * 3.141592653589793d)) * 0.18f);
                xcdVar7.o(fSin);
                xcdVar7.p(fSin);
                return woiVar;
            case 18:
                xcd xcdVar8 = (xcd) obj;
                xcdVar8.getClass();
                float fFloatValue3 = ((Number) et5Var.b()).floatValue();
                xcdVar8.c(fFloatValue3);
                xcdVar8.D(xcdVar8.K.b() * 16.0f * (1.0f - fFloatValue3));
                return woiVar;
            case 19:
                xcd xcdVar9 = (xcd) obj;
                xcdVar9.getClass();
                xcdVar9.o(1.0f - (((float) Math.sin(((Number) et5Var.b()).doubleValue() * 3.141592653589793d)) * 0.06f));
                xcdVar9.p(xcdVar9.t);
                return woiVar;
            case 20:
                xcd xcdVar10 = (xcd) obj;
                xcdVar10.getClass();
                xcdVar10.c(1.0f - ((Number) et5Var.b()).floatValue());
                return woiVar;
            case 21:
                xcd xcdVar11 = (xcd) obj;
                xcdVar11.getClass();
                xcdVar11.c(((Number) et5Var.b()).floatValue());
                xcdVar11.o(((Number) et5Var.b()).floatValue());
                xcdVar11.p(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 22:
                et5Var.b();
                return woiVar;
            case 23:
                return (rma) et5Var.b();
            case 24:
                ((Boolean) obj).booleanValue();
                et5Var.b();
                return woiVar;
            case 25:
                xcd xcdVar12 = (xcd) obj;
                xcdVar12.getClass();
                float fSin2 = (((float) Math.sin((((Number) et5Var.b()).floatValue() / lri.e) * 2.0f * 3.1415927f)) * 0.075f) + 1.0f;
                xcdVar12.o(fSin2);
                xcdVar12.p(fSin2);
                xcdVar12.c(zsk.t(((Number) et5Var.b()).floatValue() / 600.0f, 0.0f, 1.0f) * 0.18f);
                return woiVar;
            default:
                xcd xcdVar13 = (xcd) obj;
                xcdVar13.getClass();
                float fFloatValue4 = ((Number) et5Var.b()).floatValue();
                float fB = nl4.g.b(zsk.t(fFloatValue4 / 600.0f, 0.0f, 1.0f));
                List list = lri.a;
                Iterator it = bn1.E(list).iterator();
                double dB = 0.0d;
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        float size = (((((float) dB) / list.size()) * 0.25f) + 1.0f) * fB;
                        xcdVar13.o(size);
                        xcdVar13.p(size);
                        xcdVar13.c(zsk.t(((Number) et5Var.b()).floatValue() / 200.0f, 0.0f, 1.0f));
                        return woiVar;
                    }
                    dB += (double) nl4.f.b(zsk.t((fFloatValue4 - ((t47Var.nextInt() * 90.0f) + 3000.0f)) / 1000.0f, 0.0f, 1.0f));
                }
                break;
        }
    }
}
