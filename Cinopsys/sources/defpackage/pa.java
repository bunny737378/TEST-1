package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pa {
    public static final ac3 a = xc4.a.i0(1);
    public static final byte b;
    public static final long c;
    public static final long d;

    static {
        float[] fArr = w71.a;
        b = (byte) 2;
        c = qt.M(0.03f / w71.c[2], 8589934592L);
        d = wl2.c(0.5f, rn3.f(255, 248, 230, 255));
    }

    public static final void a(final qb1 qb1Var, final y71 y71Var, final int i, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        int i3;
        rt6 rt6VarA;
        Object z9Var;
        int i4;
        boolean z;
        boolean z2;
        e4a e4aVar;
        float f;
        e4a e4aVar2;
        e4a e4aVar3;
        final w81 w81Var;
        sr9 sr9Var2 = sr9Var;
        uu5Var.k0(-540387634);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(qb1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(y71Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(sr9Var2) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            w81 w81VarB = x71.b(w81.q, qb1Var);
            boolean z3 = !((hc2) uu5Var.k(p6h.g)).l;
            float fB = ((w04) uu5Var.k(x13.e)).b();
            final c5h c5hVarS = zsk.S(0, 1, uu5Var);
            int i5 = i3 & 896;
            boolean zE = uu5Var.e(w81VarB.ordinal()) | uu5Var.h(z3) | (i5 == 256);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zE || objT == obj) {
                Iterator it = bn1.O(Integer.valueOf(i), Integer.valueOf(z6.f(76.0f, fB)), Integer.valueOf(z6.f(56.0f, fB))).iterator();
                do {
                    if (!it.hasNext()) {
                        rt6VarA = null;
                        break;
                    } else {
                        int iIntValue = ((Number) it.next()).intValue();
                        s81 s81Var = t81.a;
                        rt6VarA = t81.a(w81VarB, iIntValue, z3, false);
                    }
                } while (rt6VarA == null);
                objT = tl8.B(rt6VarA);
                uu5Var.t0(objT);
            }
            e4a e4aVar4 = (e4a) objT;
            boolean zE2 = uu5Var.e(w81VarB.ordinal()) | uu5Var.h(z3) | (i5 == 256);
            Object objT2 = uu5Var.T();
            if (zE2 || objT2 == obj) {
                s81 s81Var2 = t81.a;
                objT2 = tl8.B(t81.a(w81VarB, i, z3, true));
                uu5Var.t0(objT2);
            }
            e4a e4aVar5 = (e4a) objT2;
            boolean zE3 = uu5Var.e(w81VarB.ordinal()) | uu5Var.h(z3) | (i5 == 256);
            Object objT3 = uu5Var.T();
            if (zE3 || objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            e4a e4aVar6 = (e4a) objT3;
            Boolean boolValueOf = Boolean.valueOf(z3);
            Integer numValueOf = Integer.valueOf(i);
            boolean zG = uu5Var.g(e4aVar6) | uu5Var.e(w81VarB.ordinal()) | (i5 == 256) | uu5Var.h(z3) | uu5Var.d(fB);
            int i6 = i3 & 7168;
            int i7 = i3;
            boolean zG2 = zG | (i6 == 2048) | uu5Var.g(e4aVar5) | uu5Var.g(e4aVar4);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == obj) {
                i4 = 256;
                z = true;
                z2 = false;
                e4aVar = e4aVar5;
                f = fB;
                e4aVar2 = e4aVar4;
                z9Var = new z9(e4aVar6, w81VarB, z3, i, f, et5Var, e4aVar, e4aVar2, null);
                e4aVar3 = e4aVar6;
                w81Var = w81VarB;
                uu5Var.t0(z9Var);
            } else {
                z9Var = objT4;
                w81Var = w81VarB;
                e4aVar2 = e4aVar4;
                i4 = 256;
                z = true;
                z2 = false;
                e4aVar = e4aVar5;
                f = fB;
                e4aVar3 = e4aVar6;
            }
            jn4.j(w81Var, boolValueOf, numValueOf, (ut5) z9Var, uu5Var);
            boolean zD = (i5 == i4 ? z : z2) | uu5Var.d(f) | uu5Var.e(w81Var.ordinal()) | ((i7 & 14) == 4 ? z : z2) | uu5Var.g(c5hVarS) | ((i7 & 112) == 32 ? z : z2) | uu5Var.g(e4aVar2) | uu5Var.g(e4aVar) | uu5Var.g(e4aVar3);
            if (i6 != 2048) {
                z = z2;
            }
            boolean z4 = zD | z;
            Object objT5 = uu5Var.T();
            if (z4 || objT5 == obj) {
                final float f2 = f;
                final e4a e4aVar7 = e4aVar;
                final e4a e4aVar8 = e4aVar2;
                final e4a e4aVar9 = e4aVar3;
                Object obj2 = new gt5() { // from class: v9
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        ku1 ku1Var = (ku1) obj3;
                        ku1Var.getClass();
                        float[] fArrH = z6.h(qb1Var);
                        int i8 = i;
                        float f3 = i8 / 2.0f;
                        float f4 = f3 * 0.97f;
                        float f5 = f2;
                        z04 z04VarB = bv3.b(f5);
                        byte b2 = pa.b;
                        float f6 = w71.c[b2] * f4;
                        long j = pa.c;
                        c5h c5hVar = c5hVarS;
                        gr4 gr4Var = new gr4(pa.h(c5hVar, f5, z04VarB, "CINOPSYS", b2, f6, j), (w71.b[b2] * f4) + f3);
                        y71 y71Var2 = y71Var;
                        return ku1Var.a(new p9(new pq0(i8, f5, w81Var, fArrH, new ztk(ql2.g1(ze0.M0(new gr4[]{pa.g(f4, i8, c5hVar, f5, z04VarB, y71Var2.a, 0), pa.g(f4, i8, c5hVar, f5, z04VarB, y71Var2.b, 1)}), gr4Var), (byte) 21)), e4aVar8, e4aVar7, e4aVar9, et5Var, (byte) 0));
                    }
                };
                uu5Var.t0(obj2);
                objT5 = obj2;
            }
            sr9Var2 = sr9Var;
            ayc.k(uu5Var, bv3.s(sr9Var2, (gt5) objT5));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w9(qb1Var, y71Var, i, et5Var, sr9Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0201  */
    /* JADX WARN: Code duplicated, block: B:104:0x020c  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e2  */
    public static final void b(final w81 w81Var, final w81 w81Var2, final float[] fArr, final float f, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        sr9 sr9Var2;
        boolean z;
        uu5 uu5Var2;
        final sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        boolean z2;
        final float fB;
        int iF;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        Object objT;
        boolean z6;
        sr9 sr9Var5;
        final e4a e4aVarQ;
        int i6;
        boolean z7;
        boolean z8;
        boolean z9;
        Object x6Var;
        int i7;
        uu5 uu5Var3;
        final int i8;
        final e4a e4aVarQ2;
        boolean z10;
        boolean z11;
        boolean zG;
        Object objT2;
        w81Var.getClass();
        w81Var2.getClass();
        fArr.getClass();
        et5Var.getClass();
        uu5Var.k0(-1829869161);
        if ((i & 6) == 0) {
            i3 = (uu5Var.e(w81Var.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.e(w81Var2.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(fArr) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.d(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        int i9 = i2 & 32;
        if (i9 == 0) {
            if ((196608 & i) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i9 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                z2 = !((hc2) uu5Var.k(p6h.g)).l;
                fB = ((w04) uu5Var.k(x13.e)).b();
                iF = z6.f(f, fB);
                s81 s81Var = t81.a;
                rt6 rt6VarA = t81.a(w81Var, iF, z2, false);
                Integer numValueOf = Integer.valueOf(iF);
                Boolean boolValueOf = Boolean.valueOf(z2);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zE = z3 | uu5Var.e(iF) | uu5Var.h(z2);
                i5 = i3 & 7168;
                if (i5 == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zE | z4;
                objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (!z5 || objT == jy1Var) {
                    z6 = false;
                    sr9Var5 = sr9Var4;
                    x6 x6Var2 = new x6(w81Var, iF, z2, f, null, (byte) 2);
                    uu5Var.t0(x6Var2);
                    objT = x6Var2;
                } else {
                    sr9Var5 = sr9Var4;
                    z6 = false;
                }
                int i10 = i3;
                e4aVarQ = v76.Q(rt6VarA, w81Var, numValueOf, boolValueOf, (ut5) objT, uu5Var, (i3 << 3) & 112);
                rt6 rt6VarA2 = t81.a(w81Var2, iF, z2, z6);
                Integer numValueOf2 = Integer.valueOf(iF);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                i6 = i10 & 112;
                if (i6 == 32) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
                boolean zE2 = z7 | uu5Var.e(iF) | uu5Var.h(z2);
                if (i5 == 2048) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                z9 = zE2 | z8;
                Object objT3 = uu5Var.T();
                if (!z9 || objT3 == jy1Var) {
                    i7 = iF;
                    uu5Var3 = uu5Var;
                    x6Var = new x6(w81Var2, i7, z2, f, null, (byte) 1);
                    uu5Var3.t0(x6Var);
                } else {
                    uu5Var3 = uu5Var;
                    x6Var = objT3;
                    i7 = iF;
                }
                uu5Var2 = uu5Var3;
                i8 = i7;
                e4aVarQ2 = v76.Q(rt6VarA2, w81Var2, numValueOf2, boolValueOf2, (ut5) x6Var, uu5Var2, i6);
                sr9 sr9Var6 = sr9Var5;
                sr9 sr9VarP = ttf.p(sr9Var6, f);
                boolean zE3 = uu5Var2.e(i8) | uu5Var2.d(fB);
                if (i4 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zI = zE3 | z10 | uu5Var2.i(fArr);
                if (i6 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zG = zI | z11 | uu5Var2.g(e4aVarQ) | uu5Var2.g(e4aVarQ2) | ((i10 & 57344) == 16384);
                objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    gt5 gt5Var = new gt5() { // from class: n9
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ku1 ku1Var = (ku1) obj;
                            ku1Var.getClass();
                            mp4 mp4Var = mp4.q;
                            ztk ztkVar = new ztk(mp4Var, (byte) 21);
                            int i11 = i8;
                            float f2 = fB;
                            w81 w81Var3 = w81Var;
                            float[] fArr2 = fArr;
                            return ku1Var.a(new p9(new pq0(i11, f2, w81Var3, fArr2, ztkVar), et5Var, new pq0(i11, f2, w81Var2, fArr2, new ztk(mp4Var, (byte) 21)), e4aVarQ, e4aVarQ2));
                        }
                    };
                    uu5Var2.t0(gt5Var);
                    objT2 = gt5Var;
                }
                ayc.k(uu5Var2, bv3.s(sr9VarP, (gt5) objT2));
                sr9Var3 = sr9Var6;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: q9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        pa.b(w81Var, w81Var2, fArr, f, et5Var, sr9Var3, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 196608;
        sr9Var2 = sr9Var;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i9 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            z2 = !((hc2) uu5Var.k(p6h.g)).l;
            fB = ((w04) uu5Var.k(x13.e)).b();
            iF = z6.f(f, fB);
            s81 s81Var2 = t81.a;
            rt6 rt6VarA3 = t81.a(w81Var, iF, z2, false);
            Integer numValueOf3 = Integer.valueOf(iF);
            Boolean boolValueOf3 = Boolean.valueOf(z2);
            i4 = i3 & 14;
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zE4 = z3 | uu5Var.e(iF) | uu5Var.h(z2);
            i5 = i3 & 7168;
            if (i5 == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zE4 | z4;
            objT = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (z5) {
                z6 = false;
                sr9Var5 = sr9Var4;
                x6 x6Var3 = new x6(w81Var, iF, z2, f, null, (byte) 2);
                uu5Var.t0(x6Var3);
                objT = x6Var3;
            } else {
                z6 = false;
                sr9Var5 = sr9Var4;
                x6 x6Var4 = new x6(w81Var, iF, z2, f, null, (byte) 2);
                uu5Var.t0(x6Var4);
                objT = x6Var4;
            }
            int i11 = i3;
            e4aVarQ = v76.Q(rt6VarA3, w81Var, numValueOf3, boolValueOf3, (ut5) objT, uu5Var, (i3 << 3) & 112);
            rt6 rt6VarA4 = t81.a(w81Var2, iF, z2, z6);
            Integer numValueOf4 = Integer.valueOf(iF);
            Boolean boolValueOf4 = Boolean.valueOf(z2);
            i6 = i11 & 112;
            if (i6 == 32) {
                z7 = true;
            } else {
                z7 = z6;
            }
            boolean zE5 = z7 | uu5Var.e(iF) | uu5Var.h(z2);
            if (i5 == 2048) {
                z8 = true;
            } else {
                z8 = z6;
            }
            z9 = zE5 | z8;
            Object objT4 = uu5Var.T();
            if (z9) {
                i7 = iF;
                uu5Var3 = uu5Var;
                x6Var = new x6(w81Var2, i7, z2, f, null, (byte) 1);
                uu5Var3.t0(x6Var);
            } else {
                i7 = iF;
                uu5Var3 = uu5Var;
                x6Var = new x6(w81Var2, i7, z2, f, null, (byte) 1);
                uu5Var3.t0(x6Var);
            }
            uu5Var2 = uu5Var3;
            i8 = i7;
            e4aVarQ2 = v76.Q(rt6VarA4, w81Var2, numValueOf4, boolValueOf4, (ut5) x6Var, uu5Var2, i6);
            sr9 sr9Var7 = sr9Var5;
            sr9 sr9VarP2 = ttf.p(sr9Var7, f);
            boolean zE6 = uu5Var2.e(i8) | uu5Var2.d(fB);
            if (i4 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zI2 = zE6 | z10 | uu5Var2.i(fArr);
            if (i6 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            zG = zI2 | z11 | uu5Var2.g(e4aVarQ) | uu5Var2.g(e4aVarQ2) | ((i11 & 57344) == 16384);
            objT2 = uu5Var2.T();
            if (zG) {
                gt5 gt5Var2 = new gt5() { // from class: n9
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        ku1 ku1Var = (ku1) obj;
                        ku1Var.getClass();
                        mp4 mp4Var = mp4.q;
                        ztk ztkVar = new ztk(mp4Var, (byte) 21);
                        int i12 = i8;
                        float f2 = fB;
                        w81 w81Var3 = w81Var;
                        float[] fArr2 = fArr;
                        return ku1Var.a(new p9(new pq0(i12, f2, w81Var3, fArr2, ztkVar), et5Var, new pq0(i12, f2, w81Var2, fArr2, new ztk(mp4Var, (byte) 21)), e4aVarQ, e4aVarQ2));
                    }
                };
                uu5Var2.t0(gt5Var2);
                objT2 = gt5Var2;
            } else {
                gt5 gt5Var3 = new gt5() { // from class: n9
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        ku1 ku1Var = (ku1) obj;
                        ku1Var.getClass();
                        mp4 mp4Var = mp4.q;
                        ztk ztkVar = new ztk(mp4Var, (byte) 21);
                        int i12 = i8;
                        float f2 = fB;
                        w81 w81Var3 = w81Var;
                        float[] fArr2 = fArr;
                        return ku1Var.a(new p9(new pq0(i12, f2, w81Var3, fArr2, ztkVar), et5Var, new pq0(i12, f2, w81Var2, fArr2, new ztk(mp4Var, (byte) 21)), e4aVarQ, e4aVarQ2));
                    }
                };
                uu5Var2.t0(gt5Var3);
                objT2 = gt5Var3;
            }
            ayc.k(uu5Var2, bv3.s(sr9VarP2, (gt5) objT2));
            sr9Var3 = sr9Var7;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: q9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    pa.b(w81Var, w81Var2, fArr, f, et5Var, sr9Var3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(qb1 qb1Var, Long l, float f, kb9 kb9Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        String str;
        Object t9Var;
        qb1Var.getClass();
        z8h z8hVar = qb1Var.c;
        kb9Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-571779473);
        int i2 = i | (uu5Var.g(qb1Var) ? 4 : 2) | (uu5Var.g(l) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.g(kb9Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            sbk sbkVarN = z6.n(uu5Var);
            Object languageTags = ((Configuration) uu5Var.k(st.a)).getLocales().toLanguageTags();
            languageTags.getClass();
            int i3 = i2 & 14;
            boolean zG = (i3 == 4) | uu5Var.g(sbkVarN) | uu5Var.g(languageTags) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                String strF = l != null ? f81.f(l.longValue()) : null;
                sbkVarN.getClass();
                f6 f6Var = sbkVarN.a;
                int iOrdinal = z8hVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        objT = new y71((String) f6Var.p(Integer.valueOf(R.string.achievement_hidden_description), new Object[0]), (String) f6Var.p(Integer.valueOf(R.string.achievement_keep_watching), new Object[0]));
                    }
                    uu5Var.t0(objT);
                } else {
                    if (strF != null) {
                        str = (String) f6Var.p(Integer.valueOf(R.string.achievement_back_earned_on), new Object[]{strF});
                    }
                    objT = new y71((String) f6Var.p(Integer.valueOf(z6.k(qb1Var.a)), new Object[0]), str);
                    uu5Var.t0(objT);
                }
                str = null;
                objT = new y71((String) f6Var.p(Integer.valueOf(z6.k(qb1Var.a)), new Object[0]), str);
                uu5Var.t0(objT);
            }
            y71 y71Var = (y71) objT;
            boolean zG2 = (i3 == 4) | uu5Var.g(y71Var) | uu5Var.g(sbkVarN);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                String strD = z6.d(qb1Var, sbkVarN);
                String str2 = y71Var.b;
                if (z8hVar == z8h.u) {
                    str2 = null;
                }
                objT2 = ql2.R0(ze0.M0(new String[]{strD, str2}), z6.o(sbkVarN), null, null, null, 62);
                uu5Var.t0(objT2);
            }
            Object obj2 = (String) objT2;
            Object objD0 = ual.d0(R.string.supporter_medal_front, uu5Var);
            Object objD1 = ual.d0(R.string.supporter_medal_back, uu5Var);
            Object objD2 = ual.d0(R.string.supporter_medal_turn_over, uu5Var);
            int i4 = i2 & 7168;
            boolean z = i4 == 2048;
            Object objT3 = uu5Var.T();
            if (z || objT3 == obj) {
                objT3 = gzf.a(new o9(kb9Var, (byte) 2));
                uu5Var.t0(objT3);
            }
            Object obj3 = (d5g) objT3;
            float fB = ((w04) uu5Var.k(x13.e)).b();
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                Object obj4 = new boolean[1];
                uu5Var.t0(obj4);
                objT4 = obj4;
            }
            boolean[] zArr = (boolean[]) objT4;
            int iF = z6.f(f, fB);
            sr9 sr9VarP = ttf.p(sr9Var, f);
            boolean z2 = i4 == 2048;
            Object objT5 = uu5Var.T();
            if (z2 || objT5 == obj) {
                objT5 = new aa(kb9Var, (byte) 0);
                uu5Var.t0(objT5);
            }
            sr9 sr9VarB = rjg.b(sr9VarP, kb9Var, (PointerInputEventHandler) objT5);
            boolean zI = uu5Var.i(zArr);
            Object objT6 = uu5Var.T();
            if (zI || objT6 == obj) {
                objT6 = new aa(zArr, (byte) 1);
                uu5Var.t0(objT6);
            }
            sr9 sr9VarB2 = rjg.b(sr9VarB, woi.a, (PointerInputEventHandler) objT6);
            boolean zI2 = uu5Var.i(zArr) | (i4 == 2048) | uu5Var.d(fB);
            Object objT7 = uu5Var.T();
            if (zI2 || objT7 == obj) {
                objT7 = new ea(zArr, kb9Var, fB);
                uu5Var.t0(objT7);
            }
            sr9 sr9VarB3 = rjg.b(sr9VarB2, kb9Var, (PointerInputEventHandler) objT7);
            boolean zG3 = uu5Var.g(obj2) | uu5Var.g(obj3) | uu5Var.g(objD1) | uu5Var.g(objD0) | uu5Var.g(objD2) | (i4 == 2048);
            Object objT8 = uu5Var.T();
            if (zG3 || objT8 == obj) {
                t9Var = new t9(obj2, objD1, objD0, objD2, obj3, (Object) kb9Var, (byte) 0);
                uu5Var.t0(t9Var);
            } else {
                t9Var = objT8;
            }
            a(qb1Var, y71Var, iF, et5Var, ick.a0(a8e.a(sr9VarB3, (gt5) t9Var), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575), uu5Var, i3 | ((i2 >> 3) & 7168));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new u9(qb1Var, l, f, kb9Var, et5Var, sr9Var, i);
        }
    }

    public static final void d(w81 w81Var, qb1 qb1Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        w81Var.getClass();
        qb1Var.getClass();
        uu5Var.k0(1745670854);
        int i2 = i | (uu5Var.e(w81Var.ordinal()) ? 4 : 2) | (uu5Var.g(qb1Var) ? 32 : 16) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 16384 : 8192);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zF = g06.f(uu5Var);
            int i3 = i2 & 14;
            boolean z2 = (i3 == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                objT = bf3.a((zF || z) ? 180.0f : 0.0f);
                uu5Var.t0(objT);
            }
            yz yzVar = (yz) objT;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 7168) == 2048) | uu5Var.i(yzVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new fa(z, yzVar, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.i(yzVar, boolValueOf, (ut5) objT2, uu5Var);
            w81 w81VarB = x71.b(w81.q, qb1Var);
            float[] fArrH = z6.h(qb1Var);
            boolean zI2 = uu5Var.i(yzVar);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == obj) {
                objT3 = new r9(yzVar, b2);
                uu5Var.t0(objT3);
            }
            b(w81Var, w81VarB, fArrH, 52.0f, (et5) objT3, sr9Var, uu5Var, i3 | 3072 | ((i2 << 3) & 458752), 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) w81Var, (Object) qb1Var, z, (Object) sr9Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00dc A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:22:0x00ba, B:27:0x00d8, B:29:0x00dc, B:31:0x00e6, B:32:0x00ee, B:25:0x00c1), top: B:42:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:22:0x00ba, B:27:0x00d8, B:29:0x00dc, B:31:0x00e6, B:32:0x00ee, B:25:0x00c1), top: B:42:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ee A[Catch: all -> 0x00f5, TRY_LEAVE, TryCatch #0 {all -> 0x00f5, blocks: (B:22:0x00ba, B:27:0x00d8, B:29:0x00dc, B:31:0x00e6, B:32:0x00ee, B:25:0x00c1), top: B:42:0x0094 }] */
    public static final void e(ph4 ph4Var, pq0 pq0Var, rt6 rt6Var, rt6 rt6Var2, o81 o81Var, float f, pq0 pq0Var2) throws Throwable {
        int i;
        ph4 ph4Var2;
        fb9 fb9Var = (fb9) pq0Var.u;
        int i2 = pq0Var.q;
        sji sjiVar = fb9Var.u;
        int i3 = 1073741824;
        sjiVar.a(f, fb9Var.a, ph4Var.b() * 1100.0f, Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / 2.0f, Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f);
        whg.i(ph4Var, fb9Var, (ztk) ((!sjiVar.i || pq0Var2 == null) ? pq0Var : pq0Var2).v);
        rt6 rt6Var3 = sjiVar.i ? rt6Var2 : rt6Var;
        if ((o81Var == null && rt6Var3 == null) || Math.abs(sjiVar.g) < 0.001f) {
            return;
        }
        fb9Var.b();
        Canvas canvasC = gs.c(ph4Var.E0().H());
        RectF rectF = fb9Var.w;
        int iSave = canvasC.save();
        canvasC.clipRect(rectF);
        try {
            canvasC.concat(fb9Var.v);
            float f2 = (-i2) / 2.0f;
            canvasC.translate(f2, f2);
            try {
                if (Build.VERSION.SDK_INT < 33 || o81Var == null) {
                    i = iSave;
                    if (rt6Var3 != null) {
                        long j = i2;
                        long j2 = (j << 32) | (j & 4294967295L);
                        ph4Var2 = ph4Var;
                        ph4.t(ph4Var2, rt6Var3, 0L, j2, 0.0f, null, 0, 1006);
                    }
                    if (!sjiVar.i) {
                        z6.e(ph4Var2, (e17) pq0Var.w);
                    } else if (pq0Var2 != null) {
                        z6.e(ph4Var2, (e17) pq0Var2.w);
                    } else {
                        f(ph4Var, pq0Var);
                    }
                    canvasC.restoreToCount(i);
                }
                float f3 = i2;
                i = iSave;
                ph4.U0(ph4Var, o81Var.a(sjiVar.m, sjiVar.i), 0L, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), 0.0f, null, 0, 122);
                ph4Var2 = ph4Var;
                if (!sjiVar.i) {
                    z6.e(ph4Var2, (e17) pq0Var.w);
                } else if (pq0Var2 != null) {
                    z6.e(ph4Var2, (e17) pq0Var2.w);
                } else {
                    f(ph4Var, pq0Var);
                }
                canvasC.restoreToCount(i);
            } catch (Throwable th) {
                th = th;
                canvasC.restoreToCount(i3);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            i3 = iSave;
        }
    }

    public static final void f(ph4 ph4Var, pq0 pq0Var) {
        float[] fArr = shg.h;
        float f = (-fArr[0]) * 1.2f;
        float f2 = (-fArr[1]) * 1.2f;
        ztk ztkVar = (ztk) pq0Var.t;
        int i = pq0Var.q;
        for (gr4 gr4Var : (List) ztkVar.t) {
            float f3 = i / 2.0f;
            float f4 = gr4Var.b + f2;
            long j = d;
            zb5 zb5Var = zb5.a;
            whg.e(ph4Var, gr4Var.a, f3 + f, f4, j, zb5Var);
            whg.e(ph4Var, gr4Var.a, f3, gr4Var.b, ((e17) pq0Var.w).d, zb5Var);
        }
    }

    public static final gr4 g(float f, int i, c5h c5hVar, float f2, z04 z04Var, String str, int i2) {
        if (str == null) {
            return null;
        }
        float f3 = w71.c[i2] * f;
        u4h u4hVarH = h(c5hVar, f2, z04Var, str, i2, f3, qt.M(Float.NaN, 0L));
        float f4 = (int) (u4hVarH.c >> 32);
        float f5 = 1.18f * f;
        float f6 = f4 > f5 ? (f5 * f3) / f4 : f3;
        if (f6 < f3) {
            u4hVarH = h(c5hVar, f2, z04Var, str, i2, f6, qt.M(Float.NaN, 0L));
        }
        return new gr4(u4hVarH, (w71.b[i2] * f) + (i / 2.0f));
    }

    public static final u4h h(c5h c5hVar, float f, z04 z04Var, String str, int i, float f2, long j) {
        kn5 kn5Var = cki.a;
        return c5h.a(c5hVar, str, new t5h(0L, qt.M(f2 / f, 4294967296L), new po5(w71.d[i]), null, kn5Var, j, 0L, 0, 0, 0L, null, null, 0, 16777049), false, 1, 0L, null, z04Var, 1892);
    }
}
