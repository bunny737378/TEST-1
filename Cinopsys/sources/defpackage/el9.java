package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class el9 implements sod {
    public static final int[] k = new int[0];
    public static final Unsafe l = fqi.i();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final rv5 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final pp6 j;

    public el9(int[] iArr, Object[] objArr, int i, int i2, rv5 rv5Var, int[] iArr2, int i3, int i4, pp6 pp6Var, jy1 jy1Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = Objects.nonNull(rv5Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = pp6Var;
        this.e = rv5Var;
    }

    public static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbU = lra.u("Field ", str, " for ");
            sbU.append(cls.getName());
            sbU.append(" not found. Known fields are ");
            sbU.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbU.toString(), e);
        }
    }

    public static int H(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof rv5) {
            return ((rv5) obj).f();
        }
        return true;
    }

    public static long w(int i) {
        return i & 1048575;
    }

    public static int x(long j, Object obj) {
        return ((Integer) fqi.h(j, obj)).intValue();
    }

    public static long y(long j, Object obj) {
        return ((Long) fqi.h(j, obj)).longValue();
    }

    public final void A(Object obj, long j, hj2 hj2Var, sod sodVar, i25 i25Var) throws p87 {
        int iU;
        RandomAccess randomAccessF = (j67) fqi.h(j, obj);
        if (!((agc) randomAccessF).q) {
            agc agcVar = (agc) randomAccessF;
            int i = agcVar.u;
            randomAccessF = agcVar.f(i == 0 ? 10 : i << 1);
            fqi.o(obj, j, randomAccessF);
        }
        gj2 gj2Var = (gj2) hj2Var.d;
        int i2 = hj2Var.a;
        if ((i2 & 7) != 3) {
            throw p87.b();
        }
        do {
            rv5 rv5VarD = sodVar.d();
            hj2Var.d(rv5VarD, sodVar, i25Var);
            sodVar.b(rv5VarD);
            ((agc) randomAccessF).add(rv5VarD);
            if (gj2Var.c() || hj2Var.c != 0) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == i2);
        hj2Var.c = iU;
    }

    public final void B(Object obj, int i, hj2 hj2Var, sod sodVar, i25 i25Var) throws p87 {
        int iU;
        long j = i & 1048575;
        RandomAccess randomAccessF = (j67) fqi.h(j, obj);
        if (!((agc) randomAccessF).q) {
            agc agcVar = (agc) randomAccessF;
            int i2 = agcVar.u;
            randomAccessF = agcVar.f(i2 == 0 ? 10 : i2 << 1);
            fqi.o(obj, j, randomAccessF);
        }
        gj2 gj2Var = (gj2) hj2Var.d;
        int i3 = hj2Var.a;
        if ((i3 & 7) != 2) {
            throw p87.b();
        }
        do {
            rv5 rv5VarD = sodVar.d();
            hj2Var.e(rv5VarD, sodVar, i25Var);
            sodVar.b(rv5VarD);
            ((agc) randomAccessF).add(rv5VarD);
            if (gj2Var.c() || hj2Var.c != 0) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == i3);
        hj2Var.c = iU;
    }

    public final void C(int i, hj2 hj2Var, Object obj) {
        gj2 gj2Var = (gj2) hj2Var.d;
        if ((536870912 & i) != 0) {
            hj2Var.y(2);
            fqi.o(obj, i & 1048575, gj2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            fqi.o(obj, i2, hj2Var.g());
        } else {
            hj2Var.y(2);
            fqi.o(obj, i2, gj2Var.s());
        }
    }

    public final void D(int i, hj2 hj2Var, Object obj) throws m87 {
        boolean z = (536870912 & i) != 0;
        int i2 = i & 1048575;
        if (z) {
            long j = i2;
            j67 j67VarF = (j67) fqi.h(j, obj);
            if (!((agc) j67VarF).q) {
                agc agcVar = (agc) j67VarF;
                int i3 = agcVar.u;
                j67VarF = agcVar.f(i3 != 0 ? i3 << 1 : 10);
                fqi.o(obj, j, j67VarF);
            }
            hj2Var.u(j67VarF, true);
            return;
        }
        long j2 = i2;
        j67 j67VarF2 = (j67) fqi.h(j2, obj);
        if (!((agc) j67VarF2).q) {
            agc agcVar2 = (agc) j67VarF2;
            int i4 = agcVar2.u;
            j67VarF2 = agcVar2.f(i4 != 0 ? i4 << 1 : 10);
            fqi.o(obj, j2, j67VarF2);
        }
        hj2Var.u(j67VarF2, false);
    }

    public final void F(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        fqi.m(obj, j, fqi.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void G(int i, int i2, Object obj) {
        fqi.m(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int I(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // defpackage.sod
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            ds.i(bjb.o("Mutating immutable message: ", obj));
            return;
        }
        byte[] bArr = m67.a;
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                apd.k(this.j, obj, obj2);
                return;
            }
            int I = I(i);
            long j = 1048575 & I;
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        cqi cqiVar = fqi.c;
                        obj3 = obj;
                        cqiVar.e(obj3, j, cqiVar.b(j, obj2));
                        F(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        cqi cqiVar2 = fqi.c;
                        cqiVar2.f(obj, j, cqiVar2.c(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        fqi.n(obj, j, fqi.g(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        fqi.n(obj, j, fqi.g(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        fqi.n(obj, j, fqi.g(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        cqi cqiVar3 = fqi.c;
                        cqiVar3.d(obj, j, cqiVar3.a(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        fqi.o(obj, j, fqi.h(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        fqi.o(obj, j, fqi.h(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        fqi.n(obj, j, fqi.g(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        fqi.m(obj, j, fqi.f(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        fqi.n(obj, j, fqi.g(j, obj2));
                        F(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    j67 j67VarF = (j67) fqi.h(j, obj);
                    j67 j67Var = (j67) fqi.h(j, obj2);
                    int i3 = ((agc) j67VarF).u;
                    int i4 = ((agc) j67Var).u;
                    if (i3 > 0 && i4 > 0) {
                        if (!((agc) j67VarF).q) {
                            j67VarF = ((agc) j67VarF).f(i4 + i3);
                        }
                        ((agc) j67VarF).addAll(j67Var);
                    }
                    if (i3 > 0) {
                        j67Var = j67VarF;
                    }
                    fqi.o(obj, j, j67Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = apd.a;
                    kj8 kj8VarB = (kj8) fqi.h(j, obj);
                    kj8 kj8Var = (kj8) fqi.h(j, obj2);
                    if (!kj8Var.isEmpty()) {
                        if (!kj8VarB.q) {
                            kj8VarB = kj8VarB.b();
                        }
                        kj8VarB.a();
                        if (!kj8Var.isEmpty()) {
                            kj8VarB.putAll(kj8Var);
                        }
                    }
                    fqi.o(obj, j, kj8VarB);
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i2, i, obj2)) {
                        fqi.o(obj, j, fqi.h(j, obj2));
                        G(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        fqi.o(obj, j, fqi.h(j, obj2));
                        G(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[SYNTHETIC] */
    @Override // defpackage.sod
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof rv5) {
                rv5 rv5Var = (rv5) obj;
                rv5Var.j(Integer.MAX_VALUE);
                rv5Var.memoizedHashCode = 0;
                rv5Var.g();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int I = I(i);
                long j = 1048575 & I;
                int iH = H(I);
                Unsafe unsafe = l;
                if (iH != 9) {
                    if (iH != 60 && iH != 68) {
                        switch (iH) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).b(unsafe.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                agc agcVar = (agc) ((j67) fqi.h(j, obj));
                                if (agcVar.q) {
                                    agcVar.q = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((kj8) object).q = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).b(unsafe.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).b(unsafe.getObject(obj, j));
                }
            }
            this.j.getClass();
            bpi bpiVar = ((rv5) obj).unknownFields;
            if (bpiVar.e) {
                bpiVar.e = false;
            }
        }
    }

    @Override // defpackage.sod
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int I = this.I(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = l.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            el9 el9Var = this;
            Object obj2 = obj;
            if ((268435456 & I) == 0 || el9Var.o(obj2, i6, i, i2, i9)) {
                int iH = H(I);
                if (iH != 9 && iH != 17) {
                    if (iH != 27) {
                        if (iH == 60 || iH == 68) {
                            if (!el9Var.q(iArr[i6], i6, obj2) || el9Var.m(i6).c(fqi.h(I & 1048575, obj2))) {
                                i4++;
                                this = el9Var;
                                obj = obj2;
                                i3 = i;
                                i5 = i2;
                            }
                        } else if (iH != 49) {
                            if (iH == 50) {
                                kj8 kj8Var = (kj8) fqi.h(I & 1048575, obj2);
                                if (kj8Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((kbk) ((fj8) el9Var.b[(i6 / 3) << 1]).a.u).q == qbk.A) {
                                        sod sodVarA = null;
                                        for (Object obj3 : kj8Var.values()) {
                                            if (sodVarA == null) {
                                                sodVarA = xfc.b.a(((rv5) obj3).getClass());
                                            }
                                            if (!sodVarA.c(obj3)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i4++;
                            this = el9Var;
                            obj = obj2;
                            i3 = i;
                            i5 = i2;
                        }
                    }
                    List list = (List) fqi.h(I & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        sod sodVarM = el9Var.m(i6);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (sodVarM.c(list.get(i10))) {
                            }
                        }
                    }
                    i4++;
                    this = el9Var;
                    obj = obj2;
                    i3 = i;
                    i5 = i2;
                } else if (!el9Var.o(obj2, i6, i, i2, i9) || el9Var.m(i6).c(fqi.h(I & 1048575, obj2))) {
                    i4++;
                    this = el9Var;
                    obj = obj2;
                    i3 = i;
                    i5 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.sod
    public final rv5 d() {
        return this.e.h();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ce  */
    @Override // defpackage.sod
    public final boolean e(rv5 rv5Var, rv5 rv5Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int I = I(i);
                int iH = H(I);
                if (iH <= 50 || iH >= 69) {
                    long j = I & 1048575;
                    switch (iH) {
                        case 0:
                            if (!j(rv5Var, rv5Var2, i)) {
                                zL = false;
                            } else {
                                cqi cqiVar = fqi.c;
                                if (Double.doubleToLongBits(cqiVar.b(j, rv5Var)) != Double.doubleToLongBits(cqiVar.b(j, rv5Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 1:
                            if (!j(rv5Var, rv5Var2, i)) {
                                zL = false;
                            } else {
                                cqi cqiVar2 = fqi.c;
                                if (Float.floatToIntBits(cqiVar2.c(j, rv5Var)) != Float.floatToIntBits(cqiVar2.c(j, rv5Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 2:
                            if (!j(rv5Var, rv5Var2, i) || fqi.g(j, rv5Var) != fqi.g(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 3:
                            if (!j(rv5Var, rv5Var2, i) || fqi.g(j, rv5Var) != fqi.g(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 4:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 5:
                            if (!j(rv5Var, rv5Var2, i) || fqi.g(j, rv5Var) != fqi.g(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 6:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 7:
                            if (!j(rv5Var, rv5Var2, i)) {
                                zL = false;
                            } else {
                                cqi cqiVar3 = fqi.c;
                                if (cqiVar3.a(j, rv5Var) != cqiVar3.a(j, rv5Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 8:
                            if (!j(rv5Var, rv5Var2, i) || !apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2))) {
                                zL = false;
                            }
                            break;
                        case 9:
                            if (!j(rv5Var, rv5Var2, i) || !apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2))) {
                                zL = false;
                            }
                            break;
                        case 10:
                            if (!j(rv5Var, rv5Var2, i) || !apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2))) {
                                zL = false;
                            }
                            break;
                        case 11:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 12:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 14:
                            if (!j(rv5Var, rv5Var2, i) || fqi.g(j, rv5Var) != fqi.g(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 15:
                            if (!j(rv5Var, rv5Var2, i) || fqi.f(j, rv5Var) != fqi.f(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 16:
                            if (!j(rv5Var, rv5Var2, i) || fqi.g(j, rv5Var) != fqi.g(j, rv5Var2)) {
                                zL = false;
                            }
                            break;
                        case 17:
                            if (!j(rv5Var, rv5Var2, i) || !apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2))) {
                                zL = false;
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            zL = apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2));
                            break;
                        case 50:
                            zL = apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2));
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                            long j2 = iArr[i + 2] & 1048575;
                            if (fqi.f(j2, rv5Var) != fqi.f(j2, rv5Var2) || !apd.l(fqi.h(j, rv5Var), fqi.h(j, rv5Var2))) {
                                zL = false;
                            }
                            break;
                    }
                    if (zL) {
                    }
                }
                i += 3;
            } else {
                int i2 = this.i;
                while (true) {
                    int[] iArr2 = this.g;
                    if (i2 < iArr2.length) {
                        int i3 = iArr2[i2];
                        long j3 = iArr[i3 + 2] & 1048575;
                        if (fqi.f(j3, rv5Var) != fqi.f(j3, rv5Var2)) {
                            return false;
                        }
                        if (!q(0, i3, rv5Var)) {
                            long jI = I(i3) & 1048575;
                            if (apd.l(fqi.h(jI, rv5Var), fqi.h(jI, rv5Var2))) {
                            }
                        }
                        i2++;
                    } else {
                        pp6 pp6Var = this.j;
                        pp6Var.getClass();
                        bpi bpiVar = rv5Var.unknownFields;
                        pp6Var.getClass();
                        if (bpiVar.equals(rv5Var2.unknownFields)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x07d4 A[Catch: all -> 0x07fb, TryCatch #14 {all -> 0x07fb, blocks: (B:153:0x07cf, B:155:0x07d4, B:156:0x07d9, B:110:0x04b4, B:111:0x04b9, B:112:0x04ce, B:113:0x04e3, B:114:0x04f8, B:115:0x050d, B:116:0x0522, B:117:0x0537, B:118:0x054c, B:119:0x0561, B:120:0x0589, B:121:0x05aa, B:122:0x05cb, B:123:0x05eb, B:124:0x060c, B:125:0x0630, B:126:0x0651, B:127:0x066a, B:128:0x0692, B:129:0x06a3, B:130:0x06c6, B:131:0x06e7, B:132:0x0707, B:133:0x0728, B:134:0x0749, B:135:0x076a, B:136:0x078d, B:142:0x07ae), top: B:190:0x07cf }] */
    /* JADX WARN: Code duplicated, block: B:160:0x07e4 A[LOOP:2: B:159:0x07e2->B:160:0x07e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x0805 A[LOOP:3: B:169:0x0803->B:170:0x0805, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x080f  */
    /* JADX WARN: Code duplicated, block: B:207:0x07e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.sod
    public final void f(Object obj, hj2 hj2Var, i25 i25Var) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        hj2 hj2Var2;
        i25 i25Var2;
        int i3;
        el9 el9Var = this;
        Object obj2 = obj;
        hj2 hj2Var3 = hj2Var;
        i25 i25Var3 = i25Var;
        byte[] bArr = m67.a;
        i25Var3.getClass();
        if (!p(obj2)) {
            ds.i(bjb.o("Mutating immutable message: ", obj2));
            return;
        }
        pp6 pp6Var = el9Var.j;
        int[] iArr2 = el9Var.g;
        int i4 = el9Var.i;
        int i5 = el9Var.h;
        jy1 jy1Var = bv3.a;
        bpi bpiVarN = null;
        while (true) {
            try {
                int iA = hj2Var3.a();
                int iZ = el9Var.z(iA);
                if (iZ >= 0) {
                    int I = el9Var.I(iZ);
                    try {
                        try {
                            int iH = H(I);
                            Unsafe unsafe = l;
                            switch (iH) {
                                case 0:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW = w(I);
                                    hj2Var2.y(1);
                                    try {
                                        try {
                                            fqi.c.e(obj, jW, ((gj2) hj2Var2.d).h());
                                            obj2 = obj;
                                            el9Var.F(iZ, obj2);
                                        } catch (m87 unused) {
                                            obj2 = obj;
                                            try {
                                                pp6Var.getClass();
                                                if (bpiVarN == null) {
                                                    bpiVarN = pp6Var.n(obj2);
                                                }
                                                if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        el9Var.k(iArr[i5], obj2, bpiVarN);
                                                        i5++;
                                                    }
                                                    if (bpiVarN == null) {
                                                        return;
                                                    }
                                                    ((rv5) obj2).unknownFields = bpiVarN;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i2;
                                                while (i5 < i) {
                                                    el9Var.k(iArr[i5], obj2, bpiVarN);
                                                    i5++;
                                                }
                                                if (bpiVarN != null) {
                                                    pp6Var.getClass();
                                                    ((rv5) obj2).unknownFields = bpiVarN;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = obj;
                                            i = i2;
                                            while (i5 < i) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN != null) {
                                                pp6Var.getClass();
                                                ((rv5) obj2).unknownFields = bpiVarN;
                                            }
                                            throw th;
                                        }
                                    } catch (m87 unused2) {
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj;
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 1:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW2 = w(I);
                                    hj2Var2.y(5);
                                    fqi.c.f(obj2, jW2, ((gj2) hj2Var2.d).l());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 2:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW3 = w(I);
                                    hj2Var2.y(0);
                                    fqi.n(obj2, jW3, ((gj2) hj2Var2.d).n());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 3:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW4 = w(I);
                                    hj2Var2.y(0);
                                    fqi.n(obj2, jW4, ((gj2) hj2Var2.d).w());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 4:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW5 = w(I);
                                    hj2Var2.y(0);
                                    fqi.m(obj2, jW5, ((gj2) hj2Var2.d).m());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 5:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW6 = w(I);
                                    hj2Var2.y(1);
                                    fqi.n(obj2, jW6, ((gj2) hj2Var2.d).k());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 6:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW7 = w(I);
                                    hj2Var2.y(5);
                                    fqi.m(obj2, jW7, ((gj2) hj2Var2.d).j());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 7:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW8 = w(I);
                                    hj2Var2.y(0);
                                    fqi.c.d(obj2, jW8, ((gj2) hj2Var2.d).f());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 8:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    el9Var.C(I, hj2Var2, obj2);
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 9:
                                    el9Var = el9Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    p2 p2Var = (p2) el9Var.u(iZ, obj2);
                                    sod sodVarM = el9Var.m(iZ);
                                    hj2Var2.y(2);
                                    hj2Var2.e(p2Var, sodVarM, i25Var2);
                                    unsafe.putObject(obj2, el9Var.I(iZ) & 1048575, p2Var);
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 10:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    fqi.o(obj2, w(I), hj2Var2.g());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 11:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW9 = w(I);
                                    hj2Var2.y(0);
                                    fqi.m(obj2, jW9, ((gj2) hj2Var2.d).v());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 12:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.y(0);
                                    int i6 = ((gj2) hj2Var2.d).i();
                                    el9Var.l(iZ);
                                    fqi.m(obj2, w(I), i6);
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW10 = w(I);
                                    hj2Var2.y(5);
                                    fqi.m(obj2, jW10, ((gj2) hj2Var2.d).o());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 14:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW11 = w(I);
                                    hj2Var2.y(1);
                                    fqi.n(obj2, jW11, ((gj2) hj2Var2.d).p());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 15:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW12 = w(I);
                                    hj2Var2.y(0);
                                    fqi.m(obj2, jW12, ((gj2) hj2Var2.d).q());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 16:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    long jW13 = w(I);
                                    hj2Var2.y(0);
                                    fqi.n(obj2, jW13, ((gj2) hj2Var2.d).r());
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 17:
                                    el9Var = el9Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    p2 p2Var2 = (p2) el9Var.u(iZ, obj2);
                                    sod sodVarM2 = el9Var.m(iZ);
                                    hj2Var2.y(3);
                                    hj2Var2.d(p2Var2, sodVarM2, i25Var2);
                                    unsafe.putObject(obj2, el9Var.I(iZ) & 1048575, p2Var2);
                                    el9Var.F(iZ, obj2);
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 18:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.i(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 19:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.n(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 20:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.p(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 21:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.w(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 22:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.o(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 23:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.m(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 24:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.l(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 25:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var2.f(jy1Var.n(w(I), obj2));
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 26:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    try {
                                        el9Var.D(I, hj2Var2, obj2);
                                    } catch (m87 unused3) {
                                        pp6Var.getClass();
                                        if (bpiVarN == null) {
                                            bpiVarN = pp6Var.n(obj2);
                                        }
                                        if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN == null) {
                                                return;
                                            }
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 27:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        el9Var.B(obj2, I, hj2Var3, el9Var.m(iZ), i25Var);
                                        hj2Var2 = hj2Var3;
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                    } catch (m87 unused4) {
                                        hj2Var2 = hj2Var3;
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        pp6Var.getClass();
                                        if (bpiVarN == null) {
                                            bpiVarN = pp6Var.n(obj2);
                                        }
                                        if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN == null) {
                                                return;
                                            }
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 28:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.h(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 29:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.v(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 30:
                                    iArr = iArr2;
                                    i2 = i4;
                                    j67 j67VarN = jy1Var.n(w(I), obj2);
                                    hj2Var3.j(j67VarN);
                                    el9Var.l(iZ);
                                    apd.j(obj2, iA, j67VarN, bpiVarN, pp6Var);
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 31:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.q(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 32:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.r(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 33:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.s(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 34:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.t(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 35:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.i(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 36:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.n(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 37:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.p(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 38:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.w(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 39:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.o(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 40:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.m(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 41:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.l(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 42:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.f(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 43:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.v(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 44:
                                    iArr = iArr2;
                                    i2 = i4;
                                    j67 j67VarN2 = jy1Var.n(w(I), obj2);
                                    hj2Var3.j(j67VarN2);
                                    el9Var.l(iZ);
                                    apd.j(obj2, iA, j67VarN2, bpiVarN, pp6Var);
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 45:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.q(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 46:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.r(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 47:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.s(jy1Var.n(w(I), obj2));
                                    i25Var2 = i25Var;
                                    el9Var = el9Var;
                                    hj2Var2 = hj2Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 48:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        hj2Var3.t(jy1Var.n(w(I), obj2));
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        hj2Var2 = hj2Var3;
                                    } catch (m87 unused5) {
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        hj2Var2 = hj2Var3;
                                        pp6Var.getClass();
                                        if (bpiVarN == null) {
                                            bpiVarN = pp6Var.n(obj2);
                                        }
                                        if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN == null) {
                                                return;
                                            }
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 49:
                                    iArr = iArr2;
                                    i2 = i4;
                                    obj2 = obj;
                                    try {
                                        el9Var.A(obj2, w(I), hj2Var, el9Var.m(iZ), i25Var);
                                        hj2Var3 = hj2Var;
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        hj2Var2 = hj2Var3;
                                    } catch (m87 unused6) {
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        hj2Var2 = hj2Var;
                                        pp6Var.getClass();
                                        if (bpiVarN == null) {
                                            bpiVarN = pp6Var.n(obj2);
                                        }
                                        if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN == null) {
                                                return;
                                            }
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 50:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        el9Var.r(obj2, iZ, el9Var.b[(iZ / 3) << 1], i25Var3, hj2Var3);
                                        obj2 = obj;
                                        hj2Var2 = hj2Var;
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                    } catch (m87 unused7) {
                                        obj2 = obj;
                                        hj2Var2 = hj2Var;
                                        i25Var2 = i25Var;
                                        el9Var = el9Var;
                                        pp6Var.getClass();
                                        if (bpiVarN == null) {
                                            bpiVarN = pp6Var.n(obj2);
                                        }
                                        if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                el9Var.k(iArr[i5], obj2, bpiVarN);
                                                i5++;
                                            }
                                            if (bpiVarN == null) {
                                                return;
                                            }
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj;
                                        el9Var = el9Var;
                                        i = i2;
                                        while (i5 < i) {
                                            el9Var.k(iArr[i5], obj2, bpiVarN);
                                            i5++;
                                        }
                                        if (bpiVarN != null) {
                                            pp6Var.getClass();
                                            ((rv5) obj2).unknownFields = bpiVarN;
                                        }
                                        throw th;
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 51:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW14 = w(I);
                                    hj2Var3.y(1);
                                    fqi.o(obj2, jW14, Double.valueOf(((gj2) hj2Var3.d).h()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 52:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW15 = w(I);
                                    hj2Var3.y(5);
                                    fqi.o(obj2, jW15, Float.valueOf(((gj2) hj2Var3.d).l()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 53:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW16 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW16, Long.valueOf(((gj2) hj2Var3.d).n()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 54:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW17 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW17, Long.valueOf(((gj2) hj2Var3.d).w()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 55:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW18 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW18, Integer.valueOf(((gj2) hj2Var3.d).m()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 56:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW19 = w(I);
                                    hj2Var3.y(1);
                                    fqi.o(obj2, jW19, Long.valueOf(((gj2) hj2Var3.d).k()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 57:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW20 = w(I);
                                    hj2Var3.y(5);
                                    fqi.o(obj2, jW20, Integer.valueOf(((gj2) hj2Var3.d).j()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 58:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW21 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW21, Boolean.valueOf(((gj2) hj2Var3.d).f()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 59:
                                    iArr = iArr2;
                                    i2 = i4;
                                    el9Var.C(I, hj2Var3, obj2);
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 60:
                                    iArr = iArr2;
                                    i2 = i4;
                                    p2 p2Var3 = (p2) el9Var.v(iA, iZ, obj2);
                                    sod sodVarM3 = el9Var.m(iZ);
                                    hj2Var3.y(2);
                                    hj2Var3.e(p2Var3, sodVarM3, i25Var3);
                                    unsafe.putObject(obj2, el9Var.I(iZ) & 1048575, p2Var3);
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 61:
                                    iArr = iArr2;
                                    i2 = i4;
                                    fqi.o(obj2, w(I), hj2Var3.g());
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 62:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW22 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW22, Integer.valueOf(((gj2) hj2Var3.d).v()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 63:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hj2Var3.y(0);
                                    int i7 = ((gj2) hj2Var3.d).i();
                                    el9Var.l(iZ);
                                    fqi.o(obj2, w(I), Integer.valueOf(i7));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 64:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW23 = w(I);
                                    hj2Var3.y(5);
                                    fqi.o(obj2, jW23, Integer.valueOf(((gj2) hj2Var3.d).o()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 65:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW24 = w(I);
                                    hj2Var3.y(1);
                                    fqi.o(obj2, jW24, Long.valueOf(((gj2) hj2Var3.d).p()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 66:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW25 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW25, Integer.valueOf(((gj2) hj2Var3.d).q()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 67:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jW26 = w(I);
                                    hj2Var3.y(0);
                                    fqi.o(obj2, jW26, Long.valueOf(((gj2) hj2Var3.d).r()));
                                    el9Var.G(iA, iZ, obj2);
                                    hj2Var2 = hj2Var3;
                                    i25Var2 = i25Var3;
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                case 68:
                                    try {
                                        p2 p2Var4 = (p2) el9Var.v(iA, iZ, obj2);
                                        sod sodVarM4 = el9Var.m(iZ);
                                        hj2Var3.y(3);
                                        hj2Var3.d(p2Var4, sodVarM4, i25Var3);
                                        iArr = iArr2;
                                        i2 = i4;
                                        try {
                                            try {
                                                unsafe.putObject(obj2, el9Var.I(iZ) & 1048575, p2Var4);
                                                el9Var.G(iA, iZ, obj2);
                                                hj2Var2 = hj2Var3;
                                                i25Var2 = i25Var3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                el9Var = el9Var;
                                                i = i2;
                                                while (i5 < i) {
                                                    el9Var.k(iArr[i5], obj2, bpiVarN);
                                                    i5++;
                                                }
                                                if (bpiVarN != null) {
                                                    pp6Var.getClass();
                                                    ((rv5) obj2).unknownFields = bpiVarN;
                                                }
                                                throw th;
                                            }
                                        } catch (m87 unused8) {
                                            hj2Var2 = hj2Var3;
                                            i25Var2 = i25Var3;
                                            pp6Var.getClass();
                                            if (bpiVarN == null) {
                                                bpiVarN = pp6Var.n(obj2);
                                            }
                                            if (!pp6Var.u(0, hj2Var2, bpiVarN)) {
                                                i3 = i2;
                                                while (i5 < i3) {
                                                    el9Var.k(iArr[i5], obj2, bpiVarN);
                                                    i5++;
                                                }
                                                if (bpiVarN == null) {
                                                    return;
                                                }
                                                ((rv5) obj2).unknownFields = bpiVarN;
                                            }
                                        }
                                    } catch (m87 unused9) {
                                        iArr = iArr2;
                                        i2 = i4;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iArr = iArr2;
                                        i2 = i4;
                                    }
                                    hj2Var3 = hj2Var2;
                                    i25Var3 = i25Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    el9Var = el9Var;
                                    break;
                                default:
                                    if (bpiVarN == null) {
                                        bpiVarN = pp6Var.n(obj2);
                                    }
                                    if (pp6Var.u(0, hj2Var3, bpiVarN)) {
                                        iArr = iArr2;
                                        i2 = i4;
                                        hj2Var2 = hj2Var3;
                                        i25Var2 = i25Var3;
                                        hj2Var3 = hj2Var2;
                                        i25Var3 = i25Var2;
                                        iArr2 = iArr;
                                        i4 = i2;
                                        el9Var = el9Var;
                                    } else {
                                        while (i5 < i4) {
                                            el9Var.k(iArr2[i5], obj2, bpiVarN);
                                            i5++;
                                        }
                                        if (bpiVarN == null) {
                                            return;
                                        }
                                    }
                                    break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            el9Var = el9Var;
                            iArr = iArr2;
                            i2 = i4;
                        }
                    } catch (m87 unused10) {
                        iArr = iArr2;
                        i2 = i4;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        el9Var.k(iArr2[i5], obj2, bpiVarN);
                        i5++;
                    }
                    if (bpiVarN == null) {
                        return;
                    } else {
                        pp6Var.getClass();
                    }
                } else {
                    pp6Var.getClass();
                    if (bpiVarN == null) {
                        bpiVarN = pp6Var.n(obj2);
                    }
                    if (!pp6Var.u(0, hj2Var3, bpiVarN)) {
                        while (i5 < i4) {
                            el9Var.k(iArr2[i5], obj2, bpiVarN);
                            i5++;
                        }
                        if (bpiVarN == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                el9Var = el9Var;
                iArr = iArr2;
                i = i4;
            }
        }
        ((rv5) obj2).unknownFields = bpiVarN;
    }

    @Override // defpackage.sod
    public final int g(rv5 rv5Var) {
        int i;
        int iA;
        int length = this.a.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int I = I(i2);
            int iH = H(I);
            if (iH <= 50 || iH >= 69) {
                long j = I & 1048575;
                int iHashCode2 = 37;
                switch (iH) {
                    case 0:
                        i = iHashCode * 53;
                        iA = m67.a(Double.doubleToLongBits(fqi.c.b(j, rv5Var)));
                        iHashCode = i + iA;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iA = Float.floatToIntBits(fqi.c.c(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        iA = m67.a(fqi.g(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        iA = m67.a(fqi.g(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        iA = m67.a(fqi.g(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case 7:
                        int i3 = iHashCode * 53;
                        boolean zA = fqi.c.a(j, rv5Var);
                        byte[] bArr = m67.a;
                        iHashCode = i3 + (zA ? 1231 : 1237);
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iA = ((String) fqi.h(j, rv5Var)).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 9:
                        Object objH = fqi.h(j, rv5Var);
                        if (objH != null) {
                            iHashCode2 = objH.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iA = fqi.h(j, rv5Var).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        iA = m67.a(fqi.g(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iA = fqi.f(j, rv5Var);
                        iHashCode = i + iA;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        iA = m67.a(fqi.g(j, rv5Var));
                        iHashCode = i + iA;
                        break;
                    case 17:
                        Object objH2 = fqi.h(j, rv5Var);
                        if (objH2 != null) {
                            iHashCode2 = objH2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iA = fqi.h(j, rv5Var).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iA = fqi.h(j, rv5Var).hashCode();
                        iHashCode = i + iA;
                        break;
                }
            }
        }
        int i4 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i4 >= iArr.length) {
                this.j.getClass();
                return rv5Var.unknownFields.hashCode() + (iHashCode * 53);
            }
            int i5 = iArr[i4];
            if (!q(0, i5, rv5Var)) {
                iHashCode = fqi.h(I(i5) & 1048575, rv5Var).hashCode() + (iHashCode * 53);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x04c9  */
    @Override // defpackage.sod
    public final int h(rv5 rv5Var) {
        int i;
        int iG;
        int iG2;
        int iG3;
        int i2;
        int iG4;
        int i3;
        int iG5;
        int iG6;
        int iG7;
        int iN;
        int iG8;
        int iA;
        int iG9;
        int iA2;
        int iC;
        int iG10;
        int size;
        int i4;
        int iG11;
        int iN2;
        int iH;
        int iG12;
        int size2;
        int iG13;
        int iA3;
        int iG14;
        int iG15;
        int i5;
        int iG16;
        int i6;
        int iG17;
        int iN3;
        el9 el9Var = this;
        rv5 rv5Var2 = rv5Var;
        int i7 = 0;
        int i8 = 0;
        int iB = 0;
        int i9 = 1048575;
        while (true) {
            int[] iArr = el9Var.a;
            if (i7 >= iArr.length) {
                el9Var.j.getClass();
                return rv5Var2.unknownFields.b() + iB;
            }
            int I = el9Var.I(i7);
            int iH2 = H(I);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & 1048575;
            Unsafe unsafe = l;
            if (iH2 <= 17) {
                if (i12 != i9) {
                    i8 = i12 == 1048575 ? 0 : unsafe.getInt(rv5Var2, i12);
                    i9 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            long j = I & 1048575;
            if (iH2 >= ua5.t.q) {
                byte b = ua5.u.q;
            }
            switch (iH2) {
                case 0:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG = bz.g(i10);
                        iC = iG + 8;
                        iB += iC;
                    }
                    break;
                case 1:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG2 = bz.g(i10);
                        iG6 = iG2 + 4;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 2:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        long j2 = unsafe.getLong(rv5Var2, j);
                        iG3 = bz.g(i10);
                        i2 = bz.i(j2);
                        iB += i2 + iG3;
                    }
                    el9Var = this;
                    break;
                case 3:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        long j3 = unsafe.getLong(rv5Var2, j);
                        iG3 = bz.g(i10);
                        i2 = bz.i(j3);
                        iB += i2 + iG3;
                    }
                    el9Var = this;
                    break;
                case 4:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        int i13 = unsafe.getInt(rv5Var2, j);
                        iG4 = bz.g(i10);
                        i3 = bz.i(i13);
                        iB += i3 + iG4;
                    }
                    el9Var = this;
                    break;
                case 5:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG5 = bz.g(i10);
                        iG6 = iG5 + 8;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 6:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG2 = bz.g(i10);
                        iG6 = iG2 + 4;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 7:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG6 = bz.g(i10) + 1;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 8:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        Object object = unsafe.getObject(rv5Var2, j);
                        if (object instanceof st1) {
                            iG7 = bz.g(i10);
                            iN = ((st1) object).size();
                        } else {
                            iG7 = bz.g(i10);
                            iN = uvi.a.N((String) object);
                        }
                        iB = cg5.b(iN, iN, iG7, iB);
                    }
                    el9Var = this;
                    break;
                case 9:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        Object object2 = unsafe.getObject(rv5Var2, j);
                        sod sodVarM = el9Var.m(i7);
                        Class cls = apd.a;
                        iG8 = bz.g(i10);
                        iA = ((p2) object2).a(sodVarM);
                        iB = cg5.b(iA, iA, iG8, iB);
                    }
                    break;
                case 10:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        st1 st1Var = (st1) unsafe.getObject(rv5Var2, j);
                        int iG18 = bz.g(i10);
                        int size3 = st1Var.size();
                        iB = cg5.b(size3, size3, iG18, iB);
                    }
                    el9Var = this;
                    break;
                case 11:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        int i14 = unsafe.getInt(rv5Var2, j);
                        iG4 = bz.g(i10);
                        i3 = bz.h(i14);
                        iB += i3 + iG4;
                    }
                    el9Var = this;
                    break;
                case 12:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        int i15 = unsafe.getInt(rv5Var2, j);
                        iG4 = bz.g(i10);
                        i3 = bz.i(i15);
                        iB += i3 + iG4;
                    }
                    el9Var = this;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG2 = bz.g(i10);
                        iG6 = iG2 + 4;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 14:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        iG5 = bz.g(i10);
                        iG6 = iG5 + 8;
                        iB += iG6;
                    }
                    el9Var = this;
                    rv5Var2 = rv5Var;
                    break;
                case 15:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        int i16 = unsafe.getInt(rv5Var2, j);
                        iG4 = bz.g(i10);
                        i3 = bz.h((i16 << 1) ^ (i16 >> 31));
                        iB += i3 + iG4;
                    }
                    el9Var = this;
                    break;
                case 16:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        long j4 = unsafe.getLong(rv5Var2, j);
                        iG3 = bz.g(i10);
                        i2 = bz.i((j4 << 1) ^ (j4 >> 63));
                        iB += i2 + iG3;
                    }
                    el9Var = this;
                    break;
                case 17:
                    if (el9Var.o(rv5Var2, i7, i9, i8, i)) {
                        p2 p2Var = (p2) unsafe.getObject(rv5Var2, j);
                        sod sodVarM2 = el9Var.m(i7);
                        Class cls2 = apd.a;
                        iG9 = bz.g(i10) << 1;
                        iA2 = p2Var.a(sodVarM2);
                        iC = iA2 + iG9;
                        iB += iC;
                    }
                    break;
                case 18:
                    iC = apd.c(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 19:
                    iC = apd.b(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(rv5Var2, j);
                    Class cls3 = apd.a;
                    if (list.size() == 0) {
                        iG10 = 0;
                    } else {
                        iG10 = (bz.g(i10) * list.size()) + apd.e(list);
                    }
                    iB += iG10;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls4 = apd.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = apd.i(list2);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls5 = apd.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = apd.d(list3);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 23:
                    iC = apd.c(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 24:
                    iC = apd.b(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls6 = apd.a;
                    int size4 = list4.size();
                    iB += size4 == 0 ? 0 : (bz.g(i10) + 1) * size4;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls7 = apd.a;
                    int size5 = list5.size();
                    if (size5 != 0) {
                        iG10 = bz.g(i10) * size5;
                        for (int i17 = 0; i17 < size5; i17++) {
                            Object obj = list5.get(i17);
                            if (obj instanceof st1) {
                                iN2 = ((st1) obj).size();
                                iH = bz.h(iN2);
                            } else {
                                iN2 = uvi.a.N((String) obj);
                                iH = bz.h(iN2);
                            }
                            iG10 = iH + iN2 + iG10;
                        }
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(rv5Var2, j);
                    sod sodVarM3 = el9Var.m(i7);
                    Class cls8 = apd.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iG12 = 0;
                    } else {
                        iG12 = bz.g(i10) * size6;
                        for (int i18 = 0; i18 < size6; i18++) {
                            int iA4 = ((p2) list6.get(i18)).a(sodVarM3);
                            iG12 += bz.h(iA4) + iA4;
                        }
                    }
                    iB += iG12;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls9 = apd.a;
                    int size7 = list7.size();
                    if (size7 != 0) {
                        iG10 = bz.g(i10) * size7;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int size8 = ((st1) list7.get(i19)).size();
                            iG10 += bz.h(size8) + size8;
                        }
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls10 = apd.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = apd.h(list8);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls11 = apd.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = apd.a(list9);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 31:
                    iC = apd.b(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 32:
                    iC = apd.c(i10, (List) unsafe.getObject(rv5Var2, j));
                    iB += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls12 = apd.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = apd.f(list10);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls13 = apd.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = apd.g(list11);
                        iG11 = bz.g(i10);
                        iG10 = (iG11 * size) + i4;
                    } else {
                        iG10 = 0;
                    }
                    iB += iG10;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls14 = apd.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls15 = apd.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 37:
                    size2 = apd.e((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 38:
                    size2 = apd.i((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 39:
                    size2 = apd.d((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls16 = apd.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls17 = apd.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls18 = apd.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 43:
                    size2 = apd.h((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 44:
                    size2 = apd.a((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls19 = apd.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(rv5Var2, j);
                    Class cls20 = apd.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 47:
                    size2 = apd.f((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 48:
                    size2 = apd.g((List) unsafe.getObject(rv5Var2, j));
                    if (size2 > 0) {
                        iG13 = bz.g(i10);
                        iB = cg5.b(size2, iG13, size2, iB);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(rv5Var2, j);
                    sod sodVarM4 = el9Var.m(i7);
                    Class cls21 = apd.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i20 = 0; i20 < size9; i20++) {
                            iA3 += ((p2) list19.get(i20)).a(sodVarM4) + (bz.g(i10) << 1);
                        }
                    }
                    iB += iA3;
                    break;
                case 50:
                    kj8 kj8Var = (kj8) unsafe.getObject(rv5Var2, j);
                    fj8 fj8Var = (fj8) el9Var.b[(i7 / 3) << 1];
                    if (kj8Var.isEmpty()) {
                        iG10 = 0;
                    } else {
                        iG10 = 0;
                        for (Map.Entry entry : kj8Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int iG19 = bz.g(i10);
                            int iA5 = fj8.a(fj8Var.a, key, value);
                            iG10 = cg5.b(iA5, iA5, iG19, iG10);
                        }
                    }
                    iB += iG10;
                    break;
                case 51:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG = bz.g(i10);
                        iC = iG + 8;
                        iB += iC;
                    }
                    break;
                case 52:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG14 = bz.g(i10);
                        iC = iG14 + 4;
                        iB += iC;
                    }
                    break;
                case 53:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        long jY = y(j, rv5Var2);
                        iG15 = bz.g(i10);
                        i5 = bz.i(jY);
                        iB += i5 + iG15;
                    }
                    break;
                case 54:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        long jY2 = y(j, rv5Var2);
                        iG15 = bz.g(i10);
                        i5 = bz.i(jY2);
                        iB += i5 + iG15;
                    }
                    break;
                case 55:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        int iX = x(j, rv5Var2);
                        iG16 = bz.g(i10);
                        i6 = bz.i(iX);
                        iC = i6 + iG16;
                        iB += iC;
                    }
                    break;
                case 56:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG = bz.g(i10);
                        iC = iG + 8;
                        iB += iC;
                    }
                    break;
                case 57:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG14 = bz.g(i10);
                        iC = iG14 + 4;
                        iB += iC;
                    }
                    break;
                case 58:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iC = bz.g(i10) + 1;
                        iB += iC;
                    }
                    break;
                case 59:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        Object object3 = unsafe.getObject(rv5Var2, j);
                        if (object3 instanceof st1) {
                            iG17 = bz.g(i10);
                            iN3 = ((st1) object3).size();
                        } else {
                            iG17 = bz.g(i10);
                            iN3 = uvi.a.N((String) object3);
                        }
                        iB = cg5.b(iN3, iN3, iG17, iB);
                    }
                    break;
                case 60:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        Object object4 = unsafe.getObject(rv5Var2, j);
                        sod sodVarM5 = el9Var.m(i7);
                        Class cls22 = apd.a;
                        iG8 = bz.g(i10);
                        iA = ((p2) object4).a(sodVarM5);
                        iB = cg5.b(iA, iA, iG8, iB);
                    }
                    break;
                case 61:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        st1 st1Var2 = (st1) unsafe.getObject(rv5Var2, j);
                        int iG20 = bz.g(i10);
                        int size10 = st1Var2.size();
                        iB = cg5.b(size10, size10, iG20, iB);
                    }
                    break;
                case 62:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        int iX2 = x(j, rv5Var2);
                        iG16 = bz.g(i10);
                        i6 = bz.h(iX2);
                        iC = i6 + iG16;
                        iB += iC;
                    }
                    break;
                case 63:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        int iX3 = x(j, rv5Var2);
                        iG16 = bz.g(i10);
                        i6 = bz.i(iX3);
                        iC = i6 + iG16;
                        iB += iC;
                    }
                    break;
                case 64:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG14 = bz.g(i10);
                        iC = iG14 + 4;
                        iB += iC;
                    }
                    break;
                case 65:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        iG = bz.g(i10);
                        iC = iG + 8;
                        iB += iC;
                    }
                    break;
                case 66:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        int iX4 = x(j, rv5Var2);
                        iG16 = bz.g(i10);
                        i6 = bz.h((iX4 << 1) ^ (iX4 >> 31));
                        iC = i6 + iG16;
                        iB += iC;
                    }
                    break;
                case 67:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        long jY3 = y(j, rv5Var2);
                        iG15 = bz.g(i10);
                        i5 = bz.i((jY3 << 1) ^ (jY3 >> 63));
                        iB += i5 + iG15;
                    }
                    break;
                case 68:
                    if (el9Var.q(i10, i7, rv5Var2)) {
                        p2 p2Var2 = (p2) unsafe.getObject(rv5Var2, j);
                        sod sodVarM6 = el9Var.m(i7);
                        Class cls23 = apd.a;
                        iG9 = bz.g(i10) << 1;
                        iA2 = p2Var2.a(sodVarM6);
                        iC = iA2 + iG9;
                        iB += iC;
                    }
                    break;
            }
            i7 += 3;
        }
    }

    @Override // defpackage.sod
    public final void i(Object obj, p26 p26Var) throws IOException {
        int i;
        el9 el9Var = this;
        int[] iArr = el9Var.a;
        int length = iArr.length;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int I = el9Var.I(i4);
            int i6 = iArr[i4];
            int iH = H(I);
            Unsafe unsafe = l;
            if (iH <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = i8 == i2 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = I & i2;
            int i9 = 1;
            switch (iH) {
                case 0:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).w(i6, Double.doubleToRawLongBits(fqi.c.b(j, obj)));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).u(i6, Float.floatToRawIntBits(fqi.c.c(j, obj)));
                    }
                    break;
                case 2:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).G(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).G(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).y(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).w(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).u(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).r(i6, fqi.c.a(j, obj));
                    }
                    break;
                case 8:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((bz) p26Var.t).B(i6, (String) object);
                        } else {
                            ((bz) p26Var.t).s(i6, (st1) object);
                        }
                    }
                    break;
                case 9:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        p26Var.H(i6, unsafe.getObject(obj, j), el9Var.m(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).s(i6, (st1) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).E(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).y(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).u(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        ((bz) p26Var.t).w(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((bz) p26Var.t).E(i6, (i10 << 1) ^ (i10 >> 31));
                    }
                    break;
                case 16:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((bz) p26Var.t).G(i6, (j2 << 1) ^ (j2 >> 63));
                    }
                    break;
                case 17:
                    if (el9Var.o(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        sod sodVarM = el9Var.m(i4);
                        p26Var.getClass();
                        bz bzVar = (bz) p26Var.t;
                        bzVar.D(i6, 3);
                        sodVarM.i((p2) object2, p26Var);
                        bzVar.D(i6, 4);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    apd.n(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    apd.r(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    apd.t(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    apd.z(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    apd.s(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    apd.q(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    apd.p(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    apd.m(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    int i11 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = apd.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        p26Var.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ((bz) p26Var.t).B(i11, (String) list.get(i12));
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 27:
                    int i13 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    sod sodVarM2 = el9Var.m(i4);
                    Class cls2 = apd.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        p26Var.getClass();
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            p26Var.H(i13, list2.get(i14), sodVarM2);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 28:
                    int i15 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = apd.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        p26Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((bz) p26Var.t).s(i15, (st1) list3.get(i16));
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 29:
                    apd.y(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 30:
                    apd.o(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 31:
                    apd.u(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 32:
                    apd.v(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 33:
                    apd.w(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    apd.x(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 35:
                    apd.n(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 36:
                    apd.r(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 37:
                    apd.t(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 38:
                    apd.z(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 39:
                    apd.s(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 40:
                    apd.q(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 41:
                    apd.p(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 42:
                    apd.m(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 43:
                    apd.y(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 44:
                    apd.o(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 45:
                    apd.u(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 46:
                    apd.v(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 47:
                    apd.w(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 48:
                    apd.x(iArr[i4], (List) unsafe.getObject(obj, j), p26Var, true);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 49:
                    int i17 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    sod sodVarM3 = el9Var.m(i4);
                    Class cls4 = apd.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        p26Var.getClass();
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            p2 p2Var = (p2) list4.get(i18);
                            bz bzVar2 = (bz) p26Var.t;
                            bzVar2.D(i17, 3);
                            sodVarM3.i(p2Var, p26Var);
                            bzVar2.D(i17, 4);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        ai2 ai2Var = ((fj8) el9Var.b[(i4 / 3) << 1]).a;
                        bz bzVar3 = (bz) p26Var.t;
                        bzVar3.getClass();
                        for (Map.Entry entry : ((kj8) object3).entrySet()) {
                            bzVar3.D(i6, 2);
                            bzVar3.F(fj8.a(ai2Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ra5.b(bzVar3, (gbk) ai2Var.t, i9, key);
                            ra5.b(bzVar3, (kbk) ai2Var.u, 2, value);
                            i9 = 1;
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 51:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).w(i6, Double.doubleToRawLongBits(((Double) fqi.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 52:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).u(i6, Float.floatToRawIntBits(((Float) fqi.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 53:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).G(i6, y(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 54:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).G(i6, y(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 55:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).y(i6, x(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 56:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).w(i6, y(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 57:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).u(i6, x(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 58:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).r(i6, ((Boolean) fqi.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 59:
                    if (el9Var.q(i6, i4, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            ((bz) p26Var.t).B(i6, (String) object4);
                        } else {
                            ((bz) p26Var.t).s(i6, (st1) object4);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 60:
                    if (el9Var.q(i6, i4, obj)) {
                        p26Var.H(i6, unsafe.getObject(obj, j), el9Var.m(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 61:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).s(i6, (st1) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 62:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).E(i6, x(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 63:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).y(i6, x(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 64:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).u(i6, x(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 65:
                    if (el9Var.q(i6, i4, obj)) {
                        ((bz) p26Var.t).w(i6, y(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 66:
                    if (el9Var.q(i6, i4, obj)) {
                        int iX = x(j, obj);
                        ((bz) p26Var.t).E(i6, (iX << 1) ^ (iX >> 31));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 67:
                    if (el9Var.q(i6, i4, obj)) {
                        long jY = y(j, obj);
                        ((bz) p26Var.t).G(i6, (jY << 1) ^ (jY >> 63));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 68:
                    if (el9Var.q(i6, i4, obj)) {
                        Object object5 = unsafe.getObject(obj, j);
                        sod sodVarM4 = el9Var.m(i4);
                        p26Var.getClass();
                        bz bzVar4 = (bz) p26Var.t;
                        bzVar4.D(i6, 3);
                        sodVarM4.i((p2) object5, p26Var);
                        bzVar4.D(i6, 4);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                default:
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
            }
            el9Var = this;
            i4 += 3;
            i2 = 1048575;
        }
        el9Var.j.getClass();
        ((rv5) obj).unknownFields.d(p26Var);
    }

    public final boolean j(rv5 rv5Var, rv5 rv5Var2, int i) {
        return n(i, rv5Var) == n(i, rv5Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (fqi.h(I(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        w46.o();
    }

    public final sod m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        sod sodVar = (sod) objArr[i2];
        if (sodVar != null) {
            return sodVar;
        }
        sod sodVarA = xfc.b.a((Class) objArr[i2 + 1]);
        objArr[i2] = sodVarA;
        return sodVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if ((fqi.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int I = I(i);
        long j2 = 1048575 & I;
        switch (H(I)) {
            case 0:
                if (Double.doubleToRawLongBits(fqi.c.b(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(fqi.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (fqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (fqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (fqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return fqi.c.a(j2, obj);
            case 8:
                Object objH = fqi.h(j2, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof st1) {
                    return !st1.t.equals(objH);
                }
                vbd.q();
                return false;
            case 9:
                if (fqi.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !st1.t.equals(fqi.h(j2, obj));
            case 11:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (fqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (fqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (fqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (fqi.h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                vbd.q();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return fqi.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void r(Object obj, int i, Object obj2, i25 i25Var, hj2 hj2Var) {
        long jI = I(i) & 1048575;
        Object objH = fqi.h(jI, obj);
        if (objH == null) {
            objH = kj8.t.b();
            fqi.o(obj, jI, objH);
        } else if (!((kj8) objH).q) {
            kj8 kj8VarB = kj8.t.b();
            kj8 kj8Var = (kj8) objH;
            if (!kj8Var.isEmpty()) {
                kj8 kj8VarB2 = !kj8VarB.q ? kj8VarB.b() : kj8VarB;
                kj8VarB2.a();
                if (!kj8Var.isEmpty()) {
                    kj8VarB2.putAll(kj8Var);
                }
            }
            fqi.o(obj, jI, kj8VarB);
            objH = kj8VarB;
        }
        kj8 kj8Var2 = (kj8) objH;
        ai2 ai2Var = ((fj8) obj2).a;
        hj2Var.y(2);
        gj2 gj2Var = (gj2) hj2Var.d;
        int iE = gj2Var.e(gj2Var.v());
        zpb zpbVar = (zpb) ai2Var.v;
        Object objK = "";
        Object objK2 = zpbVar;
        while (true) {
            try {
                int iA = hj2Var.a();
                if (iA == Integer.MAX_VALUE || gj2Var.c()) {
                    break;
                }
                if (iA == 1) {
                    objK = hj2Var.k((gbk) ai2Var.t, null, null);
                } else if (iA != 2) {
                    try {
                        if (!hj2Var.z()) {
                            throw new p87("Unable to parse map entry.");
                        }
                        continue;
                    } catch (m87 e) {
                        if (!hj2Var.z()) {
                            throw new p87("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objK2 = hj2Var.k((kbk) ai2Var.u, zpbVar.getClass(), i25Var);
                }
            } catch (Throwable th) {
                gj2Var.d(iE);
                throw th;
            }
        }
        kj8Var2.put(objK, objK2);
        gj2Var.d(iE);
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                w46.e(this.a[i], obj2);
                return;
            }
            sod sodVarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    rv5 rv5VarD = sodVarM.d();
                    sodVarM.a(rv5VarD, object);
                    unsafe.putObject(obj, jI, rv5VarD);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                F(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!p(object2)) {
                rv5 rv5VarD2 = sodVarM.d();
                sodVarM.a(rv5VarD2, object2);
                unsafe.putObject(obj, jI, rv5VarD2);
                object2 = rv5VarD2;
            }
            sodVarM.a(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                w46.e(iArr[i], obj2);
                return;
            }
            sod sodVarM = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    rv5 rv5VarD = sodVarM.d();
                    sodVarM.a(rv5VarD, object);
                    unsafe.putObject(obj, jI, rv5VarD);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                G(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!p(object2)) {
                rv5 rv5VarD2 = sodVarM.d();
                sodVarM.a(rv5VarD2, object2);
                unsafe.putObject(obj, jI, rv5VarD2);
                object2 = rv5VarD2;
            }
            sodVarM.a(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        sod sodVarM = m(i);
        long jI = I(i) & 1048575;
        if (!n(i, obj)) {
            return sodVarM.d();
        }
        Object object = l.getObject(obj, jI);
        if (p(object)) {
            return object;
        }
        rv5 rv5VarD = sodVarM.d();
        if (object != null) {
            sodVarM.a(rv5VarD, object);
        }
        return rv5VarD;
    }

    public final Object v(int i, int i2, Object obj) {
        sod sodVarM = m(i2);
        if (!q(i, i2, obj)) {
            return sodVarM.d();
        }
        Object object = l.getObject(obj, I(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        rv5 rv5VarD = sodVarM.d();
        if (object != null) {
            sodVarM.a(rv5VarD, object);
        }
        return rv5VarD;
    }

    public final int z(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
