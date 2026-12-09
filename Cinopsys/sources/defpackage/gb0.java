package defpackage;

import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gb0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;

    public /* synthetic */ gb0(yz yzVar, byte b) {
        this.q = b;
        this.t = yzVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float fD;
        float fT;
        byte b = this.q;
        float fSin = 1.0f;
        woi woiVar = woi.a;
        yz yzVar = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fB = (nl4.g.b(jb0.d(jb0.c(((Number) yzVar.d()).floatValue()), 0.0f, 0.3f)) * 0.18f) + 0.82f;
                xcdVar.o(fB);
                xcdVar.p(fB);
                break;
            case 1:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                float fFloatValue = ((Number) yzVar.d()).floatValue();
                List list = jb0.a;
                int i = jb0.b;
                int i2 = (int) (i * fFloatValue);
                int i3 = i - 1;
                if (i2 > i3) {
                    i2 = i3;
                }
                ta0 ta0Var = (ta0) list.get(i2);
                ta0Var.getClass();
                List list2 = ia0.a;
                if (ia0.a(ta0Var.a).b) {
                    fD = 0.0f;
                } else {
                    float fC = jb0.c(fFloatValue);
                    float fB2 = nl4.g.b(jb0.d(fC, 0.22f, 0.12f));
                    if (fB2 < 0.0f) {
                        fB2 = 0.0f;
                    }
                    fD = (1.0f - jb0.d(fC, 0.66f, 0.16f)) * fB2;
                }
                xcdVar2.c(zsk.t(fD, 0.0f, 1.0f));
                float fD2 = ((jb0.d(jb0.c(((Number) yzVar.d()).floatValue()), 0.66f, 0.16f) * 0.3f) + 1.2f) * (fD >= 0.001f ? fD : 0.001f);
                xcdVar2.o(fD2);
                xcdVar2.p(fD2);
                break;
            case 2:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.o(((Number) yzVar.d()).floatValue());
                xcdVar3.p(((Number) yzVar.d()).floatValue());
                break;
            case 3:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.o(((Number) yzVar.d()).floatValue());
                xcdVar4.p(((Number) yzVar.d()).floatValue());
                break;
            case 4:
                xcd xcdVar5 = (xcd) obj;
                xcdVar5.getClass();
                float fFloatValue2 = ((Number) yzVar.d()).floatValue();
                if (0.0f <= fFloatValue2 && fFloatValue2 <= 0.3f) {
                    fSin = 1.0f - (((float) Math.sin((fFloatValue2 * 3.1415927f) / 0.3f)) * 0.1f);
                }
                xcdVar5.o(fSin);
                xcdVar5.p(fSin);
                break;
            case 5:
                xcd xcdVar6 = (xcd) obj;
                xcdVar6.getClass();
                xcdVar6.c(1.0f - zsk.t(((Number) yzVar.d()).floatValue(), 0.0f, 1.0f));
                break;
            case 6:
                xcd xcdVar7 = (xcd) obj;
                xcdVar7.getClass();
                xcdVar7.c(zsk.t(((Number) yzVar.d()).floatValue(), 0.0f, 1.0f));
                break;
            case 7:
                xcd xcdVar8 = (xcd) obj;
                xcdVar8.getClass();
                xcdVar8.c(((Number) yzVar.d()).floatValue());
                break;
            case 8:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                oy1 oy1Var = ei7Var.q;
                ei7Var.a();
                float fFloatValue3 = ((Number) yzVar.d()).floatValue();
                if (fFloatValue3 > 0.001f && fFloatValue3 < 0.999f) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (oy1Var.i() >> 32)) * 0.5f;
                    float fIntBitsToFloat2 = ((Float.intBitsToFloat((int) (oy1Var.i() >> 32)) + fIntBitsToFloat) * fFloatValue3) + (-fIntBitsToFloat);
                    ph4.U0(ei7Var, new fv7(bn1.O(new wl2(0L), new wl2(wl2.c(0.38f, -4294967296L)), new wl2(0L)), null, ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32, ((long) Float.floatToRawIntBits(fIntBitsToFloat + fIntBitsToFloat2)) << 32), 0L, 0L, 0.0f, null, 0, 126);
                }
                break;
            case 9:
                xcd xcdVar9 = (xcd) obj;
                xcdVar9.getClass();
                xcdVar9.o(((Number) yzVar.d()).floatValue());
                xcdVar9.p(((Number) yzVar.d()).floatValue());
                break;
            case 10:
                xcd xcdVar10 = (xcd) obj;
                xcdVar10.getClass();
                xcdVar10.g(((Number) yzVar.d()).floatValue() < 1.0f ? 1 : 0);
                break;
            case 11:
                ei7 ei7Var2 = (ei7) obj;
                ei7Var2.getClass();
                ei7Var2.a();
                float fFloatValue4 = 1.0f - ((Number) yzVar.d()).floatValue();
                if (fFloatValue4 > 0.0f) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        ph4.H0(ei7Var2, -33626879508348928L, 0L, 0L, fFloatValue4 * 0.7f, null, 26, 54);
                    }
                    ph4.H0(ei7Var2, ki9.b, 0L, 0L, fFloatValue4 * 0.45f, null, 14, 54);
                }
                break;
            case 12:
                xcd xcdVar11 = (xcd) obj;
                xcdVar11.getClass();
                float fFloatValue5 = ((Number) yzVar.d()).floatValue();
                xcdVar11.o(fFloatValue5);
                xcdVar11.p(fFloatValue5);
                xcdVar11.c(zsk.t((fFloatValue5 - 0.3f) / 0.7f, 0.0f, 1.0f));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xcd xcdVar12 = (xcd) obj;
                xcdVar12.getClass();
                float fAbs = (Math.abs((float) Math.sin(((Number) yzVar.d()).floatValue() * 3.0f * 3.1415927f)) * 0.12f) + 1.0f;
                xcdVar12.o(fAbs);
                xcdVar12.p(fAbs);
                break;
            case 14:
                xcd xcdVar13 = (xcd) obj;
                xcdVar13.getClass();
                xcdVar13.c(zsk.t(((Number) yzVar.d()).floatValue(), 0.0f, 1.0f));
                break;
            case 15:
                xcd xcdVar14 = (xcd) obj;
                xcdVar14.getClass();
                xcdVar14.c(((Number) yzVar.d()).floatValue());
                break;
            case 16:
                xcd xcdVar15 = (xcd) obj;
                xcdVar15.getClass();
                float fFloatValue6 = ((Number) yzVar.d()).floatValue() * 3.0f;
                int i4 = (int) fFloatValue6;
                if ((i4 > 2 ? 2 : i4) != 1) {
                    fT = 0.0f;
                } else {
                    float f = fFloatValue6 - (i4 <= 2 ? i4 : 2);
                    float fB3 = nl4.g.b(ee6.b(f, 0.3f, 0.14f, 0.0f, 1.0f));
                    if (fB3 < 0.0f) {
                        fB3 = 0.0f;
                    }
                    fT = (1.0f - zsk.t((f - 0.74f) / 0.16f, 0.0f, 1.0f)) * fB3;
                }
                xcdVar15.c(zsk.t(fT, 0.0f, 1.0f));
                float f2 = fT >= 0.001f ? fT : 0.001f;
                xcdVar15.o(f2);
                xcdVar15.p(f2);
                break;
            case 17:
                xcd xcdVar16 = (xcd) obj;
                xcdVar16.getClass();
                xcdVar16.c(tne.h(2, ((Number) yzVar.d()).floatValue()));
                float fG = tne.g(2, ((Number) yzVar.d()).floatValue());
                float f3 = (0.1f * fG) + 0.9f;
                xcdVar16.o(f3);
                xcdVar16.p(f3);
                xcdVar16.D(xcdVar16.K.b() * 14.0f * (1.0f - fG));
                break;
            case 18:
                xcd xcdVar17 = (xcd) obj;
                xcdVar17.getClass();
                xcdVar17.c(tne.h(0, ((Number) yzVar.d()).floatValue()));
                float fG2 = (tne.g(0, ((Number) yzVar.d()).floatValue()) * 0.12f) + 0.88f;
                xcdVar17.o(fG2);
                xcdVar17.p(fG2);
                break;
            case 19:
                xcd xcdVar18 = (xcd) obj;
                xcdVar18.getClass();
                xcdVar18.c(tne.h(1, ((Number) yzVar.d()).floatValue()));
                float fG3 = (tne.g(1, ((Number) yzVar.d()).floatValue()) * 0.12f) + 0.88f;
                xcdVar18.o(fG3);
                xcdVar18.p(fG3);
                break;
            case 20:
                xcd xcdVar19 = (xcd) obj;
                xcdVar19.getClass();
                xcdVar19.o(((Number) yzVar.d()).floatValue());
                xcdVar19.p(((Number) yzVar.d()).floatValue());
                xcdVar19.c(zsk.t((((Number) yzVar.d()).floatValue() - 0.6f) / 0.4f, 0.0f, 1.0f));
                break;
            case 21:
                xcd xcdVar20 = (xcd) obj;
                xcdVar20.getClass();
                xcdVar20.c(((Number) yzVar.d()).floatValue());
                xcdVar20.D(xcdVar20.K.b() * 10.0f * (1.0f - ((Number) yzVar.d()).floatValue()));
                break;
            default:
                xcd xcdVar21 = (xcd) obj;
                xcdVar21.getClass();
                xcdVar21.o(((Number) yzVar.d()).floatValue());
                xcdVar21.p(((Number) yzVar.d()).floatValue());
                break;
        }
        return woiVar;
    }
}
