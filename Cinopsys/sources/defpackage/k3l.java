package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class k3l implements x3l {
    public static final int[] i = new int[0];
    public static final Unsafe j = a5l.d();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final dzk e;
    public final int[] f;
    public final int g;
    public final int h;

    public k3l(int[] iArr, Object[] objArr, int i2, int i3, dzk dzkVar, int[] iArr2, int i4, int i5, dyk dykVar, iyk iykVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.f = iArr2;
        this.g = i4;
        this.h = i5;
        this.e = dzkVar;
    }

    public static Field D(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbT = tb2.t("Field ", str, " for ", name, " not found. Known fields are ");
            sbT.append(string);
            throw new RuntimeException(sbT.toString(), e);
        }
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof a1l) {
            return ((a1l) obj).h();
        }
        return true;
    }

    public static final int r(byte[] bArr, int i2, int i3, q5l q5lVar, Class cls, ie0 ie0Var) {
        q5l q5lVar2 = q5l.u;
        switch (q5lVar.ordinal()) {
            case 0:
                int i4 = i2 + 8;
                ie0Var.c = Double.valueOf(Double.longBitsToDouble(c2i.c0(i2, bArr)));
                return i4;
            case 1:
                int i5 = i2 + 4;
                ie0Var.c = Float.valueOf(Float.intBitsToFloat(c2i.H(i2, bArr)));
                return i5;
            case 2:
            case 3:
                int iY = c2i.Y(bArr, i2, ie0Var);
                ie0Var.c = Long.valueOf(ie0Var.b);
                return iY;
            case 4:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iV = c2i.V(bArr, i2, ie0Var);
                ie0Var.c = Integer.valueOf(ie0Var.a);
                return iV;
            case 5:
            case 15:
                int i6 = i2 + 8;
                ie0Var.c = Long.valueOf(c2i.c0(i2, bArr));
                return i6;
            case 6:
            case 14:
                int i7 = i2 + 4;
                ie0Var.c = Integer.valueOf(c2i.H(i2, bArr));
                return i7;
            case 7:
                int iY2 = c2i.Y(bArr, i2, ie0Var);
                ie0Var.c = Boolean.valueOf(ie0Var.b != 0);
                return iY2;
            case 8:
                return c2i.T(bArr, i2, ie0Var);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return c2i.N(p3l.b.a(cls), bArr, i2, i3, ie0Var);
            case 11:
                return c2i.E(bArr, i2, ie0Var);
            case 16:
                int iV2 = c2i.V(bArr, i2, ie0Var);
                ie0Var.c = Integer.valueOf(v7h.u0(ie0Var.a));
                return iV2;
            case 17:
                int iY3 = c2i.Y(bArr, i2, ie0Var);
                long j2 = ie0Var.b;
                ie0Var.c = Long.valueOf((j2 >>> 1) ^ (-(1 & j2)));
                return iY3;
        }
    }

    public static int t(long j2, Object obj) {
        return ((Integer) a5l.c(j2, obj)).intValue();
    }

    public static int v(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long x(long j2, Object obj) {
        return ((Long) a5l.c(j2, obj)).longValue();
    }

    public final Object A(int i2) {
        return this.b[(i2 / 3) << 1];
    }

    public final Object B(int i2, Object obj) {
        x3l x3lVarZ = z(i2);
        int iW = w(i2) & 1048575;
        if (!n(i2, obj)) {
            return x3lVarZ.b();
        }
        Object object = j.getObject(obj, iW);
        if (p(object)) {
            return object;
        }
        a1l a1lVarB = x3lVarZ.b();
        if (object != null) {
            x3lVarZ.f(a1lVarB, object);
        }
        return a1lVarB;
    }

    public final Object C(int i2, int i3, Object obj) {
        x3l x3lVarZ = z(i3);
        if (!q(i2, i3, obj)) {
            return x3lVarZ.b();
        }
        Object object = j.getObject(obj, w(i3) & 1048575);
        if (p(object)) {
            return object;
        }
        a1l a1lVarB = x3lVarZ.b();
        if (object != null) {
            x3lVarZ.f(a1lVarB, object);
        }
        return a1lVarB;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[SYNTHETIC] */
    @Override // defpackage.x3l
    public final void a(Object obj) {
        if (!p(obj)) {
            return;
        }
        if (obj instanceof a1l) {
            a1l a1lVar = (a1l) obj;
            a1lVar.g();
            a1lVar.zza = 0;
            a1lVar.e();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                t4l t4lVar = ((a1l) obj).zzc;
                if (t4lVar.e) {
                    t4lVar.e = false;
                    return;
                }
                return;
            }
            int iW = w(i2);
            int i3 = 1048575 & iW;
            int iV = v(iW);
            long j2 = i3;
            Unsafe unsafe = j;
            if (iV != 9) {
                if (iV != 60 && iV != 68) {
                    switch (iV) {
                        case 17:
                            if (n(i2, obj)) {
                                z(i2).a(unsafe.getObject(obj, j2));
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
                            ((ezk) ((l1l) a5l.c(j2, obj))).d();
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((y2l) object).c();
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (q(iArr[i2], i2, obj)) {
                    z(i2).a(unsafe.getObject(obj, j2));
                }
            } else if (n(i2, obj)) {
                z(i2).a(unsafe.getObject(obj, j2));
            }
            i2 += 3;
        }
    }

    @Override // defpackage.x3l
    public final a1l b() {
        return ((a1l) this.e).n();
    }

    @Override // defpackage.x3l
    public final boolean c(Object obj) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.g) {
            int i7 = this.f[i4];
            int iW = this.w(i7);
            int[] iArr = this.a;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i5 = j.getInt(obj, i9);
                }
                i3 = i5;
                i2 = i9;
            } else {
                i2 = i6;
                i3 = i5;
            }
            k3l k3lVar = this;
            Object obj2 = obj;
            if ((268435456 & iW) == 0 || k3lVar.o(obj2, i7, i2, i3, i10)) {
                int iV = v(iW);
                if (iV != 9 && iV != 17) {
                    if (iV != 27) {
                        if (iV == 60 || iV == 68) {
                            if (!k3lVar.q(iArr[i7], i7, obj2) || k3lVar.z(i7).c(a5l.c(iW & 1048575, obj2))) {
                                i4++;
                                this = k3lVar;
                                obj = obj2;
                                i6 = i2;
                                i5 = i3;
                            }
                        } else if (iV != 49) {
                            if (iV == 50) {
                                y2l y2lVar = (y2l) a5l.c(iW & 1048575, obj2);
                                if (!y2lVar.isEmpty() && ((q5l) ((w2l) k3lVar.A(i7)).c().u).b() == s5l.A) {
                                    x3l x3lVarA = null;
                                    for (Object obj3 : y2lVar.values()) {
                                        if (x3lVarA == null) {
                                            x3lVarA = p3l.b.a(obj3.getClass());
                                        }
                                        if (!x3lVarA.c(obj3)) {
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                            i4++;
                            this = k3lVar;
                            obj = obj2;
                            i6 = i2;
                            i5 = i3;
                        }
                    }
                    List list = (List) a5l.c(iW & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        x3l x3lVarZ = k3lVar.z(i7);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (x3lVarZ.c(list.get(i11))) {
                            }
                        }
                    }
                    i4++;
                    this = k3lVar;
                    obj = obj2;
                    i6 = i2;
                    i5 = i3;
                } else if (!k3lVar.o(obj2, i7, i2, i3, i10) || k3lVar.z(i7).c(a5l.c(iW & 1048575, obj2))) {
                    i4++;
                    this = k3lVar;
                    obj = obj2;
                    i6 = i2;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01cf A[SYNTHETIC] */
    @Override // defpackage.x3l
    public final boolean d(a1l a1lVar, a1l a1lVar2) {
        boolean zE;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int iW = w(i2);
                int iV = v(iW);
                if (iV <= 50 || iV >= 69) {
                    long j2 = iW & 1048575;
                    switch (iV) {
                        case 0:
                            if (m(a1lVar, a1lVar2, i2)) {
                                cqi cqiVar = a5l.c;
                                if (Double.doubleToLongBits(cqiVar.i(j2, a1lVar)) != Double.doubleToLongBits(cqiVar.i(j2, a1lVar2))) {
                                }
                            }
                            break;
                        case 1:
                            if (m(a1lVar, a1lVar2, i2)) {
                                cqi cqiVar2 = a5l.c;
                                if (Float.floatToIntBits(cqiVar2.k(j2, a1lVar)) != Float.floatToIntBits(cqiVar2.k(j2, a1lVar2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.b(j2, a1lVar) != a5l.b(j2, a1lVar2)) {
                            }
                            break;
                        case 3:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.b(j2, a1lVar) != a5l.b(j2, a1lVar2)) {
                            }
                            break;
                        case 4:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case 5:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.b(j2, a1lVar) != a5l.b(j2, a1lVar2)) {
                            }
                            break;
                        case 6:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case 7:
                            if (m(a1lVar, a1lVar2, i2)) {
                                cqi cqiVar3 = a5l.c;
                                if (cqiVar3.t(j2, a1lVar) != cqiVar3.t(j2, a1lVar2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!m(a1lVar, a1lVar2, i2) || !z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2))) {
                            }
                            break;
                        case 9:
                            if (!m(a1lVar, a1lVar2, i2) || !z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2))) {
                            }
                            break;
                        case 10:
                            if (!m(a1lVar, a1lVar2, i2) || !z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2))) {
                            }
                            break;
                        case 11:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case 12:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case 14:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.b(j2, a1lVar) != a5l.b(j2, a1lVar2)) {
                            }
                            break;
                        case 15:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.a(j2, a1lVar) != a5l.a(j2, a1lVar2)) {
                            }
                            break;
                        case 16:
                            if (!m(a1lVar, a1lVar2, i2) || a5l.b(j2, a1lVar) != a5l.b(j2, a1lVar2)) {
                            }
                            break;
                        case 17:
                            if (!m(a1lVar, a1lVar2, i2) || !z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2))) {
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
                            zE = z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2));
                            if (zE) {
                            }
                            break;
                        case 50:
                            zE = z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2));
                            if (zE) {
                            }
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
                            long j3 = iArr[i2 + 2] & 1048575;
                            if (a5l.a(j3, a1lVar) == a5l.a(j3, a1lVar2) && z3l.e(a5l.c(j2, a1lVar), a5l.c(j2, a1lVar2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i2 += 3;
            } else {
                int i3 = this.h;
                while (true) {
                    int[] iArr2 = this.f;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j4 = iArr[i4 + 2] & 1048575;
                        if (a5l.a(j4, a1lVar) != a5l.a(j4, a1lVar2)) {
                            return false;
                        }
                        if (!q(0, i4, a1lVar)) {
                            long jW = w(i4) & 1048575;
                            if (z3l.e(a5l.c(jW, a1lVar), a5l.c(jW, a1lVar2))) {
                            }
                        }
                        i3++;
                    } else if (a1lVar.zzc.equals(a1lVar2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.x3l
    public final void e(Object obj, byte[] bArr, int i2, int i3, ie0 ie0Var) {
        s(obj, bArr, i2, i3, 0, ie0Var);
    }

    @Override // defpackage.x3l
    public final void f(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            ds.i("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                z3l.o(obj, obj2);
                return;
            }
            int iW = w(i2);
            int i3 = iW & 1048575;
            int iV = v(iW);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iV) {
                case 0:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        cqi cqiVar = a5l.c;
                        cqiVar.o(obj3, j2, cqiVar.i(j2, obj2));
                        l(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        cqi cqiVar2 = a5l.c;
                        cqiVar2.r(obj3, j2, cqiVar2.k(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.c.b.putLong(obj3, j2, a5l.b(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.c.b.putLong(obj3, j2, a5l.b(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.c.b.putLong(obj3, j2, a5l.b(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        cqi cqiVar3 = a5l.c;
                        cqiVar3.n(obj3, j2, cqiVar3.t(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.h(obj3, j2, a5l.c(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    j(i2, obj3, obj2);
                    continue;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.h(obj3, j2, a5l.c(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.c.b.putLong(obj3, j2, a5l.b(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (n(i2, obj2)) {
                        a5l.g(obj3, j2, a5l.a(j2, obj2));
                        l(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (n(i2, obj2)) {
                        obj3 = obj;
                        a5l.c.b.putLong(obj3, j2, a5l.b(j2, obj2));
                        l(i2, obj3);
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 17:
                    j(i2, obj, obj2);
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
                    l1l l1lVarG = (l1l) a5l.c(j2, obj);
                    l1l l1lVar = (l1l) a5l.c(j2, obj2);
                    int size = l1lVarG.size();
                    int size2 = l1lVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!((ezk) l1lVarG).e()) {
                            l1lVarG = l1lVarG.g(size2 + size);
                        }
                        l1lVarG.addAll(l1lVar);
                    }
                    if (size > 0) {
                        l1lVar = l1lVarG;
                    }
                    a5l.h(obj, j2, l1lVar);
                    break;
                case 50:
                    dyk dykVar = z3l.a;
                    y2l y2lVarB = (y2l) a5l.c(j2, obj);
                    y2l y2lVar = (y2l) a5l.c(j2, obj2);
                    if (!y2lVar.isEmpty()) {
                        if (!y2lVarB.f()) {
                            y2lVarB = y2lVarB.b();
                        }
                        y2lVarB.d(y2lVar);
                    }
                    a5l.h(obj, j2, y2lVarB);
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
                    if (q(i4, i2, obj2)) {
                        a5l.h(obj, j2, a5l.c(j2, obj2));
                        a5l.g(obj, iArr[i2 + 2] & 1048575, i4);
                    }
                    break;
                case 60:
                    k(i2, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i4, i2, obj2)) {
                        a5l.h(obj, j2, a5l.c(j2, obj2));
                        a5l.g(obj, iArr[i2 + 2] & 1048575, i4);
                    }
                    break;
                case 68:
                    k(i2, obj, obj2);
                    break;
            }
            obj3 = obj;
            i2 += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.x3l
    public final int g(a1l a1lVar) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int i4;
        int i5;
        int iHashCode = 0;
        for (int i6 = 0; i6 < this.a.length; i6 += 3) {
            int iW = w(i6);
            int iV = v(iW);
            if (iV <= 50 || iV >= 69) {
                long j2 = iW & 1048575;
                int iHashCode2 = 37;
                switch (iV) {
                    case 0:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(a5l.c.i(j2, a1lVar));
                        byte[] bArr = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 1:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(a5l.c.k(j2, a1lVar));
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 2:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = a5l.b(j2, a1lVar);
                        byte[] bArr2 = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 3:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = a5l.b(j2, a1lVar);
                        byte[] bArr3 = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 4:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 5:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = a5l.b(j2, a1lVar);
                        byte[] bArr4 = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 6:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 7:
                        i2 = iHashCode * 53;
                        boolean zT = a5l.c.t(j2, a1lVar);
                        byte[] bArr5 = m1l.a;
                        i4 = zT ? 1231 : 1237;
                        iHashCode = i2 + i4;
                        break;
                    case 8:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = ((String) a5l.c(j2, a1lVar)).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 9:
                        i5 = iHashCode * 53;
                        Object objC = a5l.c(j2, a1lVar);
                        if (objC != null) {
                            iHashCode2 = objC.hashCode();
                        }
                        iHashCode = i5 + iHashCode2;
                        break;
                    case 10:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.c(j2, a1lVar).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 11:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 12:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 14:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = a5l.b(j2, a1lVar);
                        byte[] bArr6 = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 15:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.a(j2, a1lVar);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 16:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = a5l.b(j2, a1lVar);
                        byte[] bArr7 = m1l.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 17:
                        i5 = iHashCode * 53;
                        Object objC2 = a5l.c(j2, a1lVar);
                        if (objC2 != null) {
                            iHashCode2 = objC2.hashCode();
                        }
                        iHashCode = i5 + iHashCode2;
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
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.c(j2, a1lVar).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 50:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = a5l.c(j2, a1lVar).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.h;
        while (true) {
            int[] iArr = this.f;
            if (i7 >= iArr.length) {
                return a1lVar.zzc.hashCode() + (iHashCode * 53);
            }
            int i8 = iArr[i7];
            if (!q(0, i8, a1lVar)) {
                iHashCode = a5l.c(w(i8) & 1048575, a1lVar).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
    }

    @Override // defpackage.x3l
    public final void h(Object obj, b0l b0lVar) throws kj2 {
        int i2;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                ((a1l) obj).zzc.d(b0lVar);
                return;
            }
            int iW = w(i5);
            int iV = v(iW);
            int i7 = iArr[i5];
            Unsafe unsafe = j;
            if (iV <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iW & i3;
            switch (iV) {
                case 0:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).u(i7, Double.doubleToRawLongBits(a5l.c.i(j2, obj)));
                    }
                    break;
                case 1:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).s(i7, Float.floatToRawIntBits(a5l.c.k(j2, obj)));
                    }
                    break;
                case 2:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).C(i7, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).C(i7, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).w(i7, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).u(i7, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).s(i7, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    if (o(obj, i5, i4, i6, i2)) {
                        boolean zT = a5l.c.t(j2, obj);
                        ij2 ij2Var = (ij2) b0lVar.t;
                        ij2Var.B(i7 << 3);
                        ij2Var.q(zT ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (o(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ij2 ij2Var2 = (ij2) b0lVar.t;
                            ij2Var2.B((i7 << 3) | 2);
                            ij2Var2.y((String) object);
                        } else {
                            rzk rzkVar = (rzk) object;
                            ij2 ij2Var3 = (ij2) b0lVar.t;
                            ij2Var3.B((i7 << 3) | 2);
                            ij2Var3.B(rzkVar.e());
                            rzkVar.k(ij2Var3);
                        }
                    }
                    break;
                case 9:
                    if (o(obj, i5, i4, i6, i2)) {
                        b0lVar.c(i7, unsafe.getObject(obj, j2), z(i5));
                    }
                    break;
                case 10:
                    if (o(obj, i5, i4, i6, i2)) {
                        rzk rzkVar2 = (rzk) unsafe.getObject(obj, j2);
                        ij2 ij2Var4 = (ij2) b0lVar.t;
                        ij2Var4.B((i7 << 3) | 2);
                        ij2Var4.B(rzkVar2.e());
                        rzkVar2.k(ij2Var4);
                    }
                    break;
                case 11:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).A(i7, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).w(i7, unsafe.getInt(obj, j2));
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).s(i7, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    if (o(obj, i5, i4, i6, i2)) {
                        ((ij2) b0lVar.t).u(i7, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    if (o(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j2);
                        ((ij2) b0lVar.t).A(i7, (i10 << 1) ^ (i10 >> 31));
                    }
                    break;
                case 16:
                    if (o(obj, i5, i4, i6, i2)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((ij2) b0lVar.t).C(i7, (j3 << 1) ^ (j3 >> 63));
                    }
                    break;
                case 17:
                    if (o(obj, i5, i4, i6, i2)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        x3l x3lVarZ = z(i5);
                        ij2 ij2Var5 = (ij2) b0lVar.t;
                        ij2Var5.z(i7, 3);
                        x3lVarZ.h((dzk) object2, b0lVar);
                        ij2Var5.z(i7, 4);
                    }
                    break;
                case 18:
                    z3l.q(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 19:
                    z3l.u(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 20:
                    z3l.w(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 21:
                    z3l.d(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 22:
                    z3l.v(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 23:
                    z3l.t(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 24:
                    z3l.s(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 25:
                    z3l.p(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 26:
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j2);
                    dyk dykVar = z3l.a;
                    if (list != null && !list.isEmpty()) {
                        b0lVar.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ij2 ij2Var6 = (ij2) b0lVar.t;
                            String str = (String) list.get(i12);
                            ij2Var6.B((i11 << 3) | 2);
                            ij2Var6.y(str);
                        }
                    }
                    break;
                case 27:
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    x3l x3lVarZ2 = z(i5);
                    dyk dykVar2 = z3l.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            b0lVar.c(i13, list2.get(i14), x3lVarZ2);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    dyk dykVar3 = z3l.a;
                    if (list3 != null && !list3.isEmpty()) {
                        b0lVar.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ij2 ij2Var7 = (ij2) b0lVar.t;
                            rzk rzkVar3 = (rzk) list3.get(i16);
                            ij2Var7.B((i15 << 3) | 2);
                            ij2Var7.B(rzkVar3.e());
                            rzkVar3.k(ij2Var7);
                        }
                    }
                    break;
                case 29:
                    z3l.c(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 30:
                    z3l.r(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 31:
                    z3l.x(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 32:
                    z3l.y(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 33:
                    z3l.a(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 34:
                    z3l.b(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, false);
                    break;
                case 35:
                    z3l.q(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 36:
                    z3l.u(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 37:
                    z3l.w(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 38:
                    z3l.d(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 39:
                    z3l.v(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 40:
                    z3l.t(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 41:
                    z3l.s(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 42:
                    z3l.p(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 43:
                    z3l.c(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 44:
                    z3l.r(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 45:
                    z3l.x(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 46:
                    z3l.y(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 47:
                    z3l.a(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 48:
                    z3l.b(iArr[i5], (List) unsafe.getObject(obj, j2), b0lVar, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    x3l x3lVarZ3 = z(i5);
                    dyk dykVar4 = z3l.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            Object obj2 = list4.get(i18);
                            ij2 ij2Var8 = (ij2) b0lVar.t;
                            ij2Var8.z(i17, 3);
                            x3lVarZ3.h((dzk) obj2, b0lVar);
                            ij2Var8.z(i17, 4);
                        }
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j2);
                    if (object3 != null) {
                        qzk qzkVarC = ((w2l) A(i5)).c();
                        b0lVar.getClass();
                        for (Map.Entry entry : ((y2l) object3).entrySet()) {
                            ij2 ij2Var9 = (ij2) b0lVar.t;
                            ij2Var9.z(i7, 2);
                            ij2Var9.B(w2l.b(qzkVarC, entry.getKey(), entry.getValue()));
                            w2l.d(ij2Var9, qzkVarC, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case 51:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).u(i7, Double.doubleToRawLongBits(((Double) a5l.c(j2, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).s(i7, Float.floatToRawIntBits(((Float) a5l.c(j2, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).C(i7, x(j2, obj));
                    }
                    break;
                case 54:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).C(i7, x(j2, obj));
                    }
                    break;
                case 55:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).w(i7, t(j2, obj));
                    }
                    break;
                case 56:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).u(i7, x(j2, obj));
                    }
                    break;
                case 57:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).s(i7, t(j2, obj));
                    }
                    break;
                case 58:
                    if (q(i7, i5, obj)) {
                        boolean zBooleanValue = ((Boolean) a5l.c(j2, obj)).booleanValue();
                        ij2 ij2Var10 = (ij2) b0lVar.t;
                        ij2Var10.B(i7 << 3);
                        ij2Var10.q(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (q(i7, i5, obj)) {
                        Object object4 = unsafe.getObject(obj, j2);
                        if (object4 instanceof String) {
                            ij2 ij2Var11 = (ij2) b0lVar.t;
                            ij2Var11.B((i7 << 3) | 2);
                            ij2Var11.y((String) object4);
                        } else {
                            rzk rzkVar4 = (rzk) object4;
                            ij2 ij2Var12 = (ij2) b0lVar.t;
                            ij2Var12.B((i7 << 3) | 2);
                            ij2Var12.B(rzkVar4.e());
                            rzkVar4.k(ij2Var12);
                        }
                    }
                    break;
                case 60:
                    if (q(i7, i5, obj)) {
                        b0lVar.c(i7, unsafe.getObject(obj, j2), z(i5));
                    }
                    break;
                case 61:
                    if (q(i7, i5, obj)) {
                        rzk rzkVar5 = (rzk) unsafe.getObject(obj, j2);
                        ij2 ij2Var13 = (ij2) b0lVar.t;
                        ij2Var13.B((i7 << 3) | 2);
                        ij2Var13.B(rzkVar5.e());
                        rzkVar5.k(ij2Var13);
                    }
                    break;
                case 62:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).A(i7, t(j2, obj));
                    }
                    break;
                case 63:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).w(i7, t(j2, obj));
                    }
                    break;
                case 64:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).s(i7, t(j2, obj));
                    }
                    break;
                case 65:
                    if (q(i7, i5, obj)) {
                        ((ij2) b0lVar.t).u(i7, x(j2, obj));
                    }
                    break;
                case 66:
                    if (q(i7, i5, obj)) {
                        int iT = t(j2, obj);
                        ((ij2) b0lVar.t).A(i7, (iT << 1) ^ (iT >> 31));
                    }
                    break;
                case 67:
                    if (q(i7, i5, obj)) {
                        long jX = x(j2, obj);
                        ((ij2) b0lVar.t).C(i7, (jX << 1) ^ (jX >> 63));
                    }
                    break;
                case 68:
                    if (q(i7, i5, obj)) {
                        Object object5 = unsafe.getObject(obj, j2);
                        x3l x3lVarZ4 = z(i5);
                        ij2 ij2Var14 = (ij2) b0lVar.t;
                        ij2Var14.z(i7, 3);
                        x3lVarZ4.h((dzk) object5, b0lVar);
                        ij2Var14.z(i7, 4);
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x04df  */
    /* JADX WARN: Code duplicated, block: B:240:0x0618  */
    /* JADX WARN: Code duplicated, block: B:252:0x0668  */
    /* JADX WARN: Code duplicated, block: B:255:0x0675  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad  */
    @Override // defpackage.x3l
    public final int i(a1l a1lVar) {
        int i2;
        int iE;
        int iF;
        int iE2;
        int iN;
        int iE3;
        int iC;
        int iE4;
        int iT;
        int iH;
        int iE5;
        int iC2;
        int iE6;
        int size;
        int iN2;
        int iE7;
        int iN3;
        int iE8;
        int size2;
        int iE9;
        int iC3;
        int iE10;
        int iN4;
        a1l a1lVar2 = a1lVar;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iE11 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return a1lVar2.zzc.a() + iE11;
            }
            int iW = w(i5);
            int iV = v(iW);
            int i7 = iArr[i5];
            int i8 = iArr[i5 + 2];
            int i9 = i8 & i3;
            Unsafe unsafe = j;
            if (iV <= 17) {
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(a1lVar2, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            int i10 = iW & i3;
            if (iV >= q0l.t.q) {
                byte b = q0l.u.q;
            }
            long j2 = i10;
            switch (iV) {
                case 0:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    break;
                case 1:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 2:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        long j3 = unsafe.getLong(a1lVar2, j2);
                        iE = ij2.E(i7 << 3);
                        iF = ij2.F(j3);
                        iH = iF + iE;
                        iE11 += iH;
                    }
                    break;
                case 3:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        long j4 = unsafe.getLong(a1lVar2, j2);
                        iE = ij2.E(i7 << 3);
                        iF = ij2.F(j4);
                        iH = iF + iE;
                        iE11 += iH;
                    }
                    break;
                case 4:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        long j5 = unsafe.getInt(a1lVar2, j2);
                        iE = ij2.E(i7 << 3);
                        iF = ij2.F(j5);
                        iH = iF + iE;
                        iE11 += iH;
                    }
                    break;
                case 5:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 6:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 7:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 1, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 8:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(a1lVar2, j2);
                        if (object instanceof rzk) {
                            iE2 = ij2.E(i11);
                            iN = ((rzk) object).e();
                        } else {
                            iE2 = ij2.E(i11);
                            int i12 = l5l.a;
                            iN = e9e.N((String) object);
                        }
                        iE11 = q8k.f(iN, iN, iE2, iE11);
                    }
                    break;
                case 9:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        Object object2 = unsafe.getObject(a1lVar2, j2);
                        x3l x3lVarZ = z(i5);
                        dyk dykVar = z3l.a;
                        iE3 = ij2.E(i7 << 3);
                        iC = ((dzk) object2).c(x3lVarZ);
                        iE11 = q8k.f(iC, iC, iE3, iE11);
                    }
                    break;
                case 10:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        rzk rzkVar = (rzk) unsafe.getObject(a1lVar2, j2);
                        iE2 = ij2.E(i7 << 3);
                        iN = rzkVar.e();
                        iE11 = q8k.f(iN, iN, iE2, iE11);
                    }
                    break;
                case 11:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(unsafe.getInt(a1lVar2, j2), ij2.E(i7 << 3), iE11);
                    }
                    break;
                case 12:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        long j6 = unsafe.getInt(a1lVar2, j2);
                        iE = ij2.E(i7 << 3);
                        iF = ij2.F(j6);
                        iH = iF + iE;
                        iE11 += iH;
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 14:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    a1lVar2 = a1lVar;
                    break;
                case 15:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        int i13 = unsafe.getInt(a1lVar2, j2);
                        iE4 = ij2.E(i7 << 3);
                        iT = (i13 << 1) ^ (i13 >> 31);
                        iE11 = q8k.e(iT, iE4, iE11);
                    }
                    break;
                case 16:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        long j7 = unsafe.getLong(a1lVar2, j2);
                        iE = ij2.E(i7 << 3);
                        iF = ij2.F((j7 << 1) ^ (j7 >> 63));
                        iH = iF + iE;
                        iE11 += iH;
                    }
                    break;
                case 17:
                    if (o(a1lVar2, i5, i4, i6, i2)) {
                        dzk dzkVar = (dzk) unsafe.getObject(a1lVar2, j2);
                        x3l x3lVarZ2 = z(i5);
                        dyk dykVar2 = z3l.a;
                        iE5 = ij2.E(i7 << 3) << 1;
                        iC2 = dzkVar.c(x3lVarZ2);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 18:
                    iH = z3l.h(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 19:
                    iH = z3l.g(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar3 = z3l.a;
                    if (list.size() == 0) {
                        iE6 = 0;
                    } else {
                        iE6 = (ij2.E(i7 << 3) * list.size()) + z3l.j(list);
                    }
                    iE11 += iE6;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar4 = z3l.a;
                    size = list2.size();
                    if (size != 0) {
                        iN2 = z3l.n(list2);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar5 = z3l.a;
                    size = list3.size();
                    if (size != 0) {
                        iN2 = z3l.i(list3);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 23:
                    iH = z3l.h(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 24:
                    iH = z3l.g(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar6 = z3l.a;
                    int size3 = list4.size();
                    iE11 += size3 == 0 ? 0 : (ij2.E(i7 << 3) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar7 = z3l.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        iE6 = ij2.E(i7 << 3) * size4;
                        for (int i14 = 0; i14 < size4; i14++) {
                            Object obj = list5.get(i14);
                            if (obj instanceof rzk) {
                                iN3 = ((rzk) obj).e();
                            } else {
                                int i15 = l5l.a;
                                iN3 = e9e.N((String) obj);
                            }
                            iE6 = q8k.e(iN3, iN3, iE6);
                        }
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(a1lVar2, j2);
                    x3l x3lVarZ3 = z(i5);
                    dyk dykVar8 = z3l.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iE8 = 0;
                    } else {
                        iE8 = ij2.E(i7 << 3) * size5;
                        for (int i16 = 0; i16 < size5; i16++) {
                            int iC4 = ((dzk) list6.get(i16)).c(x3lVarZ3);
                            iE8 = q8k.e(iC4, iC4, iE8);
                        }
                    }
                    iE11 += iE8;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar9 = z3l.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        iE6 = ij2.E(i7 << 3) * size6;
                        for (int i17 = 0; i17 < list7.size(); i17++) {
                            int iE12 = ((rzk) list7.get(i17)).e();
                            iE6 = q8k.e(iE12, iE12, iE6);
                        }
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar10 = z3l.a;
                    size = list8.size();
                    if (size != 0) {
                        iN2 = z3l.m(list8);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar11 = z3l.a;
                    size = list9.size();
                    if (size != 0) {
                        iN2 = z3l.f(list9);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 31:
                    iH = z3l.g(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 32:
                    iH = z3l.h(i7, (List) unsafe.getObject(a1lVar2, j2));
                    iE11 += iH;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar12 = z3l.a;
                    size = list10.size();
                    if (size != 0) {
                        iN2 = z3l.k(list10);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar13 = z3l.a;
                    size = list11.size();
                    if (size != 0) {
                        iN2 = z3l.l(list11);
                        iE7 = ij2.E(i7 << 3);
                        iE6 = (iE7 * size) + iN2;
                    } else {
                        iE6 = 0;
                    }
                    iE11 += iE6;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar14 = z3l.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar15 = z3l.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 37:
                    size2 = z3l.j((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 38:
                    size2 = z3l.n((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 39:
                    size2 = z3l.i((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar16 = z3l.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar17 = z3l.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar18 = z3l.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 43:
                    size2 = z3l.m((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 44:
                    size2 = z3l.f((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar19 = z3l.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(a1lVar2, j2);
                    dyk dykVar20 = z3l.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 47:
                    size2 = z3l.k((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 48:
                    size2 = z3l.l((List) unsafe.getObject(a1lVar2, j2));
                    if (size2 > 0) {
                        iE9 = ij2.E(i7 << 3);
                        iE11 = q8k.f(size2, iE9, size2, iE11);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(a1lVar2, j2);
                    x3l x3lVarZ4 = z(i5);
                    dyk dykVar21 = z3l.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iC3 = 0;
                    } else {
                        iC3 = 0;
                        for (int i18 = 0; i18 < size7; i18++) {
                            iC3 += ((dzk) list19.get(i18)).c(x3lVarZ4) + (ij2.E(i7 << 3) << 1);
                        }
                    }
                    iE11 += iC3;
                    break;
                case 50:
                    y2l y2lVar = (y2l) unsafe.getObject(a1lVar2, j2);
                    w2l w2lVar = (w2l) A(i5);
                    if (y2lVar.isEmpty()) {
                        iE6 = 0;
                    } else {
                        iE6 = 0;
                        for (Map.Entry entry : y2lVar.entrySet()) {
                            iE6 += w2lVar.a(i7, entry.getKey(), entry.getValue());
                        }
                    }
                    iE11 += iE6;
                    break;
                case 51:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    break;
                case 52:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    break;
                case 53:
                    if (q(i7, i5, a1lVar2)) {
                        long jX = x(j2, a1lVar2);
                        iE5 = ij2.E(i7 << 3);
                        iC2 = ij2.F(jX);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 54:
                    if (q(i7, i5, a1lVar2)) {
                        long jX2 = x(j2, a1lVar2);
                        iE5 = ij2.E(i7 << 3);
                        iC2 = ij2.F(jX2);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 55:
                    if (q(i7, i5, a1lVar2)) {
                        long jT = t(j2, a1lVar2);
                        iE5 = ij2.E(i7 << 3);
                        iC2 = ij2.F(jT);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 56:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    break;
                case 57:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    break;
                case 58:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 1, iE11);
                    }
                    break;
                case 59:
                    if (q(i7, i5, a1lVar2)) {
                        int i19 = i7 << 3;
                        Object object3 = unsafe.getObject(a1lVar2, j2);
                        if (object3 instanceof rzk) {
                            iE10 = ij2.E(i19);
                            iN4 = ((rzk) object3).e();
                        } else {
                            iE10 = ij2.E(i19);
                            int i20 = l5l.a;
                            iN4 = e9e.N((String) object3);
                        }
                        iE11 = q8k.f(iN4, iN4, iE10, iE11);
                    }
                    break;
                case 60:
                    if (q(i7, i5, a1lVar2)) {
                        Object object4 = unsafe.getObject(a1lVar2, j2);
                        x3l x3lVarZ5 = z(i5);
                        dyk dykVar22 = z3l.a;
                        iE3 = ij2.E(i7 << 3);
                        iC = ((dzk) object4).c(x3lVarZ5);
                        iE11 = q8k.f(iC, iC, iE3, iE11);
                    }
                    break;
                case 61:
                    if (q(i7, i5, a1lVar2)) {
                        rzk rzkVar2 = (rzk) unsafe.getObject(a1lVar2, j2);
                        iE10 = ij2.E(i7 << 3);
                        iN4 = rzkVar2.e();
                        iE11 = q8k.f(iN4, iN4, iE10, iE11);
                    }
                    break;
                case 62:
                    if (q(i7, i5, a1lVar2)) {
                        iT = t(j2, a1lVar2);
                        iE4 = ij2.E(i7 << 3);
                        iE11 = q8k.e(iT, iE4, iE11);
                    }
                    break;
                case 63:
                    if (q(i7, i5, a1lVar2)) {
                        long jT2 = t(j2, a1lVar2);
                        iE5 = ij2.E(i7 << 3);
                        iC2 = ij2.F(jT2);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 64:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 4, iE11);
                    }
                    break;
                case 65:
                    if (q(i7, i5, a1lVar2)) {
                        iE11 = q8k.e(i7 << 3, 8, iE11);
                    }
                    break;
                case 66:
                    if (q(i7, i5, a1lVar2)) {
                        int iT2 = t(j2, a1lVar2);
                        iE11 = q8k.e((iT2 << 1) ^ (iT2 >> 31), ij2.E(i7 << 3), iE11);
                    }
                    break;
                case 67:
                    if (q(i7, i5, a1lVar2)) {
                        long jX3 = x(j2, a1lVar2);
                        iE5 = ij2.E(i7 << 3);
                        iC2 = ij2.F((jX3 << 1) ^ (jX3 >> 63));
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
                case 68:
                    if (q(i7, i5, a1lVar2)) {
                        dzk dzkVar2 = (dzk) unsafe.getObject(a1lVar2, j2);
                        x3l x3lVarZ6 = z(i5);
                        dyk dykVar23 = z3l.a;
                        iE5 = ij2.E(i7 << 3) << 1;
                        iC2 = dzkVar2.c(x3lVarZ6);
                        iH = iC2 + iE5;
                        iE11 += iH;
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
    }

    public final void j(int i2, Object obj, Object obj2) {
        if (n(i2, obj2)) {
            long jW = w(i2) & 1048575;
            Unsafe unsafe = j;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                ds.r(cg5.k(this.a[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            x3l x3lVarZ = z(i2);
            if (!n(i2, obj)) {
                if (p(object)) {
                    a1l a1lVarB = x3lVarZ.b();
                    x3lVarZ.f(a1lVarB, object);
                    unsafe.putObject(obj, jW, a1lVarB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                l(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!p(object2)) {
                a1l a1lVarB2 = x3lVarZ.b();
                x3lVarZ.f(a1lVarB2, object2);
                unsafe.putObject(obj, jW, a1lVarB2);
                object2 = a1lVarB2;
            }
            x3lVarZ.f(object2, object);
        }
    }

    public final void k(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (q(i3, i2, obj2)) {
            long jW = w(i2) & 1048575;
            Unsafe unsafe = j;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                ds.r(cg5.k(iArr[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            x3l x3lVarZ = z(i2);
            if (!q(i3, i2, obj)) {
                if (p(object)) {
                    a1l a1lVarB = x3lVarZ.b();
                    x3lVarZ.f(a1lVarB, object);
                    unsafe.putObject(obj, jW, a1lVarB);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                a5l.g(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!p(object2)) {
                a1l a1lVarB2 = x3lVarZ.b();
                x3lVarZ.f(a1lVarB2, object2);
                unsafe.putObject(obj, jW, a1lVarB2);
                object2 = a1lVarB2;
            }
            x3lVarZ.f(object2, object);
        }
    }

    public final void l(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = 1048575 & i3;
        if (j2 == 1048575) {
            return;
        }
        a5l.g(obj, j2, a5l.a(j2, obj) | (1 << (i3 >>> 20)));
    }

    public final boolean m(a1l a1lVar, a1l a1lVar2, int i2) {
        return n(i2, a1lVar) == n(i2, a1lVar2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5 A[RETURN] */
    public final boolean n(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = i3 & 1048575;
        if (j2 != 1048575) {
            if ((a5l.a(j2, obj) & (1 << (i3 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int iW = w(i2);
        long j3 = 1048575 & iW;
        switch (v(iW)) {
            case 0:
                if (Double.doubleToRawLongBits(a5l.c.i(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(a5l.c.k(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (a5l.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (a5l.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (a5l.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return a5l.c.t(j3, obj);
            case 8:
                Object objC = a5l.c(j3, obj);
                if (objC instanceof String) {
                    if (((String) objC).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objC instanceof rzk)) {
                    vbd.q();
                    return false;
                }
                if (rzk.t.equals(objC)) {
                    return false;
                }
                return true;
            case 9:
                if (a5l.c(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (rzk.t.equals(a5l.c(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (a5l.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (a5l.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (a5l.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (a5l.c(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                vbd.q();
                return false;
        }
    }

    public final boolean o(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return n(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final boolean q(int i2, int i3, Object obj) {
        return a5l.a((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37981. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int s(java.lang.Object r41, byte[] r42, int r43, int r44, int r45, defpackage.ie0 r46) {
        /*
            Method dump skipped, instruction units count: 3798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.s(java.lang.Object, byte[], int, int, int, ie0):int");
    }

    public final int u(int i2, int i3) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    public final int w(int i2) {
        return this.a[i2 + 1];
    }

    public final g1l y(int i2) {
        return (g1l) this.b[((i2 / 3) << 1) + 1];
    }

    public final x3l z(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        x3l x3lVar = (x3l) objArr[i3];
        if (x3lVar != null) {
            return x3lVar;
        }
        x3l x3lVarA = p3l.b.a((Class) objArr[i3 + 1]);
        objArr[i3] = x3lVarA;
        return x3lVarA;
    }
}
