package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class xyf {
    public static final hnd a = new hnd(21);
    public static final fsc b = new fsc((byte) 7);
    public static final fsc c = new fsc((byte) 7);
    public static final Object d;
    public static wyf e;
    public static long f;
    public static final bz g;
    public static final px6 h;
    public static List i;
    public static List j;
    public static final u26 k;
    public static final vk0 l;

    static {
        new AtomicReference(leg.h);
        d = new Object();
        wyf wyfVar = wyf.w;
        e = wyfVar;
        f = 2L;
        bz bzVar = new bz();
        bzVar.c = new long[16];
        bzVar.d = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        bzVar.e = iArr;
        g = bzVar;
        px6 px6Var = new px6((byte) 4);
        px6Var.c = new int[16];
        px6Var.d = new k8j[16];
        h = px6Var;
        mp4 mp4Var = mp4.q;
        i = mp4Var;
        j = mp4Var;
        long j2 = f;
        f = 1 + j2;
        k = new u26(j2, wyfVar, null, new qz4((byte) 13));
        l = new vk0(0);
    }

    public static final wyf a(wyf wyfVar, long j2, long j3) {
        while (e77.t(j2, j3) < 0) {
            wyfVar = wyfVar.m(j2);
            j2++;
        }
        return wyfVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[LOOP:1: B:27:0x0051->B:37:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x008b A[EDGE_INSN: B:54:0x008b->B:38:0x008b BREAK  A[LOOP:1: B:27:0x0051->B:37:0x0088], SYNTHETIC] */
    public static final Object b(gt5 gt5Var) {
        z3a z3aVar;
        Object objU;
        u26 u26Var = k;
        synchronized (d) {
            z3aVar = u26Var.h;
            if (z3aVar != null) {
                l.addAndGet(1);
            }
            objU = u(u26Var, gt5Var);
        }
        if (z3aVar != null) {
            try {
                List list = i;
                fod fodVar = new fod(z3aVar);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((ut5) list.get(i2)).p(fodVar, u26Var);
                }
                l.addAndGet(-1);
            } catch (Throwable th) {
                l.addAndGet(-1);
                throw th;
            }
        }
        synchronized (d) {
            d();
            if (z3aVar != null) {
                Object[] objArr = z3aVar.b;
                long[] jArr = z3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((w5g) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        px6 px6Var = h;
        int i2 = px6Var.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            k8j k8jVar = ((k8j[]) px6Var.d)[i3];
            Object obj = k8jVar != null ? k8jVar.get() : null;
            if (obj != null && o((w5g) obj)) {
                if (i4 != i3) {
                    ((k8j[]) px6Var.d)[i4] = k8jVar;
                    int[] iArr = (int[]) px6Var.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((k8j[]) px6Var.d)[i5] = null;
            ((int[]) px6Var.c)[i5] = 0;
        }
        if (i4 != i2) {
            px6Var.b = i4;
        }
    }

    public static final syf e(syf syfVar, gt5 gt5Var, boolean z) {
        boolean z2 = syfVar instanceof d4a;
        if (!z2 && syfVar != null) {
            return new jhi(syfVar, gt5Var, false, z);
        }
        ihi ihiVar = !z ? (ihi) c.r() : null;
        if (ihiVar == null) {
            return new ihi(z2 ? (d4a) syfVar : null, gt5Var, null, false, z);
        }
        ihiVar.E(z2 ? (d4a) syfVar : null, gt5Var, false, z);
        return ihiVar;
    }

    public static final y5g f(y5g y5gVar, syf syfVar) {
        y5g y5gVarR;
        y5g y5gVarR2 = r(y5gVar, syfVar.g(), syfVar.d());
        if (y5gVarR2 != null) {
            return y5gVarR2;
        }
        synchronized (d) {
            y5gVarR = r(y5gVar, syfVar.g(), syfVar.d());
        }
        if (y5gVarR != null) {
            return y5gVarR;
        }
        q();
        throw null;
    }

    public static final y5g g(y5g y5gVar, w5g w5gVar) {
        y5g y5gVarR;
        syf syfVarH = h();
        y5g y5gVarR2 = r(y5gVar, syfVarH.g(), syfVarH.d());
        if (y5gVarR2 != null) {
            return y5gVarR2;
        }
        synchronized (d) {
            syf syfVarH2 = h();
            y5g y5gVarB = w5gVar.b();
            y5gVarB.getClass();
            y5gVarR = r(y5gVarB, syfVarH2.g(), syfVarH2.d());
        }
        if (y5gVarR != null) {
            return y5gVarR;
        }
        q();
        throw null;
    }

    public static final syf h() {
        syf syfVar = (syf) b.get();
        return syfVar == null ? k : syfVar;
    }

    public static final gt5 i(gt5 gt5Var, gt5 gt5Var2, boolean z) {
        if (!z) {
            gt5Var2 = null;
        }
        if (gt5Var == null || gt5Var2 == null || gt5Var == gt5Var2) {
            return gt5Var == null ? gt5Var2 : gt5Var;
        }
        return new gj6(gt5Var, gt5Var2, (byte) 2);
    }

    public static final gt5 j(gt5 gt5Var, gt5 gt5Var2) {
        if (gt5Var == null || gt5Var2 == null || gt5Var == gt5Var2) {
            return gt5Var == null ? gt5Var2 : gt5Var;
        }
        return new gj6(gt5Var, gt5Var2, (byte) 3);
    }

    public static final y5g k(y5g y5gVar, w5g w5gVar) {
        long j2 = f;
        bz bzVar = g;
        if (bzVar.a > 0) {
            j2 = ((long[]) bzVar.c)[0];
        }
        long j3 = j2 - 1;
        y5g y5gVar2 = null;
        y5g y5gVar3 = null;
        for (y5g y5gVarB = w5gVar.b(); y5gVarB != null; y5gVarB = y5gVarB.b) {
            long j4 = y5gVarB.a;
            if (j4 != 0) {
                if (j4 != 0 && e77.t(j4, j3) <= 0 && !wyf.w.f(j4)) {
                    if (y5gVar3 != null) {
                        if (e77.t(y5gVarB.a, y5gVar3.a) >= 0) {
                            y5gVar2 = y5gVar3;
                            break;
                        }
                        break;
                    }
                    y5gVar3 = y5gVarB;
                }
            }
            y5gVar2 = y5gVarB;
            break;
        }
        if (y5gVar2 != null) {
            y5gVar2.a = Long.MAX_VALUE;
            return y5gVar2;
        }
        y5g y5gVarC = y5gVar.c(Long.MAX_VALUE);
        y5gVarC.b = w5gVar.b();
        w5gVar.f(y5gVarC);
        return y5gVarC;
    }

    public static final void l(syf syfVar, w5g w5gVar) {
        syfVar.t(syfVar.h() + 1);
        gt5 gt5VarI = syfVar.i();
        if (gt5VarI != null) {
            gt5VarI.j(w5gVar);
        }
    }

    public static final HashMap m(long j2, d4a d4aVar, wyf wyfVar) {
        long[] jArr;
        wyf wyfVar2;
        long[] jArr2;
        int i2;
        int i3;
        y5g y5gVarR;
        z3a z3aVarX = d4aVar.x();
        if (z3aVarX != null) {
            long jG = d4aVar.g();
            wyf wyfVarL = d4aVar.d().m(jG).l(d4aVar.j);
            Object[] objArr = z3aVarX.b;
            long[] jArr3 = z3aVarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                w5g w5gVar = (w5g) objArr[(i4 << 3) + i7];
                                y5g y5gVarB = w5gVar.b();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                y5g y5gVarR2 = r(y5gVarB, j2, wyfVar);
                                if (y5gVarR2 != null && (y5gVarR = r(y5gVarB, jG, wyfVarL)) != null && !y5gVarR2.equals(y5gVarR)) {
                                    y5g y5gVarR3 = r(y5gVarB, jG, d4aVar.d());
                                    if (y5gVarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    y5g y5gVarD = w5gVar.d(y5gVarR, y5gVarR2, y5gVarR3);
                                    if (y5gVarD == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(y5gVarR2, y5gVarD);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            wyfVarL = wyfVarL;
                        }
                        jArr = jArr3;
                        wyfVar2 = wyfVarL;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        wyfVar2 = wyfVarL;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    wyfVarL = wyfVar2;
                }
            }
        }
        return null;
    }

    public static final y5g n(y5g y5gVar, x5g x5gVar, syf syfVar, y5g y5gVar2) {
        y5g y5gVarK;
        if (syfVar.f()) {
            syfVar.n(x5gVar);
        }
        long jG = syfVar.g();
        if (y5gVar2.a == jG) {
            return y5gVar2;
        }
        synchronized (d) {
            y5gVarK = k(y5gVar, x5gVar);
        }
        y5gVarK.a = jG;
        syfVar.n(x5gVar);
        return y5gVarK;
    }

    public static final boolean o(w5g w5gVar) {
        y5g y5gVar;
        long j2 = f;
        bz bzVar = g;
        if (bzVar.a > 0) {
            j2 = ((long[]) bzVar.c)[0];
        }
        y5g y5gVar2 = null;
        y5g y5gVarB = null;
        int i2 = 0;
        for (y5g y5gVarB2 = w5gVar.b(); y5gVarB2 != null; y5gVarB2 = y5gVarB2.b) {
            long j3 = y5gVarB2.a;
            if (j3 != 0) {
                if (e77.t(j3, j2) >= 0) {
                    i2++;
                } else if (y5gVar2 == null) {
                    i2++;
                    y5gVar2 = y5gVarB2;
                } else {
                    if (e77.t(y5gVarB2.a, y5gVar2.a) < 0) {
                        y5gVar = y5gVar2;
                        y5gVar2 = y5gVarB2;
                    } else {
                        y5gVar = y5gVarB2;
                    }
                    if (y5gVarB == null) {
                        y5gVarB = w5gVar.b();
                        y5g y5gVar3 = y5gVarB;
                        while (true) {
                            if (y5gVarB == null) {
                                y5gVarB = y5gVar3;
                                break;
                            }
                            if (e77.t(y5gVarB.a, j2) >= 0) {
                                break;
                            }
                            if (e77.t(y5gVar3.a, y5gVarB.a) < 0) {
                                y5gVar3 = y5gVarB;
                            }
                            y5gVarB = y5gVarB.b;
                        }
                    }
                    y5gVar2.a = 0L;
                    y5gVar2.a(y5gVarB);
                    y5gVar2 = y5gVar;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(w5g w5gVar) {
        if (o(w5gVar)) {
            px6 px6Var = h;
            int i2 = px6Var.b;
            int iIdentityHashCode = System.identityHashCode(w5gVar);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = px6Var.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        int i7 = ((int[]) px6Var.c)[i6];
                        if (i7 >= iIdentityHashCode) {
                            if (i7 <= iIdentityHashCode) {
                                k8j k8jVar = ((k8j[]) px6Var.d)[i6];
                                if (w5gVar == (k8jVar != null ? k8jVar.get() : null)) {
                                    i3 = i6;
                                    break;
                                }
                                int i8 = i6 - 1;
                                while (true) {
                                    if (-1 >= i8 || ((int[]) px6Var.c)[i8] != iIdentityHashCode) {
                                        i6++;
                                        int i9 = px6Var.b;
                                        while (true) {
                                            if (i6 >= i9) {
                                                i3 = -(px6Var.b + 1);
                                                break;
                                            }
                                            if (((int[]) px6Var.c)[i6] != iIdentityHashCode) {
                                                i3 = -(i6 + 1);
                                                break;
                                            }
                                            k8j k8jVar2 = ((k8j[]) px6Var.d)[i6];
                                            if ((k8jVar2 != null ? k8jVar2.get() : null) == w5gVar) {
                                                i3 = i6;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } else {
                                        k8j k8jVar3 = ((k8j[]) px6Var.d)[i8];
                                        if ((k8jVar3 != null ? k8jVar3.get() : null) == w5gVar) {
                                            i3 = i8;
                                            break;
                                        }
                                        i8--;
                                    }
                                }
                            } else {
                                i4 = i6 - 1;
                            }
                        } else {
                            i5 = i6 + 1;
                        }
                    } else {
                        i3 = -(i5 + 1);
                        break;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            k8j[] k8jVarArr = (k8j[]) px6Var.d;
            int length = k8jVarArr.length;
            if (i2 == length) {
                int i11 = length << 1;
                k8j[] k8jVarArr2 = new k8j[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(k8jVarArr, i10, k8jVarArr2, i12, i2 - i10);
                System.arraycopy((k8j[]) px6Var.d, 0, k8jVarArr2, 0, i10);
                ze0.y0(i12, i10, i2, (int[]) px6Var.c, iArr);
                ze0.C0(0, i10, 6, (int[]) px6Var.c, iArr);
                px6Var.d = k8jVarArr2;
                px6Var.c = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(k8jVarArr, i10, k8jVarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) px6Var.c;
                ze0.y0(i13, i10, i2, iArr2, iArr2);
            }
            ((k8j[]) px6Var.d)[i10] = new k8j(w5gVar);
            ((int[]) px6Var.c)[i10] = iIdentityHashCode;
            px6Var.b++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final y5g r(y5g y5gVar, long j2, wyf wyfVar) {
        y5g y5gVar2 = null;
        while (y5gVar != null) {
            long j3 = y5gVar.a;
            if (j3 != 0 && e77.t(j3, j2) <= 0 && !wyfVar.f(j3) && (y5gVar2 == null || e77.t(y5gVar2.a, y5gVar.a) < 0)) {
                y5gVar2 = y5gVar;
            }
            y5gVar = y5gVar.b;
        }
        if (y5gVar2 != null) {
            return y5gVar2;
        }
        return null;
    }

    public static final y5g s(y5g y5gVar, w5g w5gVar) {
        y5g y5gVarR;
        syf syfVarH = h();
        gt5 gt5VarE = syfVarH.e();
        if (gt5VarE != null) {
            gt5VarE.j(w5gVar);
        }
        y5g y5gVarR2 = r(y5gVar, syfVarH.g(), syfVarH.d());
        if (y5gVarR2 != null) {
            return y5gVarR2;
        }
        synchronized (d) {
            syf syfVarH2 = h();
            y5g y5gVarB = w5gVar.b();
            y5gVarB.getClass();
            y5gVarR = r(y5gVarB, syfVarH2.g(), syfVarH2.d());
            if (y5gVarR == null) {
                q();
                throw null;
            }
        }
        return y5gVarR;
    }

    public static final void t(int i2) {
        bz bzVar = g;
        int i3 = ((int[]) bzVar.e)[i2];
        bzVar.n(i3, bzVar.a - 1);
        bzVar.a--;
        long[] jArr = (long[]) bzVar.c;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (e77.t(jArr[i5], j2) <= 0) {
                break;
            }
            bzVar.n(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) bzVar.c;
        int i6 = bzVar.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < bzVar.a && e77.t(jArr2[i7], jArr2[i8]) < 0) {
                if (e77.t(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                bzVar.n(i7, i3);
                i3 = i7;
            } else {
                if (e77.t(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                bzVar.n(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) bzVar.e)[i2] = bzVar.b;
        bzVar.b = i2;
    }

    public static final Object u(u26 u26Var, gt5 gt5Var) {
        Object objJ = gt5Var.j(e);
        long j2 = f;
        f = 1 + j2;
        u26Var.b = j2;
        u26Var.a = e;
        u26Var.g = 0;
        u26Var.h = null;
        u26Var.o();
        return objJ;
    }

    public static final void v(syf syfVar) {
        Long lValueOf;
        if (e.f(syfVar.g())) {
            return;
        }
        long jG = syfVar.g();
        boolean z = syfVar.c;
        d4a d4aVar = syfVar instanceof d4a ? (d4a) syfVar : null;
        Object objValueOf = d4aVar != null ? Boolean.valueOf(d4aVar.m) : "read-only";
        synchronized (d) {
            bz bzVar = g;
            lValueOf = Long.valueOf(bzVar.a > 0 ? ((long[]) bzVar.c)[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jG + ", disposed=" + z + ", applied=" + objValueOf + ", lowestPin=" + lValueOf).toString());
    }

    public static final y5g w(y5g y5gVar, w5g w5gVar, syf syfVar) {
        y5g y5gVarR;
        y5g y5gVarR2;
        if (syfVar.f()) {
            syfVar.n(w5gVar);
        }
        long jG = syfVar.g();
        y5g y5gVarR3 = r(y5gVar, jG, syfVar.d());
        if (y5gVarR3 == null) {
            synchronized (d) {
                syf syfVarH = h();
                y5g y5gVarB = w5gVar.b();
                y5gVarB.getClass();
                y5gVarR2 = r(y5gVarB, syfVarH.g(), syfVarH.d());
                if (y5gVarR2 == null) {
                    q();
                    throw null;
                }
            }
            y5gVarR3 = y5gVarR2;
        }
        if (y5gVarR3.a == syfVar.g()) {
            return y5gVarR3;
        }
        synchronized (d) {
            y5gVarR = r(w5gVar.b(), jG, syfVar.d());
            if (y5gVarR == null) {
                q();
                throw null;
            }
            if (y5gVarR.a != jG) {
                y5g y5gVarK = k(y5gVarR, w5gVar);
                y5gVarK.a(y5gVarR);
                y5gVarK.a = syfVar.g();
                y5gVarR = y5gVarK;
            }
        }
        syfVar.n(w5gVar);
        return y5gVarR;
    }
}
