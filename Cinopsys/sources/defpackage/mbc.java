package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mbc {
    public static final x3g a = ayc.e0(0.8f, 800.0f, null, 4);
    public static final x3g b = ayc.e0(0.8f, 380.0f, null, 4);
    public static final float c = 3.0f;

    public static final void a(int i, mzf mzfVar, lqd lqdVar, uu5 uu5Var, int i2) {
        uu5Var.k0(819807177);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(lqdVar) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            w04 w04Var = (w04) uu5Var.k(x13.e);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            boolean z = uu5Var.k(x13.j) == eh7.t;
            Integer numValueOf = Integer.valueOf(i);
            Object obj2 = mzfVar.get(Integer.valueOf(i));
            boolean zG = ((i3 & 14) == 4) | uu5Var.g(w04Var) | ((i3 & 896) == 256) | uu5Var.h(z) | uu5Var.i(hc3Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                Object kybVar = new kyb(mzfVar, i, w04Var, lqdVar, z, hc3Var, null, (byte) 1);
                uu5Var.t0(kybVar);
                objT2 = kybVar;
            }
            jn4.i(numValueOf, obj2, (ut5) objT2, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(i, (Object) mzfVar, (Object) lqdVar, i2, (byte) 17);
        }
    }

    public static final void b(v58 v58Var, gt5 gt5Var, sr9 sr9Var, List list, int i, float f, uu5 uu5Var, int i2) {
        v58Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1639477224);
        int i3 = i2 | (uu5Var.e(v58Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(list) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.d(f) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i4 = i3 << 3;
            int i5 = ((i3 >> 9) & 14) | (i4 & 112) | (i4 & 896);
            int i6 = i3 << 6;
            d(list, v58Var, gt5Var, new np6((byte) 15), sr9Var, i, f, 0.0f, 0.0f, uu5Var, i5 | 24576 | (3670016 & i6) | (i6 & 29360128), 800);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12(v58Var, gt5Var, sr9Var, list, i, f, i2, (byte) 5);
        }
    }

    public static final void c(a1a a1aVar, gt5 gt5Var, sr9 sr9Var, List list, int i, float f, uu5 uu5Var, int i2) {
        a1aVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(890870056);
        int i3 = i2 | (uu5Var.e(a1aVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(list) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.d(f) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i4 = i3 << 3;
            int i5 = ((i3 >> 9) & 14) | (i4 & 112) | (i4 & 896);
            int i6 = i3 << 6;
            d(list, a1aVar, gt5Var, new np6((byte) 13), sr9Var, i, f, 0.0f, 0.0f, uu5Var, i5 | 24576 | (3670016 & i6) | (i6 & 29360128), 800);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12(a1aVar, gt5Var, sr9Var, list, i, f, i2, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:118:0x0155  */
    /* JADX WARN: Code duplicated, block: B:121:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x0193  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01de  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x0208  */
    /* JADX WARN: Code duplicated, block: B:147:0x021d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0237  */
    /* JADX WARN: Code duplicated, block: B:151:0x0240  */
    /* JADX WARN: Code duplicated, block: B:154:0x026c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0273  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:160:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:163:0x0331  */
    /* JADX WARN: Code duplicated, block: B:165:0x0335  */
    /* JADX WARN: Code duplicated, block: B:166:0x0342  */
    /* JADX WARN: Code duplicated, block: B:169:0x0358  */
    /* JADX WARN: Code duplicated, block: B:173:0x0391  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:182:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:185:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:188:0x0413  */
    /* JADX WARN: Code duplicated, block: B:193:0x041f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0425  */
    /* JADX WARN: Code duplicated, block: B:199:0x043a  */
    /* JADX WARN: Code duplicated, block: B:202:0x044e  */
    /* JADX WARN: Code duplicated, block: B:203:0x045d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0475  */
    /* JADX WARN: Code duplicated, block: B:207:0x047a  */
    /* JADX WARN: Code duplicated, block: B:210:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:215:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:218:0x0536  */
    /* JADX WARN: Code duplicated, block: B:219:0x053a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0554  */
    /* JADX WARN: Code duplicated, block: B:225:0x055c  */
    /* JADX WARN: Code duplicated, block: B:227:0x0577  */
    /* JADX WARN: Code duplicated, block: B:228:0x0579  */
    /* JADX WARN: Code duplicated, block: B:232:0x0586  */
    /* JADX WARN: Code duplicated, block: B:235:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:236:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:241:0x05be  */
    /* JADX WARN: Code duplicated, block: B:246:0x0602 A[LOOP:2: B:186:0x03fc->B:246:0x0602, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x060c  */
    /* JADX WARN: Code duplicated, block: B:250:0x061f  */
    /* JADX WARN: Code duplicated, block: B:252:0x03da A[EDGE_INSN: B:252:0x03da->B:180:0x03da BREAK  A[LOOP:0: B:171:0x038a->B:179:0x03d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x03d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x05ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x041b A[EDGE_INSN: B:259:0x041b->B:191:0x041b BREAK  A[LOOP:2: B:186:0x03fc->B:246:0x0602], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5 A[PHI: r18
      0x00f5: PHI (r18v1 int) = (r18v0 int), (r18v6 int), (r18v7 int) binds: [B:80:0x00e2, B:86:0x00f3, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(final List list, final Object obj, final gt5 gt5Var, vt5 vt5Var, sr9 sr9Var, int i, float f, float f2, float f3, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        int i10;
        int i11;
        int i12;
        boolean z;
        vt5 vt5Var2;
        uu5 uu5Var2;
        final float f5;
        final sr9 sr9Var3;
        final int i13;
        final float f6;
        final float f7;
        f0d f0dVarW;
        int i14;
        pr9 pr9Var;
        float f8;
        float f9;
        float f10;
        int i15;
        float f11;
        int i16;
        int iIndexOf;
        lqd lqdVarA0;
        final long j;
        Object objT;
        jy1 jy1Var;
        mzf mzfVar;
        float f12;
        Object objT2;
        e4a e4aVar;
        e4a e4aVarN;
        boolean zG;
        Object objT3;
        Integer num;
        int iIntValue;
        Integer num2;
        float fIntValue;
        boolean z2;
        k3b k3bVarI;
        Throwable th;
        x3g x3gVarE0;
        Throwable th2;
        zz zzVarA;
        x3g x3gVarE1;
        zz zzVarA2;
        boolean zBooleanValue;
        jy1 jy1Var2;
        zz zzVarB;
        zz zzVarB2;
        k3b k3bVar;
        final float f13;
        final float f14;
        Object objT4;
        c4b c4bVar;
        float f15;
        int i17;
        ArrayList arrayList;
        Iterator it;
        t47 t47Var;
        Iterator it2;
        Object next;
        float fFloatValue;
        Object next2;
        Iterator it3;
        float fFloatValue2;
        k3b k3bVar2;
        Object obj2;
        boolean zG2;
        Object objT5;
        byte b2;
        Object objT6;
        lqd lqdVar;
        sr9 sr9VarE;
        boolean z3;
        za7 za7Var;
        boolean zD;
        Object objT7;
        boolean z4;
        Iterator itP;
        int i18;
        Object next3;
        int i19;
        boolean z5;
        boolean zE;
        Object objT8;
        boolean z6;
        boolean zI;
        Object objT9;
        e4a e4aVar2;
        jy1 jy1Var3;
        int iNextInt;
        k3b k3bVar3;
        Object k3bVar4;
        float fFloatValue3;
        int size;
        k3b k3bVarI2;
        Object obj3;
        k3b k3bVarI3;
        list.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1894539826);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.i(vt5Var) ? 2048 : 1024;
        }
        int i20 = i3 & 16;
        if (i20 == 0) {
            if ((i2 & 24576) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 16384 : 8192;
            }
            i5 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i6 = i;
                    int i21 = uu5Var.e(i6) ? 1048576 : 524288;
                    i5 |= i21;
                } else {
                    i6 = i;
                }
                i5 |= i21;
            } else {
                i6 = i;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i5 |= 12582912;
            } else if ((12582912 & i2) == 0) {
                if (uu5Var.d(f)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i5 |= 100663296;
                f4 = f2;
            } else {
                f4 = f2;
                if ((i2 & 100663296) == 0) {
                    if (uu5Var.d(f4)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i5 |= i10;
                }
            }
            i11 = i3 & 512;
            i12 = 805306368;
            if (i11 != 0) {
                i5 |= i12;
            } else if ((i2 & 805306368) == 0) {
                if (uu5Var.d(f3)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i5 |= i12;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                uu5Var.d0();
                i14 = i2 & 1;
                pr9Var = pr9.q;
                if (i14 != 0 || uu5Var.D()) {
                    if (i20 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if ((i3 & 64) != 0) {
                        iIndexOf = list.indexOf(obj);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        i5 &= -3670017;
                        i6 = iIndexOf;
                    }
                    if (i7 != 0) {
                        f8 = 0.0f;
                    } else {
                        f8 = f;
                    }
                    if (i9 != 0) {
                        f9 = 16.0f;
                    } else {
                        f9 = f4;
                    }
                    if (i11 != 0) {
                        i15 = i5;
                        f11 = f9;
                        i16 = i6;
                        f10 = 0.0f;
                    } else {
                        f10 = f3;
                        i15 = i5;
                        f11 = f9;
                        i16 = i6;
                    }
                } else {
                    uu5Var.b0();
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    f8 = f;
                    i15 = i5;
                    i16 = i6;
                    f11 = f4;
                    f10 = f3;
                }
                uu5Var.s();
                lqdVarA0 = bf3.a0(uu5Var);
                j = ((pl8) uu5Var.k(sl8.a)).a.a;
                objT = uu5Var.T();
                float f16 = f11;
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new mzf();
                    uu5Var.t0(objT);
                }
                mzfVar = (mzf) objT;
                float f17 = f8;
                f12 = i16 + f17;
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = tl8.B(null);
                    uu5Var.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                e4aVarN = tl8.N(Float.valueOf(f12), uu5Var);
                Object value = e4aVar.getValue();
                zG = uu5Var.g(e4aVarN);
                objT3 = uu5Var.T();
                if (zG || objT3 == jy1Var) {
                    objT3 = new s2b(e4aVar, e4aVarN, null);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, value);
                num = (Integer) e4aVar.getValue();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i16;
                }
                num2 = (Integer) e4aVar.getValue();
                if (num2 != null) {
                    fIntValue = num2.intValue();
                } else {
                    fIntValue = f12;
                }
                if (((Integer) e4aVar.getValue()) == null || f17 == 0.0f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                a(iIntValue, mzfVar, lqdVarA0, uu5Var, 48);
                k3bVarI = i(fIntValue, mzfVar, list.size() - 1);
                if (k3bVarI == null) {
                    k3bVarI = new k3b(new cf4(0.0f), new cf4(0.0f));
                }
                float f18 = ((cf4) k3bVarI.q).q;
                float f19 = ((cf4) k3bVarI.t).q;
                float f20 = f10;
                if (z2) {
                    th = null;
                    x3gVarE0 = ayc.e0(0.0f, 10000.0f, null, 5);
                } else {
                    th = null;
                    x3gVarE0 = ayc.e0(0.9f, 700.0f, null, 4);
                }
                th2 = th;
                sr9 sr9Var4 = sr9Var2;
                float f21 = fIntValue;
                zzVarA = b00.a(f18, x3gVarE0, "indicatorOffset", uu5Var, 384, 8);
                if (z2) {
                    x3gVarE1 = ayc.e0(0.0f, 10000.0f, th2, 5);
                } else {
                    x3gVarE1 = ayc.e0(0.9f, 700.0f, th2, 4);
                }
                zzVarA2 = b00.a(f19, x3gVarE1, "indicatorWidth", uu5Var, 384, 8);
                zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
                jy1Var2 = jy1Var;
                zzVarB = b00.b(f21, a, "wormEnd", null, uu5Var, 3120, 20);
                zzVarB2 = b00.b(f21, b, "wormEnd", null, uu5Var, 3120, 20);
                uu5Var2 = uu5Var;
                if (zBooleanValue) {
                    float fFloatValue4 = ((Number) zzVarB.getValue()).floatValue();
                    fFloatValue3 = ((Number) zzVarB2.getValue()).floatValue();
                    size = list.size() - 1;
                    k3bVarI2 = i(fFloatValue4, mzfVar, size);
                    if (k3bVarI2 != null) {
                        obj3 = k3bVarI2.q;
                        k3bVarI3 = i(fFloatValue3, mzfVar, size);
                        if (k3bVarI3 != null) {
                            Object obj4 = k3bVarI3.q;
                            cf4 cf4Var = (cf4) pv2.n0((Comparable) obj3, (Comparable) obj4);
                            k3bVar = new k3b(cf4Var, new cf4((((cf4) pv2.m0(new cf4((((cf4) obj3).q + ((cf4) k3bVarI2.t).q) + 0.0f), new cf4((((cf4) obj4).q + ((cf4) k3bVarI3.t).q) + 0.0f))).q - cf4Var.q) + 0.0f));
                        } else {
                            k3bVar = th2;
                        }
                    } else {
                        k3bVar = th2;
                    }
                } else {
                    k3bVar = th2;
                }
                if (k3bVar != 0) {
                    f13 = ((cf4) k3bVar.q).q;
                    f14 = ((cf4) k3bVar.t).q;
                } else {
                    f13 = ((cf4) zzVarA.getValue()).q;
                    f14 = ((cf4) zzVarA2.getValue()).q;
                }
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var2) {
                    objT4 = new c4b(iIntValue);
                    uu5Var2.t0(objT4);
                }
                c4bVar = (c4b) objT4;
                f15 = (f14 / 2.0f) + 0.0f + f13 + 0.0f;
                i17 = i15;
                u47 u47Var = new u47(0, list.size() - 1, 1);
                arrayList = new ArrayList();
                it = u47Var.iterator();
                while (true) {
                    t47Var = (t47) it;
                    if (t47Var.u) {
                        break;
                    }
                    iNextInt = t47Var.nextInt();
                    k3bVar3 = (k3b) mzfVar.get(Integer.valueOf(iNextInt));
                    if (k3bVar3 != null) {
                        k3bVar4 = new k3b(Integer.valueOf(iNextInt), Float.valueOf(Math.abs((((((((cf4) k3bVar3.t).q / 2.0f) + 0.0f) + ((cf4) k3bVar3.q).q) + 0.0f) - f15) + 0.0f)));
                    } else {
                        k3bVar4 = th2;
                    }
                    if (k3bVar4 != null) {
                        arrayList.add(k3bVar4);
                    }
                    it = it;
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        fFloatValue = ((Number) ((k3b) next).t).floatValue();
                        while (true) {
                            next2 = it2.next();
                            it3 = it2;
                            fFloatValue2 = ((Number) ((k3b) next2).t).floatValue();
                            if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                                fFloatValue = fFloatValue2;
                                next = next2;
                            }
                            if (!it3.hasNext()) {
                                break;
                            }
                            mzfVar = mzfVar;
                            e4aVar = e4aVar;
                            it2 = it3;
                        }
                    }
                } else {
                    next = th2;
                }
                k3bVar2 = (k3b) next;
                if (k3bVar2 != null) {
                    obj2 = (Integer) k3bVar2.q;
                } else {
                    obj2 = th2;
                }
                zG2 = uu5Var2.g(obj2) | uu5Var2.e(iIntValue);
                objT5 = uu5Var2.T();
                if (!zG2 || objT5 == jy1Var2) {
                    b2 = 1;
                    objT5 = new mm6(obj2, iIntValue, c4bVar, b2);
                    uu5Var2.t0(objT5);
                } else {
                    b2 = 1;
                }
                jn4.p((et5) objT5, uu5Var2);
                objT6 = uu5Var2.T();
                if (objT6 == jy1Var2) {
                    lqdVar = lqdVarA0;
                    objT6 = gzf.a(new e35(lqdVar, b2));
                    uu5Var2.t0(objT6);
                } else {
                    lqdVar = lqdVarA0;
                }
                sr9 sr9VarH0 = leg.H0(sr9Var4, f16, 0.0f, 2);
                if (((Boolean) ((d5g) objT6).getValue()).booleanValue()) {
                    sr9VarE = zr4.E(pr9Var, lqdVar);
                } else {
                    sr9VarE = pr9Var;
                }
                sr9 sr9VarK = sr9VarH0.K(sr9VarE);
                wa9 wa9VarC = tn1.c(xe8.x, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
                u03.d.getClass();
                uu5Var2.m0();
                z3 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z3) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, wa9VarC);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                sr9 sr9VarC0 = bf3.c0(pr9Var, lqdVar, false);
                zD = uu5Var2.d(f14) | uu5Var2.f(j) | uu5Var2.d(f13);
                objT7 = uu5Var2.T();
                if (zD || objT7 == jy1Var2) {
                    objT7 = new gt5() { // from class: gbc
                        @Override // defpackage.gt5
                        public final Object j(Object obj5) {
                            ei7 ei7Var = (ei7) obj5;
                            ei7Var.getClass();
                            ei7Var.a();
                            float f22 = f14;
                            if (cf4.b(f22, 0.0f) > 0) {
                                float fY0 = ei7Var.y0(f13);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (ei7Var.q.i() & 4294967295L));
                                float f23 = mbc.c;
                                float fY1 = fIntBitsToFloat - ei7Var.y0(f23);
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
                                float fY2 = ei7Var.y0(f22);
                                float fY3 = ei7Var.y0(f23);
                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY3)) & 4294967295L);
                                float fY4 = ei7Var.y0(f23) / 2.0f;
                                ph4.H(ei7Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fY4)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), null, 0.0f, 240);
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2.t0(objT7);
                }
                sr9 sr9VarJ0 = leg.J0(bv3.t(sr9VarC0, (gt5) objT7), 0.0f, 0.0f, f20, 0.0f, 11);
                z4 = true;
                xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                itP = b3.p(uu5Var2, sr9VarF1, e00Var4, -115384616, list);
                i18 = 0;
                while (itP.hasNext()) {
                    next3 = itP.next();
                    i19 = i18 + 1;
                    if (i18 >= 0) {
                        bn1.b0();
                        throw th2;
                    }
                    String str = (String) vt5Var.g(next3, uu5Var2, Integer.valueOf(((i17 >> 3) & 8) | ((i17 >> 6) & 112)));
                    if (i18 == c4bVar.h()) {
                        z5 = z4;
                    } else {
                        z5 = false;
                    }
                    zE = uu5Var2.e(i18);
                    objT8 = uu5Var2.T();
                    if (zE || objT8 == jy1Var2) {
                        objT8 = new xk((Object) mzfVar, i18, (byte) 5);
                        uu5Var2.t0(objT8);
                    }
                    ut5 ut5Var = (ut5) objT8;
                    boolean zG3 = uu5Var2.g(e4aVar) | uu5Var2.e(i18);
                    mzf mzfVar2 = mzfVar;
                    if ((i17 & 896) == 256) {
                        z6 = z4;
                    } else {
                        z6 = false;
                    }
                    zI = zG3 | z6 | uu5Var2.i(next3);
                    objT9 = uu5Var2.T();
                    if (!zI || objT9 == jy1Var2) {
                        e4aVar2 = e4aVar;
                        jy1Var3 = jy1Var2;
                        rz4 rz4Var = new rz4((byte) 2, i18, (qt5) gt5Var, next3, (Object) e4aVar2);
                        uu5Var2.t0(rz4Var);
                        objT9 = rz4Var;
                    } else {
                        e4aVar2 = e4aVar;
                        jy1Var3 = jy1Var2;
                    }
                    g(str, z5, zBooleanValue, ut5Var, (et5) objT9, uu5Var, 0);
                    mzfVar = mzfVar2;
                    z4 = z4;
                    uu5Var2 = uu5Var;
                    i18 = i19;
                    e4aVar = e4aVar2;
                    jy1Var2 = jy1Var3;
                }
                vt5Var2 = vt5Var;
                boolean z7 = z4;
                lra.x(uu5Var2, false, z7, z7);
                f6 = f17;
                i13 = i16;
                f5 = f16;
                f7 = f20;
                sr9Var3 = sr9Var4;
            } else {
                vt5Var2 = vt5Var;
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                f5 = f2;
                sr9Var3 = sr9Var2;
                i13 = i6;
                f6 = f;
                f7 = f3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final vt5 vt5Var3 = vt5Var2;
                f0dVarW.d = new ut5() { // from class: hbc
                    @Override // defpackage.ut5
                    public final Object p(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        mbc.d(list, obj, gt5Var, vt5Var3, sr9Var3, i13, f6, f5, f7, (uu5) obj5, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        sr9Var2 = sr9Var;
        i5 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                i6 = i;
                if (uu5Var.e(i6)) {
                }
                i5 |= i21;
            } else {
                i6 = i;
            }
            i5 |= i21;
        } else {
            i6 = i;
        }
        i7 = i3 & 128;
        if (i7 != 0) {
            i5 |= 12582912;
        } else if ((12582912 & i2) == 0) {
            if (uu5Var.d(f)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i5 |= i8;
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i5 |= 100663296;
            f4 = f2;
        } else {
            f4 = f2;
            if ((i2 & 100663296) == 0) {
                if (uu5Var.d(f4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i5 |= i10;
            }
        }
        i11 = i3 & 512;
        i12 = 805306368;
        if (i11 != 0) {
            i5 |= i12;
        } else if ((i2 & 805306368) == 0) {
            if (uu5Var.d(f3)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i5 |= i12;
        }
        if ((i5 & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            uu5Var.d0();
            i14 = i2 & 1;
            pr9Var = pr9.q;
            if (i14 != 0) {
                if (i20 != 0) {
                    sr9Var2 = pr9Var;
                }
                if ((i3 & 64) != 0) {
                    iIndexOf = list.indexOf(obj);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    i5 &= -3670017;
                    i6 = iIndexOf;
                }
                if (i7 != 0) {
                    f8 = 0.0f;
                } else {
                    f8 = f;
                }
                if (i9 != 0) {
                    f9 = 16.0f;
                } else {
                    f9 = f4;
                }
                if (i11 != 0) {
                    i15 = i5;
                    f11 = f9;
                    i16 = i6;
                    f10 = 0.0f;
                } else {
                    f10 = f3;
                    i15 = i5;
                    f11 = f9;
                    i16 = i6;
                }
            } else {
                if (i20 != 0) {
                    sr9Var2 = pr9Var;
                }
                if ((i3 & 64) != 0) {
                    iIndexOf = list.indexOf(obj);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    i5 &= -3670017;
                    i6 = iIndexOf;
                }
                if (i7 != 0) {
                    f8 = 0.0f;
                } else {
                    f8 = f;
                }
                if (i9 != 0) {
                    f9 = 16.0f;
                } else {
                    f9 = f4;
                }
                if (i11 != 0) {
                    i15 = i5;
                    f11 = f9;
                    i16 = i6;
                    f10 = 0.0f;
                } else {
                    f10 = f3;
                    i15 = i5;
                    f11 = f9;
                    i16 = i6;
                }
            }
            uu5Var.s();
            lqdVarA0 = bf3.a0(uu5Var);
            j = ((pl8) uu5Var.k(sl8.a)).a.a;
            objT = uu5Var.T();
            float f110 = f11;
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new mzf();
                uu5Var.t0(objT);
            }
            mzfVar = (mzf) objT;
            float f111 = f8;
            f12 = i16 + f111;
            objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(null);
                uu5Var.t0(objT2);
            }
            e4aVar = (e4a) objT2;
            e4aVarN = tl8.N(Float.valueOf(f12), uu5Var);
            Object value2 = e4aVar.getValue();
            zG = uu5Var.g(e4aVarN);
            objT3 = uu5Var.T();
            if (zG) {
                objT3 = new s2b(e4aVar, e4aVarN, null);
                uu5Var.t0(objT3);
            } else {
                objT3 = new s2b(e4aVar, e4aVarN, null);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, value2);
            num = (Integer) e4aVar.getValue();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i16;
            }
            num2 = (Integer) e4aVar.getValue();
            if (num2 != null) {
                fIntValue = num2.intValue();
            } else {
                fIntValue = f12;
            }
            if (((Integer) e4aVar.getValue()) == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            a(iIntValue, mzfVar, lqdVarA0, uu5Var, 48);
            k3bVarI = i(fIntValue, mzfVar, list.size() - 1);
            if (k3bVarI == null) {
                k3bVarI = new k3b(new cf4(0.0f), new cf4(0.0f));
            }
            float f112 = ((cf4) k3bVarI.q).q;
            float f113 = ((cf4) k3bVarI.t).q;
            float f22 = f10;
            if (z2) {
                th = null;
                x3gVarE0 = ayc.e0(0.0f, 10000.0f, null, 5);
            } else {
                th = null;
                x3gVarE0 = ayc.e0(0.9f, 700.0f, null, 4);
            }
            th2 = th;
            sr9 sr9Var5 = sr9Var2;
            float f23 = fIntValue;
            zzVarA = b00.a(f112, x3gVarE0, "indicatorOffset", uu5Var, 384, 8);
            if (z2) {
                x3gVarE1 = ayc.e0(0.0f, 10000.0f, th2, 5);
            } else {
                x3gVarE1 = ayc.e0(0.9f, 700.0f, th2, 4);
            }
            zzVarA2 = b00.a(f113, x3gVarE1, "indicatorWidth", uu5Var, 384, 8);
            zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            jy1Var2 = jy1Var;
            zzVarB = b00.b(f23, a, "wormEnd", null, uu5Var, 3120, 20);
            zzVarB2 = b00.b(f23, b, "wormEnd", null, uu5Var, 3120, 20);
            uu5Var2 = uu5Var;
            if (zBooleanValue) {
                float fFloatValue5 = ((Number) zzVarB.getValue()).floatValue();
                fFloatValue3 = ((Number) zzVarB2.getValue()).floatValue();
                size = list.size() - 1;
                k3bVarI2 = i(fFloatValue5, mzfVar, size);
                if (k3bVarI2 != null) {
                    obj3 = k3bVarI2.q;
                    k3bVarI3 = i(fFloatValue3, mzfVar, size);
                    if (k3bVarI3 != null) {
                        Object obj5 = k3bVarI3.q;
                        cf4 cf4Var2 = (cf4) pv2.n0((Comparable) obj3, (Comparable) obj5);
                        k3bVar = new k3b(cf4Var2, new cf4((((cf4) pv2.m0(new cf4((((cf4) obj3).q + ((cf4) k3bVarI2.t).q) + 0.0f), new cf4((((cf4) obj5).q + ((cf4) k3bVarI3.t).q) + 0.0f))).q - cf4Var2.q) + 0.0f));
                    } else {
                        k3bVar = th2;
                    }
                } else {
                    k3bVar = th2;
                }
            } else {
                k3bVar = th2;
            }
            if (k3bVar != 0) {
                f13 = ((cf4) k3bVar.q).q;
                f14 = ((cf4) k3bVar.t).q;
            } else {
                f13 = ((cf4) zzVarA.getValue()).q;
                f14 = ((cf4) zzVarA2.getValue()).q;
            }
            objT4 = uu5Var2.T();
            if (objT4 == jy1Var2) {
                objT4 = new c4b(iIntValue);
                uu5Var2.t0(objT4);
            }
            c4bVar = (c4b) objT4;
            f15 = (f14 / 2.0f) + 0.0f + f13 + 0.0f;
            i17 = i15;
            u47 u47Var2 = new u47(0, list.size() - 1, 1);
            arrayList = new ArrayList();
            it = u47Var2.iterator();
            while (true) {
                t47Var = (t47) it;
                if (t47Var.u) {
                    break;
                    break;
                }
                iNextInt = t47Var.nextInt();
                k3bVar3 = (k3b) mzfVar.get(Integer.valueOf(iNextInt));
                if (k3bVar3 != null) {
                    k3bVar4 = new k3b(Integer.valueOf(iNextInt), Float.valueOf(Math.abs((((((((cf4) k3bVar3.t).q / 2.0f) + 0.0f) + ((cf4) k3bVar3.q).q) + 0.0f) - f15) + 0.0f)));
                } else {
                    k3bVar4 = th2;
                }
                if (k3bVar4 != null) {
                    arrayList.add(k3bVar4);
                }
                it = it;
            }
            it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next = th2;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    fFloatValue = ((Number) ((k3b) next).t).floatValue();
                    while (true) {
                        next2 = it2.next();
                        it3 = it2;
                        fFloatValue2 = ((Number) ((k3b) next2).t).floatValue();
                        if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                            fFloatValue = fFloatValue2;
                            next = next2;
                        }
                        if (!it3.hasNext()) {
                            break;
                            break;
                        } else {
                            mzfVar = mzfVar;
                            e4aVar = e4aVar;
                            it2 = it3;
                        }
                    }
                }
            }
            k3bVar2 = (k3b) next;
            if (k3bVar2 != null) {
                obj2 = (Integer) k3bVar2.q;
            } else {
                obj2 = th2;
            }
            zG2 = uu5Var2.g(obj2) | uu5Var2.e(iIntValue);
            objT5 = uu5Var2.T();
            if (zG2) {
                b2 = 1;
                objT5 = new mm6(obj2, iIntValue, c4bVar, b2);
                uu5Var2.t0(objT5);
            } else {
                b2 = 1;
                objT5 = new mm6(obj2, iIntValue, c4bVar, b2);
                uu5Var2.t0(objT5);
            }
            jn4.p((et5) objT5, uu5Var2);
            objT6 = uu5Var2.T();
            if (objT6 == jy1Var2) {
                lqdVar = lqdVarA0;
                objT6 = gzf.a(new e35(lqdVar, b2));
                uu5Var2.t0(objT6);
            } else {
                lqdVar = lqdVarA0;
            }
            sr9 sr9VarH1 = leg.H0(sr9Var5, f110, 0.0f, 2);
            if (((Boolean) ((d5g) objT6).getValue()).booleanValue()) {
                sr9VarE = zr4.E(pr9Var, lqdVar);
            } else {
                sr9VarE = pr9Var;
            }
            sr9 sr9VarK2 = sr9VarH1.K(sr9VarE);
            wa9 wa9VarC2 = tn1.c(xe8.x, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarK2);
            u03.d.getClass();
            uu5Var2.m0();
            z3 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, wa9VarC2);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF2);
            sr9 sr9VarC1 = bf3.c0(pr9Var, lqdVar, false);
            zD = uu5Var2.d(f14) | uu5Var2.f(j) | uu5Var2.d(f13);
            objT7 = uu5Var2.T();
            if (zD) {
                objT7 = new gt5() { // from class: gbc
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        ei7 ei7Var = (ei7) obj6;
                        ei7Var.getClass();
                        ei7Var.a();
                        float f24 = f14;
                        if (cf4.b(f24, 0.0f) > 0) {
                            float fY0 = ei7Var.y0(f13);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ei7Var.q.i() & 4294967295L));
                            float f25 = mbc.c;
                            float fY1 = fIntBitsToFloat - ei7Var.y0(f25);
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
                            float fY2 = ei7Var.y0(f24);
                            float fY3 = ei7Var.y0(f25);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY3)) & 4294967295L);
                            float fY4 = ei7Var.y0(f25) / 2.0f;
                            ph4.H(ei7Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fY4)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), null, 0.0f, 240);
                        }
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT7);
            } else {
                objT7 = new gt5() { // from class: gbc
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        ei7 ei7Var = (ei7) obj6;
                        ei7Var.getClass();
                        ei7Var.a();
                        float f24 = f14;
                        if (cf4.b(f24, 0.0f) > 0) {
                            float fY0 = ei7Var.y0(f13);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ei7Var.q.i() & 4294967295L));
                            float f25 = mbc.c;
                            float fY1 = fIntBitsToFloat - ei7Var.y0(f25);
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
                            float fY2 = ei7Var.y0(f24);
                            float fY3 = ei7Var.y0(f25);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY3)) & 4294967295L);
                            float fY4 = ei7Var.y0(f25) / 2.0f;
                            ph4.H(ei7Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fY4)) << 32) | (((long) Float.floatToRawIntBits(fY4)) & 4294967295L), null, 0.0f, 240);
                        }
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT7);
            }
            sr9 sr9VarJ1 = leg.J0(bv3.t(sr9VarC1, (gt5) objT7), 0.0f, 0.0f, f22, 0.0f, 11);
            z4 = true;
            xhd xhdVarA2 = uhd.a(new ee0(24.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, xhdVarA2);
            tl8.P(e00Var6, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
            itP = b3.p(uu5Var2, sr9VarF3, e00Var8, -115384616, list);
            i18 = 0;
            while (itP.hasNext()) {
                next3 = itP.next();
                i19 = i18 + 1;
                if (i18 >= 0) {
                    bn1.b0();
                    throw th2;
                }
                String str2 = (String) vt5Var.g(next3, uu5Var2, Integer.valueOf(((i17 >> 3) & 8) | ((i17 >> 6) & 112)));
                if (i18 == c4bVar.h()) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                zE = uu5Var2.e(i18);
                objT8 = uu5Var2.T();
                if (zE) {
                    objT8 = new xk((Object) mzfVar, i18, (byte) 5);
                    uu5Var2.t0(objT8);
                } else {
                    objT8 = new xk((Object) mzfVar, i18, (byte) 5);
                    uu5Var2.t0(objT8);
                }
                ut5 ut5Var2 = (ut5) objT8;
                boolean zG4 = uu5Var2.g(e4aVar) | uu5Var2.e(i18);
                mzf mzfVar3 = mzfVar;
                if ((i17 & 896) == 256) {
                    z6 = z4;
                } else {
                    z6 = false;
                }
                zI = zG4 | z6 | uu5Var2.i(next3);
                objT9 = uu5Var2.T();
                if (zI) {
                    e4aVar2 = e4aVar;
                    jy1Var3 = jy1Var2;
                    rz4 rz4Var2 = new rz4((byte) 2, i18, (qt5) gt5Var, next3, (Object) e4aVar2);
                    uu5Var2.t0(rz4Var2);
                    objT9 = rz4Var2;
                } else {
                    e4aVar2 = e4aVar;
                    jy1Var3 = jy1Var2;
                    rz4 rz4Var3 = new rz4((byte) 2, i18, (qt5) gt5Var, next3, (Object) e4aVar2);
                    uu5Var2.t0(rz4Var3);
                    objT9 = rz4Var3;
                }
                g(str2, z5, zBooleanValue, ut5Var2, (et5) objT9, uu5Var, 0);
                mzfVar = mzfVar3;
                z4 = z4;
                uu5Var2 = uu5Var;
                i18 = i19;
                e4aVar = e4aVar2;
                jy1Var2 = jy1Var3;
            }
            vt5Var2 = vt5Var;
            boolean z8 = z4;
            lra.x(uu5Var2, false, z8, z8);
            f6 = f111;
            i13 = i16;
            f5 = f110;
            f7 = f22;
            sr9Var3 = sr9Var5;
        } else {
            vt5Var2 = vt5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            f5 = f2;
            sr9Var3 = sr9Var2;
            i13 = i6;
            f6 = f;
            f7 = f3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final vt5 vt5Var4 = vt5Var2;
            f0dVarW.d = new ut5() { // from class: hbc
                @Override // defpackage.ut5
                public final Object p(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    mbc.d(list, obj, gt5Var, vt5Var4, sr9Var3, i13, f6, f5, f7, (uu5) obj6, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(i1f i1fVar, gt5 gt5Var, sr9 sr9Var, List list, int i, float f, uu5 uu5Var, int i2) {
        i1fVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-649122662);
        int i3 = i2 | (uu5Var.e(i1fVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(list) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.d(f) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i4 = i3 << 3;
            int i5 = ((i3 >> 9) & 14) | (i4 & 112) | (i4 & 896);
            int i6 = i3 << 6;
            d(list, i1fVar, gt5Var, new np6((byte) 14), sr9Var, i, f, 0.0f, 0.0f, uu5Var, i5 | 24576 | (3670016 & i6) | (i6 & 29360128), 800);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12(i1fVar, gt5Var, sr9Var, list, i, f, i2, (byte) 4);
        }
    }

    public static final void f(i0g i0gVar, gt5 gt5Var, sr9 sr9Var, int i, float f, uu5 uu5Var, int i2) {
        gt5Var.getClass();
        uu5Var.k0(584366825);
        byte b2 = 16;
        int i3 = i2 | (uu5Var.e(i0gVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            List listY1 = ql2.y1(i0g.x);
            np6 np6Var = new np6(b2);
            int i4 = ((i3 << 3) & 1008) | 24576;
            int i5 = i3 << 9;
            d(listY1, i0gVar, gt5Var, np6Var, sr9Var, i, f, 0.0f, 0.0f, uu5Var, i4 | (3670016 & i5) | (i5 & 29360128), 800);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rp5(i0gVar, gt5Var, sr9Var, i, f, i2, (byte) 1);
        }
    }

    public static final void g(String str, boolean z, boolean z2, ut5 ut5Var, et5 et5Var, uu5 uu5Var, int i) {
        long j;
        uu5Var.k0(807991374);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            w04 w04Var = (w04) uu5Var.k(x13.e);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, z2 ? 1.05f : 1.0f, uu5Var, 6, 0);
            if (z) {
                uu5Var.i0(1874752217);
                j = akd.n(uu5Var).q;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1874816914);
                j = akd.n(uu5Var).s;
                uu5Var.r(false);
            }
            zz zzVarA = lsf.a(j, ayc.o0(150, 0, null, 6), "subTabLabelColor", uu5Var, 384, 8);
            t5h t5hVarA = t5h.a(akd.o(uu5Var).i, 0L, 0L, null, null, 0L, new wie(wl2.c(0.5f, -72057594037927936L), 1065353216L, 3.0f), 0L, null, null, 0, 16769023);
            po5 po5Var = z ? po5.z : po5.x;
            long j2 = ((wl2) zzVarA.getValue()).a;
            sr9 sr9VarH0 = leg.H0(ayc.p(pr9.q, c3aVar, null, false, null, null, et5Var, 28), 0.0f, ((cf4) zsk.x(new cf4((8.0f - (((w04Var.r0() - 1.0f) * 10.0f) + 0.0f)) + 0.0f), new cf4(4.0f), new cf4(9.0f))).q, 1);
            boolean zG = uu5Var.g(w04Var) | ((i2 & 7168) == 2048);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new xva(w04Var, ut5Var, (byte) 13);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarS = ayc.S(sr9VarH0, (gt5) objT2);
            boolean zG2 = uu5Var.g(c30VarB0);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                objT3 = new b24(c30VarB0, (byte) 7);
                uu5Var.t0(objT3);
            }
            r4h.b(str, ick.Z(sr9VarS, (gt5) objT3), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, i2 & 14, 0, 131000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zf(str, z, z2, ut5Var, et5Var, i, (byte) 5);
        }
    }

    public static final qx3 h(List list, Serializable serializable, gt5 gt5Var, uu5 uu5Var) {
        list.getClass();
        gt5Var.getClass();
        int iIndexOf = list.indexOf(serializable);
        int i = iIndexOf < 0 ? 0 : iIndexOf;
        boolean zI = uu5Var.i(list);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zI || objT == obj) {
            objT = new px3(list, (byte) 3);
            uu5Var.t0(objT);
        }
        qx3 qx3VarB = w2b.b(i, (et5) objT, uu5Var, 0, 2);
        Object objN = tl8.N(list, uu5Var);
        Object objN2 = tl8.N(serializable, uu5Var);
        Object objN3 = tl8.N(gt5Var, uu5Var);
        Object objT2 = uu5Var.T();
        if (objT2 == obj) {
            objT2 = tl8.B(Boolean.TRUE);
            uu5Var.t0(objT2);
        }
        e4a e4aVar = (e4a) objT2;
        Integer numValueOf = Integer.valueOf(i);
        boolean zG = uu5Var.g(qx3VarB) | uu5Var.e(i);
        Object objT3 = uu5Var.T();
        if (zG || objT3 == obj) {
            Object p12Var = new p12((Object) qx3VarB, i, (Object) e4aVar, (ja3) null, (byte) 9);
            uu5Var.t0(p12Var);
            objT3 = p12Var;
        }
        jn4.i(qx3VarB, numValueOf, (ut5) objT3, uu5Var);
        boolean zG2 = uu5Var.g(qx3VarB) | uu5Var.g(objN) | uu5Var.g(objN2) | uu5Var.g(objN3);
        Object objT4 = uu5Var.T();
        if (zG2 || objT4 == obj) {
            Object y7aVar = new y7a((Object) qx3VarB, objN, objN2, objN3, (ja3) null, (byte) 3);
            uu5Var.t0(y7aVar);
            objT4 = y7aVar;
        }
        jn4.h((ut5) objT4, uu5Var, qx3VarB);
        return qx3VarB;
    }

    public static final k3b i(float f, mzf mzfVar, int i) {
        k3b k3bVar;
        float f2 = i;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float fT = zsk.t(f, 0.0f, f2);
        int iFloor = (int) Math.floor(fT);
        int i2 = iFloor + 1;
        if (i2 <= i) {
            i = i2;
        }
        k3b k3bVar2 = (k3b) mzfVar.get(Integer.valueOf(iFloor));
        if (k3bVar2 == null || (k3bVar = (k3b) mzfVar.get(Integer.valueOf(i))) == null) {
            return null;
        }
        float f3 = fT - iFloor;
        return new k3b(new cf4(ayc.P(((cf4) k3bVar2.q).q, ((cf4) k3bVar.q).q, f3)), new cf4(ayc.P(((cf4) k3bVar2.t).q, ((cf4) k3bVar.t).q, f3)));
    }
}
