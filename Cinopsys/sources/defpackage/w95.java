package defpackage;

import android.graphics.Bitmap;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w95 {
    public static final zk4 a = new zk4(new ee4(20), (byte) 1);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final t95 t95Var, final ia5 ia5Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        y95 y95Var;
        rt6 rt6Var;
        rt6 rt6VarI;
        long j;
        long j2;
        Object obj;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int iFloatValue;
        uu5 uu5Var3;
        uu5 uu5Var4 = uu5Var;
        t95Var.getClass();
        uu5Var4.k0(1478066430);
        int i5 = i | (uu5Var4.i(t95Var) ? 4 : 2) | (uu5Var4.i(ia5Var) ? 32 : 16);
        if (uu5Var4.Y(i5 & 1, (i5 & 147) != 146)) {
            y95 y95Var2 = (y95) uu5Var4.k(p6h.h);
            Object objH = ((ns7) uu5Var4.k(ua8.a)).h();
            String str = y95Var2 != null ? y95Var2.a : null;
            boolean zI = uu5Var4.i(t95Var) | uu5Var4.i(y95Var2) | uu5Var4.i(objH) | uu5Var4.i(ia5Var);
            Object objT = uu5Var4.T();
            Object obj2 = a13.a;
            if (zI || objT == obj2) {
                y95Var = y95Var2;
                Object kdVar = new kd((Object) t95Var, (Object) y95Var, objH, (Object) ia5Var, (ja3) null, (byte) 17);
                uu5Var4.t0(kdVar);
                objT = kdVar;
            } else {
                y95Var = y95Var2;
            }
            jn4.i(str, objH, (ut5) objT, uu5Var4);
            if (y95Var == null) {
                f0dVarW = uu5Var4.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5(t95Var, ia5Var, sr9Var, i, b) { // from class: u95
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ t95 t;
                    public final /* synthetic */ ia5 u;
                    public final /* synthetic */ sr9 v;

                    {
                        this.q = b;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        byte b2 = this.q;
                        woi woiVar = woi.a;
                        sr9 sr9Var2 = this.v;
                        ia5 ia5Var2 = this.u;
                        t95 t95Var2 = this.t;
                        uu5 uu5Var5 = (uu5) obj3;
                        ((Integer) obj4).getClass();
                        switch (b2) {
                            case 0:
                                w95.a(t95Var2, ia5Var2, sr9Var2, uu5Var5, nal.K(393));
                                break;
                            default:
                                w95.a(t95Var2, ia5Var2, sr9Var2, uu5Var5, nal.K(393));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                String str2 = y95Var.a;
                final rt6 rt6VarI2 = zr4.I(d(y95Var.e), uu5Var4);
                v85 v85Var = y95Var.l;
                if (v85Var == null) {
                    uu5Var4.i0(1073810928);
                    uu5Var4.r(false);
                    rt6Var = null;
                } else {
                    uu5Var4.i0(1073810929);
                    rt6 rt6VarI3 = zr4.I(d(v85Var), uu5Var4);
                    uu5Var4.r(false);
                    rt6Var = rt6VarI3;
                }
                if (rt6Var != null) {
                    uu5Var4.i0(-1212283669);
                    rt6VarI = zr4.I(d(v85.t), uu5Var4);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.i0(1073961247);
                    uu5Var4.r(false);
                    rt6VarI = null;
                }
                final boolean z = ((hc2) uu5Var4.k(p6h.g)).l;
                boolean z2 = uu5Var4.k(x13.j) == eh7.t;
                final long j3 = ((pl8) uu5Var4.k(sl8.a)).a.a;
                boolean zF = uu5Var4.f(j3) | uu5Var4.h(z);
                Object objT2 = uu5Var4.T();
                final boolean z3 = z2;
                if (zF || objT2 == obj2) {
                    Object wl2Var = new wl2(z ? rn3.G(j3, -4294967296L, 0.6f) : j3);
                    uu5Var4.t0(wl2Var);
                    objT2 = wl2Var;
                }
                long j4 = ((wl2) objT2).a;
                boolean zF2 = uu5Var4.f(j4);
                Object objT3 = uu5Var4.T();
                if (zF2 || objT3 == obj2) {
                    objT3 = new yi1(5, j4);
                    uu5Var4.t0(objT3);
                }
                final dm2 dm2Var = (dm2) objT3;
                boolean zF3 = uu5Var4.f(j3);
                Object objT4 = uu5Var4.T();
                if (zF3 || objT4 == obj2) {
                    objT4 = new yi1(5, j3);
                    uu5Var4.t0(objT4);
                }
                final dm2 dm2Var2 = (dm2) objT4;
                Object objT5 = uu5Var4.T();
                if (objT5 == obj2) {
                    j = -4294967296L;
                    objT5 = new yi1(5, -4294967296L);
                    uu5Var4.t0(objT5);
                } else {
                    j = -4294967296L;
                }
                final dm2 dm2Var3 = (dm2) objT5;
                boolean zF4 = uu5Var4.f(j3) | uu5Var4.h(z);
                Object objT6 = uu5Var4.T();
                if (zF4 || objT6 == obj2) {
                    if (!z) {
                        j = j3;
                    }
                    objT6 = new yi1(5, j);
                    uu5Var4.t0(objT6);
                }
                final dm2 dm2Var4 = (dm2) objT6;
                boolean zF5 = uu5Var4.f(j3) | uu5Var4.h(z);
                Object objT7 = uu5Var4.T();
                if (zF5 || objT7 == obj2) {
                    objT7 = new vbh(j3, z);
                    uu5Var4.t0(objT7);
                }
                final vbh vbhVar = (vbh) objT7;
                final b4b b4bVarA = bs.A(uu5Var4);
                boolean zG = uu5Var4.g(str2);
                Object objT8 = uu5Var4.T();
                if (zG || objT8 == obj2) {
                    long jCharAt = 11;
                    for (int i6 = 0; i6 < str2.length(); i6++) {
                        jCharAt = ((jCharAt * 37) + ((long) str2.charAt(i6))) & 2147483647L;
                    }
                    qi qiVarE = ihk.e(jCharAt);
                    ArrayList arrayList2 = new ArrayList(46);
                    int i7 = 0;
                    for (int i8 = 46; i7 < i8; i8 = 46) {
                        int i9 = i7;
                        long j5 = j4;
                        float fPow = (((float) Math.pow(((Number) qiVarE.b()).floatValue(), 2.5999999046325684d)) * 20.0f) + 6.0f;
                        float fFloatValue = ((Number) qiVarE.b()).floatValue();
                        float f = (fPow - 6.0f) / 20.0f;
                        float fFloatValue2 = ((Number) qiVarE.b()).floatValue() * 2.1f;
                        float fFloatValue3 = (((Number) qiVarE.b()).floatValue() * 1.1f) + 1.7f;
                        float fFloatValue4 = (((Number) qiVarE.b()).floatValue() - 0.5f) * 0.1f;
                        float fFloatValue5 = (((Number) qiVarE.b()).floatValue() - 0.5f) * 2.0f;
                        float f2 = y95Var.h;
                        if (f2 < 30.0f) {
                            f2 = 30.0f;
                        }
                        arrayList2.add(new c95(fFloatValue, fPow, f, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5 * f2));
                        i7 = i9 + 1;
                        j4 = j5;
                    }
                    j2 = j4;
                    uu5Var4.t0(arrayList2);
                    obj = arrayList2;
                } else {
                    j2 = j4;
                    obj = objT8;
                }
                final List list = (List) obj;
                boolean zG2 = uu5Var4.g(str2);
                Object objT9 = uu5Var4.T();
                Object obj3 = objT9;
                if (zG2 || objT9 == obj2) {
                    if (y95Var.f == m95.u) {
                        List list2 = y95Var.k;
                        long jCharAt2 = 23;
                        for (int i10 = 0; i10 < str2.length(); i10++) {
                            jCharAt2 = ((jCharAt2 * 41) + ((long) str2.charAt(i10))) & 2147483647L;
                        }
                        qi qiVarE2 = ihk.e(jCharAt2);
                        arrayList = new ArrayList(8);
                        int i11 = -1;
                        int i12 = 0;
                        for (int i13 = 8; i12 < i13; i13 = 8) {
                            float fFloatValue6 = (((Number) qiVarE2.b()).floatValue() * 0.12f) + 0.18f;
                            int size = list2.size();
                            int i14 = i12;
                            if (size > 1) {
                                if (i11 < 0) {
                                    iFloatValue = (int) (((Number) qiVarE2.b()).floatValue() * size);
                                    int i15 = size - 1;
                                    if (iFloatValue > i15) {
                                        iFloatValue = i15;
                                    }
                                } else {
                                    int i16 = i11 + 1;
                                    int iFloatValue2 = (int) ((size - 1) * ((Number) qiVarE2.b()).floatValue());
                                    int i17 = size - 2;
                                    if (iFloatValue2 > i17) {
                                        iFloatValue2 = i17;
                                    }
                                    iFloatValue = (i16 + iFloatValue2) % size;
                                }
                                i11 = iFloatValue;
                            } else if (size == 1) {
                                i11 = 0;
                            }
                            long jLongValue = size > 0 ? ((Number) list2.get(i11)).longValue() : 0L;
                            float f3 = ihk.Z[i14];
                            float fFloatValue7 = ((((Number) qiVarE2.b()).floatValue() - 0.5f) * 0.06f) + ihk.a0[i14];
                            float fFloatValue8 = ((((Number) qiVarE2.b()).floatValue() - 0.5f) * 0.02f) + ihk.b0[i14];
                            ArrayList arrayList3 = new ArrayList(36);
                            List list3 = list2;
                            int i18 = 0;
                            for (int i19 = 36; i18 < i19; i19 = 36) {
                                boolean z4 = i18 < 22;
                                if (z4) {
                                    i3 = i18;
                                    i4 = 22;
                                    i2 = i3;
                                } else {
                                    i2 = i18 - 22;
                                    i3 = i18;
                                    i4 = 14;
                                }
                                arrayList3.add(new d95(((((((Number) qiVarE2.b()).floatValue() - 0.5f) * 0.4f) + (i2 + (z4 ? 0.0f : 0.5f))) / i4) * 6.2831855f, ((((Number) qiVarE2.b()).floatValue() * 0.12f) + 0.94f) * (z4 ? 1.0f : 0.55f) * fFloatValue6, (((Number) qiVarE2.b()).floatValue() * 10.0f) + 12.0f, (((Number) qiVarE2.b()).floatValue() - 0.5f) * 360.0f, ((Number) qiVarE2.b()).floatValue() * 6.2831855f));
                                i18 = i3 + 1;
                            }
                            arrayList.add(new p95(f3, fFloatValue7, fFloatValue8, arrayList3, jLongValue));
                            i12 = i14 + 1;
                            list2 = list3;
                        }
                    } else {
                        arrayList = mp4.q;
                    }
                    uu5Var4.t0(arrayList);
                    obj3 = arrayList;
                }
                final List list4 = (List) obj3;
                Object objT10 = uu5Var4.T();
                if (objT10 == obj2) {
                    objT10 = new d4b(0L);
                    uu5Var4.t0(objT10);
                }
                final d4b d4bVar = (d4b) objT10;
                final boolean z5 = !t95Var.b.isEmpty();
                boolean zI2 = uu5Var4.i(t95Var);
                Object objT11 = uu5Var4.T();
                if (zI2 || objT11 == obj2) {
                    objT11 = new cr((byte) 11, null, t95Var, d4bVar);
                    uu5Var4.t0(objT11);
                }
                jn4.h((ut5) objT11, uu5Var4, t95Var);
                sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
                Object objT12 = uu5Var4.T();
                if (objT12 == obj2) {
                    objT12 = new fw4((byte) 14);
                    uu5Var4.t0(objT12);
                }
                sr9 sr9VarA = a8e.a(sr9VarD, (gt5) objT12);
                boolean zG3 = uu5Var4.g(b4bVarA) | uu5Var4.i(y95Var) | uu5Var4.i(list4) | uu5Var4.h(z) | uu5Var4.h(z3) | uu5Var4.i(vbhVar) | uu5Var4.i(rt6VarI2) | uu5Var4.i(list);
                final y95 y95Var3 = y95Var;
                final long j6 = j2;
                final rt6 rt6Var2 = rt6Var;
                boolean zF6 = zG3 | uu5Var4.f(j6) | uu5Var4.g(dm2Var) | uu5Var4.i(rt6Var2);
                final rt6 rt6Var3 = rt6VarI;
                boolean zI3 = zF6 | uu5Var4.i(rt6Var3) | uu5Var4.g(dm2Var4) | uu5Var4.h(z5) | uu5Var4.i(t95Var) | uu5Var4.f(j3) | uu5Var4.g(dm2Var2);
                Object objT13 = uu5Var4.T();
                if (zI3 || objT13 == obj2) {
                    Object obj4 = new gt5() { // from class: v95
                        /* JADX WARN: Code duplicated, block: B:108:0x0491  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v64 */
                        /* JADX WARN: Type inference failed for: r2v65, types: [java.lang.Iterable] */
                        /* JADX WARN: Type inference failed for: r2v80, types: [java.util.ArrayList] */
                        @Override // defpackage.gt5
                        public final Object j(Object obj5) throws Throwable {
                            boolean z6;
                            boolean z7;
                            int i20;
                            float f4;
                            float f5;
                            float f6;
                            m95 m95Var;
                            vbh vbhVar2;
                            float f7;
                            rt6 rt6Var4;
                            float f8;
                            float f9;
                            i95 i95Var;
                            float f10;
                            vbh vbhVar3;
                            float f11;
                            o95 o95Var;
                            float f12;
                            dm2 dm2Var5;
                            float f13;
                            long j7;
                            float f14;
                            float f15;
                            ph4 ph4Var;
                            int i21;
                            float f16;
                            ?? arrayList4;
                            int i22;
                            float[] fArr;
                            float[] fArr2;
                            dm2 dm2Var6 = dm2Var4;
                            ph4 ph4Var2 = (ph4) obj5;
                            ph4Var2.getClass();
                            if (bs.j()) {
                                float fFloatValue9 = ((Number) b4bVarA.getValue()).floatValue();
                                float f17 = 0.0f;
                                if (fFloatValue9 >= 0.0f) {
                                    m95 m95Var2 = y95Var3.f;
                                    m95 m95Var3 = m95.u;
                                    List<j95> list5 = mp4.q;
                                    boolean z8 = z3;
                                    boolean z9 = z;
                                    vbh vbhVar4 = vbhVar;
                                    rt6 rt6Var5 = rt6VarI2;
                                    if (m95Var2 == m95Var3) {
                                        boolean z10 = z8;
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) / Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L));
                                        List<p95> list6 = list4;
                                        list6.getClass();
                                        if (fFloatValue9 < 0.0f || fFloatValue9 >= 5.0f) {
                                            rt6Var4 = rt6Var5;
                                            m95Var = m95Var2;
                                            i21 = 10;
                                            f16 = 0.6f;
                                            arrayList4 = list5;
                                        } else {
                                            ArrayList arrayList5 = new ArrayList();
                                            f16 = 0.6f;
                                            float[] fArr3 = {0.06f, 0.12f, 0.18f};
                                            float[] fArr4 = {0.5f, 0.3f, 0.15f};
                                            float[] fArr5 = {0.7f, 0.5f, 0.35f};
                                            for (p95 p95Var : list6) {
                                                float f18 = p95Var.a;
                                                float f19 = f17;
                                                float f20 = p95Var.b;
                                                rt6Var5 = rt6Var5;
                                                float f21 = p95Var.c;
                                                float f22 = fFloatValue9 - f18;
                                                if (f22 >= f19) {
                                                    if (f22 < 0.55f) {
                                                        float f23 = p95Var.b;
                                                        fArr = fArr4;
                                                        fArr2 = fArr5;
                                                        float f24 = f21 - 0.3f;
                                                        float fT = 1.0f - zsk.t(f22 / 0.55f, f19, 1.0f);
                                                        arrayList5.add(new j95(f23, ((1.0f - (fT * fT)) * f24) + 0.3f, 8.333333f, 1.0f, 0.0f, true, 0.8f, p95Var.e));
                                                        int i23 = 1;
                                                        while (i23 < 5) {
                                                            float f25 = i23;
                                                            float f26 = f22 - (0.045f * f25);
                                                            int i24 = i23;
                                                            if (f26 < 0.0f) {
                                                                break;
                                                            }
                                                            float f27 = p95Var.b;
                                                            float fT2 = 1.0f - zsk.t(f26 / 0.55f, 0.0f, 1.0f);
                                                            arrayList5.add(new j95(f27, ((1.0f - (fT2 * fT2)) * f24) + 0.3f, (5.0f - (f25 * 0.6f)) / 0.6f, (1.0f - (f25 / 5.0f)) * 0.6f, 0.0f, true, 0.4f, p95Var.e));
                                                            i23 = i24 + 1;
                                                        }
                                                    } else {
                                                        fArr = fArr4;
                                                        fArr2 = fArr5;
                                                        float f28 = f22 - 0.55f;
                                                        if (f28 < 0.25f) {
                                                            arrayList5.add(new j95(p95Var.b, f21, 76.666664f, (1.0f - (f28 / 0.25f)) * 0.5f, 0.0f, true, 0.6f, p95Var.e));
                                                        }
                                                        if (f28 < 0.6f) {
                                                            arrayList5.add(new j95(p95Var.b, p95Var.c, 150.0f, (1.0f - (f28 / 0.6f)) * 0.28f, 0.0f, true, 0.3f, p95Var.e));
                                                        }
                                                        if (f28 < 1.15f) {
                                                            ArrayList arrayList6 = p95Var.d;
                                                            int size2 = arrayList6.size();
                                                            int i25 = 0;
                                                            int i26 = 0;
                                                            while (i25 < size2) {
                                                                Object obj6 = arrayList6.get(i25);
                                                                int i27 = i25 + 1;
                                                                int i28 = i26 + 1;
                                                                if (i26 < 0) {
                                                                    bn1.b0();
                                                                    throw null;
                                                                }
                                                                d95 d95Var = (d95) obj6;
                                                                boolean z11 = i26 % 3 == 0;
                                                                float f29 = z11 ? 1.5f : 1.0f;
                                                                float f30 = f28 / 1.15f;
                                                                float fD = f30 < 0.35f ? 1.0f : lra.D((float) Math.sin((14.0f * f28) + d95Var.e), 0.12f, 0.88f, (float) Math.pow(1.0f - ((f30 - 0.35f) / 0.65f), 1.600000023841858d));
                                                                float f31 = 1.0f - (f30 * 0.6f);
                                                                float f32 = (1.0f - (f28 > 1.0f ? 1.0f : f28)) * 0.9f;
                                                                int i29 = 0;
                                                                while (i29 < 3) {
                                                                    float f33 = f28 - fArr3[i29];
                                                                    if (f33 < 0.0f) {
                                                                        break;
                                                                    }
                                                                    float f34 = f31;
                                                                    int i30 = i29;
                                                                    arrayList5.add(new j95((((1.0f - ((float) Math.exp(f33 * (-2.4f)))) / 0.9367082f) * ((float) Math.cos(d95Var.a)) * d95Var.b) + f20, ihk.d(p95Var, d95Var, fIntBitsToFloat, f33), d95Var.c * f34 * 1.5f * fArr2[i30], fD * fArr[i30], 0.0f, true, f32, p95Var.e));
                                                                    i29 = i30 + 1;
                                                                    f31 = f34;
                                                                }
                                                                arrayList5.add(new j95((((1.0f - ((float) Math.exp(f28 * (-2.4f)))) / 0.9367082f) * ((float) Math.cos(d95Var.a)) * d95Var.b) + f20, ihk.d(p95Var, d95Var, fIntBitsToFloat, f28), d95Var.c * f31 * f29, fD, d95Var.d * f28, z11, f32, p95Var.e));
                                                                i26 = i28;
                                                                i25 = i27;
                                                                size2 = size2;
                                                                arrayList6 = arrayList6;
                                                                m95Var2 = m95Var2;
                                                                f20 = f20;
                                                            }
                                                        }
                                                    }
                                                    fArr4 = fArr;
                                                    fArr5 = fArr2;
                                                }
                                                f17 = 0.0f;
                                            }
                                            rt6Var4 = rt6Var5;
                                            m95Var = m95Var2;
                                            i21 = 10;
                                            arrayList4 = new ArrayList(rl2.t0(arrayList5, 10));
                                            int size3 = arrayList5.size();
                                            int i31 = 0;
                                            while (i31 < size3) {
                                                Object obj7 = arrayList5.get(i31);
                                                i31++;
                                                j95 j95Var = (j95) obj7;
                                                arrayList4.add(j95.a(j95Var, j95Var.d * 0.6f));
                                            }
                                        }
                                        for (j95 j95VarA : arrayList4) {
                                            if (!z9) {
                                                j95VarA.getClass();
                                                if (!j95VarA.f || j95VarA.c <= 60.0f) {
                                                    float f35 = 1.25f * j95VarA.d;
                                                    if (f35 > 1.0f) {
                                                        f35 = 1.0f;
                                                    }
                                                    j95VarA = j95.a(j95VarA, f35);
                                                } else {
                                                    j95VarA = null;
                                                }
                                            }
                                            if (j95VarA == null) {
                                                i22 = i21;
                                            } else {
                                                float f36 = j95VarA.g;
                                                long j8 = j95VarA.h;
                                                float f37 = j95VarA.a;
                                                if (z10) {
                                                    f37 = 1.0f - f37;
                                                }
                                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) * f37;
                                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) * j95VarA.b;
                                                boolean z12 = j95VarA.f;
                                                float f38 = j95VarA.c;
                                                if (z12) {
                                                    w95.b(ph4Var2, fIntBitsToFloat2, fIntBitsToFloat3, ph4Var2.y0(f38 + 0.0f), vbhVar4.a(f36, j8), j95VarA.d);
                                                    i22 = i21;
                                                } else {
                                                    rt6Var4 = rt6Var4;
                                                    float fY0 = ph4Var2.y0(f38 + 0.0f);
                                                    boolean z13 = z9;
                                                    float f39 = j95VarA.e;
                                                    float f40 = j95VarA.d;
                                                    dm2 dm2VarB = vbhVar4.b(f36, j8);
                                                    vbhVar4 = vbhVar4;
                                                    i22 = i21;
                                                    z9 = z13;
                                                    f16 = f16;
                                                    m95Var = m95Var;
                                                    w95.c(ph4Var2, rt6Var4, fIntBitsToFloat2, fIntBitsToFloat3, fY0, f39, f40, dm2VarB);
                                                }
                                                m95Var = m95Var;
                                                vbhVar4 = vbhVar4;
                                                i21 = i22;
                                                rt6Var4 = rt6Var4;
                                                z10 = z10;
                                                z9 = z9;
                                                f16 = f16;
                                            }
                                            m95Var = m95Var;
                                            vbhVar4 = vbhVar4;
                                            i21 = i22;
                                            rt6Var4 = rt6Var4;
                                            z10 = z10;
                                            z9 = z9;
                                            f16 = f16;
                                        }
                                        z7 = z9;
                                        f4 = f16;
                                        f5 = 0.12f;
                                        z6 = z10;
                                        i20 = i21;
                                        vbhVar2 = vbhVar4;
                                        f7 = 1.0f;
                                        f6 = 0.0f;
                                    } else {
                                        float f41 = 0.0f;
                                        m95 m95Var4 = m95Var2;
                                        z6 = z8;
                                        z7 = z9;
                                        vbh vbhVar5 = vbhVar4;
                                        i20 = 10;
                                        f4 = 0.6f;
                                        float f42 = 1.0f;
                                        f5 = 0.12f;
                                        rt6 rt6Var6 = rt6Var5;
                                        char c = 52429;
                                        for (c95 c95Var : list) {
                                            c95Var.getClass();
                                            float f43 = c95Var.c;
                                            float f44 = fFloatValue9 - c95Var.d;
                                            if (f44 >= f41) {
                                                float f45 = c95Var.e;
                                                if (f44 > f45 || fFloatValue9 >= 5.0f) {
                                                    f8 = f4;
                                                    f9 = f42;
                                                    i95Var = null;
                                                } else {
                                                    float f46 = f44 / f45;
                                                    f8 = f4;
                                                    f9 = f42;
                                                    i95Var = new i95((c95Var.f * ((float) Math.sin(6.2831855f * f46 * 1.5f))) + c95Var.a, (m95Var4 == m95.q ? f46 : f9 - f46) * 0.3f, 0.0f, ((0.45f * f43) + 0.25f) * zsk.t(Math.min(f42, Math.min(f44, f45 - f44) / 0.3f), f41, f42) * (f42 - zsk.t((fFloatValue9 - 4.3f) / 0.7f, f41, f42)) * f8, c95Var.g * f46, 0.0f, 1.0f);
                                                }
                                            } else {
                                                f8 = f4;
                                                f9 = f42;
                                                i95Var = null;
                                            }
                                            if (i95Var == null) {
                                                f10 = f41;
                                                vbhVar3 = vbhVar5;
                                                c = c;
                                                f4 = f8;
                                                i20 = 10;
                                                m95Var4 = m95Var4;
                                                f9 = f9;
                                            } else {
                                                float f47 = i95Var.a;
                                                if (z6) {
                                                    f47 = f9 - f47;
                                                }
                                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) * f47;
                                                float fIntBitsToFloat5 = i95Var.b * Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L));
                                                boolean z14 = f43 < c;
                                                float f48 = c95Var.b;
                                                if (z14) {
                                                    ph4 ph4Var3 = ph4Var2;
                                                    f10 = f41;
                                                    w95.b(ph4Var3, fIntBitsToFloat4, fIntBitsToFloat5, ph4Var2.y0(f48 + f41), j6, i95Var.d);
                                                    ph4Var2 = ph4Var3;
                                                    vbhVar3 = vbhVar5;
                                                    f4 = f8;
                                                    i20 = 10;
                                                } else {
                                                    f10 = f41;
                                                    ph4 ph4Var4 = ph4Var2;
                                                    f4 = f8;
                                                    vbhVar3 = vbhVar5;
                                                    i20 = 10;
                                                    ph4Var2 = ph4Var4;
                                                    w95.c(ph4Var2, rt6Var6, fIntBitsToFloat4, fIntBitsToFloat5, ph4Var4.y0(f48 + f10), i95Var.e, i95Var.d, dm2Var);
                                                }
                                            }
                                            vbhVar5 = vbhVar3;
                                            f42 = f9;
                                            f41 = f10;
                                            m95Var4 = m95Var4;
                                            rt6Var6 = rt6Var6;
                                        }
                                        f6 = f41;
                                        m95Var = m95Var4;
                                        vbhVar2 = vbhVar5;
                                        f7 = f42;
                                        rt6Var4 = rt6Var6;
                                    }
                                    rt6 rt6Var7 = rt6Var2;
                                    if (rt6Var7 != null) {
                                        float f49 = z6 ? -1.0f : f7;
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) / Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L));
                                        if (fFloatValue9 < f4 || fFloatValue9 >= 22.0f) {
                                            f12 = f7;
                                            dm2Var5 = dm2Var6;
                                        } else {
                                            ArrayList arrayList7 = new ArrayList();
                                            int i32 = 0;
                                            while (true) {
                                                float f50 = i32;
                                                float f51 = (0.06f * f50) + f4;
                                                if (f51 > 3.6f || f51 > fFloatValue9) {
                                                    break;
                                                }
                                                float f52 = fFloatValue9 - f51;
                                                if (f52 < 0.75f) {
                                                    float f53 = f52 / 0.75f;
                                                    e95 e95VarF = ihk.f(f51);
                                                    float f54 = ((((long) i32) * 2654435761L) & 65535) / 65535.0f;
                                                    boolean z15 = i32 % 3 != 0;
                                                    arrayList7.add(new j95(e95VarF.a - 0.27f, (0.03f * f53) + (0.05f * fIntBitsToFloat6) + e95VarF.b, cg5.a(f53, f4, f7, (f54 * 6.0f) + 4.0f) * (z15 ? 1.5f : f7), (float) Math.pow(f7 - f53, 1.2999999523162842d), (f52 * 60.0f) + (f50 * 37.0f), z15, 0.9f, 0L));
                                                }
                                                i32++;
                                                dm2Var6 = dm2Var6;
                                                f7 = f7;
                                            }
                                            f12 = f7;
                                            dm2Var5 = dm2Var6;
                                            ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList7, i20));
                                            int size4 = arrayList7.size();
                                            int i33 = 0;
                                            while (i33 < size4) {
                                                Object obj8 = arrayList7.get(i33);
                                                i33++;
                                                j95 j95Var2 = (j95) obj8;
                                                arrayList8.add(j95.a(j95Var2, j95Var2.d * f4));
                                            }
                                            list5 = arrayList8;
                                        }
                                        for (j95 j95Var3 : list5) {
                                            float fIntBitsToFloat7 = Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) * (z6 ? f12 - j95Var3.a : j95Var3.a);
                                            float f55 = j95Var3.b;
                                            float f56 = j95Var3.g;
                                            long j9 = j95Var3.h;
                                            float f57 = j95Var3.c;
                                            float fIntBitsToFloat8 = f55 * Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L));
                                            if (j95Var3.f) {
                                                f14 = f49;
                                            } else {
                                                float f58 = f49;
                                                rt6 rt6Var8 = rt6Var3;
                                                if (rt6Var8 == null) {
                                                    f14 = f58;
                                                } else {
                                                    w95.c(ph4Var2, rt6Var8, fIntBitsToFloat7, fIntBitsToFloat8, ph4Var2.y0(f57 + f6), j95Var3.e, j95Var3.d, vbhVar2.b(f56, j9));
                                                    f15 = f58;
                                                    ph4Var = ph4Var2;
                                                }
                                                rt6Var7 = rt6Var7;
                                                f12 = f12;
                                                ph4Var2 = ph4Var;
                                                vbhVar2 = vbhVar2;
                                                f49 = f15;
                                            }
                                            ph4Var = ph4Var2;
                                            f15 = f14;
                                            w95.b(ph4Var, fIntBitsToFloat7, fIntBitsToFloat8, ph4Var2.y0(f57 + f6), vbhVar2.a(f56, j9), j95Var3.d);
                                            rt6Var7 = rt6Var7;
                                            f12 = f12;
                                            ph4Var2 = ph4Var;
                                            vbhVar2 = vbhVar2;
                                            f49 = f15;
                                        }
                                        ph4 ph4Var5 = ph4Var2;
                                        float f59 = f49;
                                        float f60 = f12;
                                        rt6 rt6Var9 = rt6Var7;
                                        e95 e95VarF2 = (fFloatValue9 < f4 || fFloatValue9 > 3.6f || fFloatValue9 >= 22.0f) ? null : ihk.f(fFloatValue9);
                                        if (e95VarF2 != null) {
                                            float fIntBitsToFloat9 = Float.intBitsToFloat((int) (ph4Var5.i() >> 32)) * 0.66f;
                                            Bitmap bitmap = ((hv) rt6Var9).a;
                                            float height = (bitmap.getHeight() * fIntBitsToFloat9) / bitmap.getWidth();
                                            float f61 = e95VarF2.a;
                                            if (z6) {
                                                f61 = f60 - f61;
                                            }
                                            float fIntBitsToFloat10 = Float.intBitsToFloat((int) (ph4Var5.i() >> 32)) * f61;
                                            float f62 = fIntBitsToFloat9 / 2.0f;
                                            float f63 = fIntBitsToFloat10 - f62;
                                            float f64 = height / 2.0f;
                                            float fIntBitsToFloat11 = (Float.intBitsToFloat((int) (ph4Var5.i() & 4294967295L)) * e95VarF2.b) - f64;
                                            ((p26) ph4Var5.E0().t).E(f63, fIntBitsToFloat11);
                                            try {
                                                float f65 = e95VarF2.c * f59;
                                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f62)) << 32) | (((long) Float.floatToRawIntBits(f64)) & 4294967295L);
                                                ai2 ai2VarE0 = ph4Var5.E0();
                                                long jO = ai2VarE0.O();
                                                ai2VarE0.H().j();
                                                try {
                                                    ((p26) ai2VarE0.t).z(f65, jFloatToRawIntBits);
                                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f62)) << 32) | (((long) Float.floatToRawIntBits(f64)) & 4294967295L);
                                                    try {
                                                        ai2 ai2VarE1 = ph4Var5.E0();
                                                        long jO2 = ai2VarE1.O();
                                                        ai2VarE1.H().j();
                                                        try {
                                                            try {
                                                                ((p26) ai2VarE1.t).A(f59, 1.0f, jFloatToRawIntBits2);
                                                                j7 = jO2;
                                                                try {
                                                                    ph4.t(ph4Var5, rt6Var9, 0L, (((long) ul8.R(fIntBitsToFloat9)) << 32) | (((long) ul8.R(height)) & 4294967295L), 0.76f, dm2Var5, 0, 846);
                                                                    ph4Var2 = ph4Var5;
                                                                    try {
                                                                        ai2VarE1.H().q();
                                                                        ai2VarE1.j0(j7);
                                                                        try {
                                                                            ai2VarE0.H().q();
                                                                            ai2VarE0.j0(jO);
                                                                            ((p26) ph4Var2.E0().t).E(-f63, -fIntBitsToFloat11);
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            f13 = f63;
                                                                            ((p26) ph4Var2.E0().t).E(-f13, -fIntBitsToFloat11);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        f13 = f63;
                                                                        jO = jO;
                                                                        try {
                                                                            ai2VarE0.H().q();
                                                                            ai2VarE0.j0(jO);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ((p26) ph4Var2.E0().t).E(-f13, -fIntBitsToFloat11);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f13 = f63;
                                                                    ph4Var2 = ph4Var5;
                                                                    jO = jO;
                                                                    try {
                                                                        ai2VarE1.H().q();
                                                                        ai2VarE1.j0(j7);
                                                                        throw th;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        ai2VarE0.H().q();
                                                                        ai2VarE0.j0(jO);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                jO = jO;
                                                                ph4Var2 = ph4Var5;
                                                                f13 = f63;
                                                                j7 = jO2;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            ph4Var2 = ph4Var5;
                                                            f13 = f63;
                                                            j7 = jO2;
                                                            jO = jO;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        ph4Var2 = ph4Var5;
                                                        f13 = f63;
                                                        ai2VarE0.H().q();
                                                        ai2VarE0.j0(jO);
                                                        throw th;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    ph4Var2 = ph4Var5;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                ph4Var2 = ph4Var5;
                                                f13 = f63;
                                            }
                                        } else {
                                            ph4Var2 = ph4Var5;
                                        }
                                    }
                                    if (z5) {
                                        long jH = d4bVar.h();
                                        ListIterator listIterator = t95Var.b.listIterator();
                                        while (true) {
                                            r5g r5gVar = (r5g) listIterator;
                                            if (!r5gVar.hasNext()) {
                                                break;
                                            }
                                            s95 s95Var = (s95) r5gVar.next();
                                            long j10 = s95Var.b;
                                            long j11 = s95Var.a;
                                            if (j10 != Long.MIN_VALUE) {
                                                float f66 = (jH - j10) / 1.0E9f;
                                                float f67 = f66 < f6 ? f6 : f66;
                                                if (f67 < f6 || f67 > 0.35f) {
                                                    f11 = 1.0f;
                                                    o95Var = null;
                                                } else {
                                                    f11 = 1.0f;
                                                    float f68 = 1.0f - (f67 / 0.35f);
                                                    o95Var = new o95((1.0f - ((float) Math.pow(f68, 3.0d))) * 30.0f, f68 * 0.5f);
                                                }
                                                if (o95Var != null) {
                                                    ph4.X0(ph4Var2, wl2.c(o95Var.b, j3), ph4Var2.y0(o95Var.a + f6), s95Var.a, 0.0f, new gdg(ph4Var2.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                                                }
                                                ArrayList arrayList9 = s95Var.c;
                                                int size5 = arrayList9.size();
                                                int i34 = 0;
                                                int i35 = 0;
                                                while (i35 < size5) {
                                                    Object obj9 = arrayList9.get(i35);
                                                    int i36 = i35 + 1;
                                                    int i37 = i34 + 1;
                                                    if (i34 < 0) {
                                                        bn1.b0();
                                                        throw null;
                                                    }
                                                    r95 r95Var = (r95) obj9;
                                                    r95Var.getClass();
                                                    float f69 = r95Var.b;
                                                    float f70 = r95Var.a;
                                                    float f71 = f67 < f6 ? f6 : f67;
                                                    float f72 = f11;
                                                    ArrayList arrayList10 = arrayList9;
                                                    float fExp = (f72 - ((float) Math.exp((-1.6f) * f71))) / 1.6f;
                                                    float f73 = m95Var == m95.t ? -220.0f : 520.0f;
                                                    m95 m95Var5 = m95Var;
                                                    float fT3 = zsk.t(f71 / 0.9f, 0.0f, f72);
                                                    double d = f70;
                                                    float fCos = ((float) Math.cos(d)) * f69 * fExp;
                                                    float fSin = (f73 * 0.5f * f71 * f71) + (((float) Math.sin(d)) * f69 * fExp);
                                                    float f74 = f71;
                                                    float f75 = 1.0f - fT3;
                                                    float f76 = r95Var.d * f74;
                                                    float fA = cg5.a(fT3, 0.4f, 1.0f, Math.min(1.0f, f74 / f5));
                                                    boolean z16 = z7 && i34 % 3 == 2;
                                                    float fY1 = ph4Var2.y0(fCos + 0.0f) + Float.intBitsToFloat((int) (j11 >> 32));
                                                    int i38 = size5;
                                                    rt6 rt6Var10 = rt6Var4;
                                                    w95.c(ph4Var2, rt6Var10, fY1, ph4Var2.y0(fSin + 0.0f) + Float.intBitsToFloat((int) (j11 & 4294967295L)), ph4Var2.y0(r95Var.c + 0.0f) * fA, f76, f75, z16 ? dm2Var3 : dm2Var2);
                                                    rt6Var4 = rt6Var10;
                                                    i35 = i36;
                                                    i34 = i37;
                                                    arrayList9 = arrayList10;
                                                    f6 = 0.0f;
                                                    f11 = 1.0f;
                                                    size5 = i38;
                                                    m95Var = m95Var5;
                                                }
                                                m95Var = m95Var;
                                                f6 = f6;
                                            } else {
                                                jH = jH;
                                                listIterator = listIterator;
                                            }
                                            rt6Var4 = rt6Var4;
                                            listIterator = listIterator;
                                            jH = jH;
                                        }
                                    }
                                }
                            }
                            return woi.a;
                        }
                    };
                    uu5 uu5Var5 = uu5Var;
                    uu5Var5.t0(obj4);
                    objT13 = obj4;
                    uu5Var3 = uu5Var5;
                } else {
                    uu5Var3 = uu5Var4;
                }
                bn1.a(sr9VarA, (gt5) objT13, uu5Var3, 0);
                uu5Var2 = uu5Var3;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var4.b0();
        uu5Var2 = uu5Var4;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5(t95Var, ia5Var, sr9Var, i, b2) { // from class: u95
                public final /* synthetic */ byte q;
                public final /* synthetic */ t95 t;
                public final /* synthetic */ ia5 u;
                public final /* synthetic */ sr9 v;

                {
                    this.q = b2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    byte b3 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var2 = this.v;
                    ia5 ia5Var2 = this.u;
                    t95 t95Var2 = this.t;
                    uu5 uu5Var6 = (uu5) obj5;
                    ((Integer) obj6).getClass();
                    switch (b3) {
                        case 0:
                            w95.a(t95Var2, ia5Var2, sr9Var2, uu5Var6, nal.K(393));
                            break;
                        default:
                            w95.a(t95Var2, ia5Var2, sr9Var2, uu5Var6, nal.K(393));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void b(ph4 ph4Var, float f, float f2, float f3, long j, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        float f5 = f3 * 0.6f;
        ph4.C0(ph4Var, new xpc(bn1.O(new wl2(wl2.c(f4 * 0.9f, j)), new wl2(0L)), null, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), f5), f5, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), null, 120);
    }

    public static final void c(ph4 ph4Var, rt6 rt6Var, float f, float f2, float f3, float f4, float f5, dm2 dm2Var) {
        rt6Var.getClass();
        if (f5 <= 0.0f || f3 < 1.0f) {
            return;
        }
        int iR = ul8.R(f3);
        if (iR < 1) {
            iR = 1;
        }
        float f6 = f3 / 2.0f;
        float f7 = f - f6;
        float f8 = f2 - f6;
        ((p26) ph4Var.E0().t).E(f7, f8);
        try {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
            ai2 ai2VarE0 = ph4Var.E0();
            long jO = ai2VarE0.O();
            ai2VarE0.H().j();
            try {
                ((p26) ai2VarE0.t).z(f4, jFloatToRawIntBits);
                long j = iR;
                ph4.t(ph4Var, rt6Var, 0L, (j << 32) | (j & 4294967295L), f5, dm2Var, 0, 846);
                ai2VarE0.H().q();
                ai2VarE0.j0(jO);
                ((p26) ph4Var.E0().t).E(-f7, -f8);
            } catch (Throwable th) {
                ai2VarE0.H().q();
                ai2VarE0.j0(jO);
                throw th;
            }
        } catch (Throwable th2) {
            ((p26) ph4Var.E0().t).E(-f7, -f8);
            throw th2;
        }
    }

    public static final int d(v85 v85Var) {
        v85Var.getClass();
        int iOrdinal = v85Var.ordinal();
        if (iOrdinal == 0) {
            return R.drawable.festive_flake;
        }
        if (iOrdinal == 1) {
            return R.drawable.festive_spark;
        }
        if (iOrdinal == 2) {
            return R.drawable.festive_lamp;
        }
        if (iOrdinal == 3) {
            return R.drawable.festive_sleigh;
        }
        qp3.c();
        return 0;
    }

    public static final zk4 e() {
        return a;
    }
}
