package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;

    public /* synthetic */ qa(float f, Object obj, byte b) {
        this.q = b;
        this.t = f;
        this.u = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        int i;
        float f;
        float fC;
        float f2;
        byte b = this.q;
        float f3 = 1.0f;
        float f4 = 0.0f;
        float f5 = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                List list = lb.a;
                float fFloatValue = ((Number) ((yz) obj).d()).floatValue();
                int iFloor = (int) Math.floor(fFloatValue / 6400.0f);
                ArrayList arrayList = lb.b;
                int size = arrayList.size();
                int i2 = iFloor % size;
                int i3 = i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31));
                float f6 = fFloatValue % 6400.0f;
                if (f6 != 0.0f && Math.signum(f6) != 1.0f) {
                    f6 += 6400.0f;
                }
                float fMin = Math.min(1.0f, f5 / 344.0f);
                ArrayList arrayList2 = new ArrayList();
                List list2 = lb.a;
                ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
                Iterator it = list2.iterator();
                int i4 = 0;
                while (true) {
                    float f7 = f4;
                    if (!it.hasNext()) {
                        float fA = lb.a(f6, 1200.0f, 500.0f) * 0.85f * ((gb) arrayList3.get(2)).d;
                        float fSin = (((float) Math.sin(f6 / 900.0f)) * 0.06f) + 1.05f;
                        float fA2 = (1.0f - lb.a(f6, 5600.0f, 500.0f)) * (1.0f - (lb.a(f6, 1900.0f, 900.0f) * 0.55f)) * lb.a(f6, 1000.0f, 150.0f);
                        float fA3 = 1.0f - lb.a(f6, 1000.0f, 900.0f);
                        return new ib(i3, arrayList3, fA, fSin, fA2, ((1.0f - ((fA3 * fA3) * fA3)) * 0.85f) + 0.15f, (1.0f - lb.a(f6, 5400.0f, 500.0f)) * lb.a(f6, 1300.0f, 700.0f), f6 * 0.012f, arrayList2);
                    }
                    Object next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    jb jbVar = (jb) next;
                    int iAbs = Math.abs(i4 - 2);
                    w81 w81VarB = x71.b(w81.q, (qb1) ((List) arrayList.get(i3)).get(i4));
                    float f8 = iAbs;
                    float f9 = (f8 * 330.0f) + 1000.0f;
                    float f10 = f3;
                    float fA4 = lb.a(f6, f8 * 90.0f, 560.0f);
                    float f11 = f10 - fA4;
                    float f12 = f10 - ((f11 * f11) * f11);
                    float fA5 = lb.a(f6, ((2 - iAbs) * 80.0f) + 5700.0f, 420.0f);
                    float f13 = fA5 * fA5 * fA5;
                    float fA6 = iAbs == 0 ? (f10 - lb.a(f6, 5000.0f, 500.0f)) * lb.a(f6, 2600.0f, 600.0f) * ((float) Math.sin(((f6 - 2600.0f) * 6.2831855f) / 2200.0f)) * 12.0f : f7;
                    float fSin2 = (((float) Math.sin(lb.a(f6, 300.0f + f9, 360.0f) * 3.1415927f)) * 0.16f) + f10;
                    float f14 = i4;
                    float f15 = fA6;
                    Iterator it2 = it;
                    ArrayList arrayList4 = arrayList;
                    float fSin3 = (float) Math.sin(lb.a(f6, (110.0f * f14) + 3000.0f, 380.0f) * 3.1415927f);
                    float f16 = f10 - f13;
                    float fA7 = lb.a(f6, 2400.0f, 400.0f) * ((float) Math.sin((f14 * 1.3f) + (f6 / 600.0f))) * 2.5f * f16;
                    float f17 = f9 + 330.0f;
                    float f18 = jbVar.a;
                    float f19 = jbVar.b;
                    float f20 = f18 * fMin;
                    if (iAbs == 0) {
                        i = 12;
                        f = 84.0f;
                    } else {
                        i = 6;
                        f = 46.0f;
                    }
                    int i6 = i;
                    float f21 = f;
                    int i7 = i4;
                    float f22 = jbVar.c * 0.35f;
                    int i8 = (i3 * 7) + i7 + 2;
                    long jI = f81.i(w81VarB);
                    float fA8 = lb.a(f6, f17, 760.0f);
                    if (fA8 > f7 && fA8 < f10) {
                        int i9 = 0;
                        while (i9 < i6) {
                            int i10 = i3;
                            ArrayList arrayList5 = arrayList3;
                            double d = i9;
                            double dSin = Math.sin(((((double) (i8 * 31)) + d) * 127.1d) + 311.7d) * 43758.5453d;
                            float fFloor = (float) (dSin - Math.floor(dSin));
                            double dSin2 = Math.sin((((7.3d * d) + ((double) (i8 * 17))) * 127.1d) + 311.7d) * 43758.5453d;
                            float fFloor2 = (float) (dSin2 - Math.floor(dSin2));
                            float f23 = (0.7f * fFloor) + ((i9 / i6) * 2.0f * 3.1415927f);
                            int i11 = i6;
                            int i12 = i9;
                            float f24 = f10 - fA8;
                            float fD = ((f10 - ((f24 * f24) * f24)) * lra.D(fFloor2, 0.45f, 0.55f, f21)) + f22;
                            double d2 = f23;
                            float f25 = f10;
                            arrayList2.add(new kb((((float) Math.cos(d2)) * fD) + f20, b3.b(fA8, 18.0f, fA8, b3.b((float) Math.sin(d2), fD, 0.78f, f19)), cg5.a(fA8, 0.55f, f25, (fFloor2 * 0.75f) + 0.55f), Math.min(f25, fA8 / 0.06f) * f24, (fFloor * 90.0f) + (140.0f * fA8), i12 % 3 == 2, i12 % 2 == 0 ? jI : 4294964177L));
                            i9 = i12 + 1;
                            i3 = i10;
                            arrayList3 = arrayList5;
                            i6 = i11;
                            f10 = 1.0f;
                        }
                    }
                    int i13 = i3;
                    arrayList3 = arrayList3;
                    arrayList3.add(new gb(jbVar.a * fMin, (30.0f * f13) + lra.c(1.0f, f12, 28.0f, (f19 - (10.0f * fSin3)) + fA7), cg5.a(f13, 0.1f, 1.0f, lra.D(fSin3, 0.06f, 1.0f, lra.D(f12, 0.1f, 0.9f, fSin2))), Math.min(1.0f, fA4 * 2.5f) * f16, (lb.c.a(lb.a(f6, f9, 800.0f)) * 180.0f) + f15, iAbs == 0 ? lb.d.a(lb.a(f6, 3700.0f, 650.0f)) : f7));
                    arrayList = arrayList4;
                    f4 = f7;
                    i4 = i5;
                    fMin = fMin;
                    it = it2;
                    i3 = i13;
                    f3 = 1.0f;
                }
                break;
            case 1:
                fC = ((nb1) obj).d.c() * f5;
                break;
            case 2:
                try {
                    f2 = ((xqe) obj).e.f();
                } catch (IllegalStateException unused) {
                    f2 = Float.MAX_VALUE;
                }
                fC = zsk.t((f5 - f2) / f5, 0.0f, 1.0f);
                break;
            case 3:
                fC = zsk.t(((Number) ((d5g) obj).getValue()).floatValue() / (f5 * 0.6f), 0.0f, 1.0f);
                break;
            default:
                fC = jlg.n(((Number) ((et5) obj).b()).floatValue(), f5 + 0.01f, 0.04f);
                break;
        }
        return Float.valueOf(fC);
    }

    public /* synthetic */ qa(Object obj, float f, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
    }
}
