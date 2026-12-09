package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class gpk implements mpk {
    public static final int[] j = new int[0];
    public static final Unsafe k = vpk.g();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ink e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;

    public gpk(int[] iArr, Object[] objArr, int i, int i2, ink inkVar, int[] iArr2, int i3, int i4, evg evgVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = inkVar instanceof gok;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.e = inkVar;
    }

    public static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof gok) {
            return ((gok) obj).g();
        }
        return true;
    }

    public static void m(Object obj) {
        if (l(obj)) {
            return;
        }
        ds.i("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static int n(long j2, Object obj) {
        return ((Integer) vpk.e(j2, obj)).intValue();
    }

    public static long o(long j2, Object obj) {
        return ((Long) vpk.e(j2, obj)).longValue();
    }

    public static final int w(byte[] bArr, int i, int i2, ypk ypkVar, Class cls, ie0 ie0Var) {
        ypk ypkVar2 = ypk.u;
        switch (ypkVar.ordinal()) {
            case 0:
                int i3 = i + 8;
                ie0Var.c = Double.valueOf(Double.longBitsToDouble(sqh.Y(i, bArr)));
                return i3;
            case 1:
                int i4 = i + 4;
                ie0Var.c = Float.valueOf(Float.intBitsToFloat(sqh.X(i, bArr)));
                return i4;
            case 2:
            case 3:
                int iW = sqh.W(bArr, i, ie0Var);
                ie0Var.c = Long.valueOf(ie0Var.b);
                return iW;
            case 4:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iO = sqh.O(bArr, i, ie0Var);
                ie0Var.c = Integer.valueOf(ie0Var.a);
                return iO;
            case 5:
            case 15:
                int i5 = i + 8;
                ie0Var.c = Long.valueOf(sqh.Y(i, bArr));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                ie0Var.c = Integer.valueOf(sqh.X(i, bArr));
                return i6;
            case 7:
                int iW2 = sqh.W(bArr, i, ie0Var);
                ie0Var.c = Boolean.valueOf(ie0Var.b != 0);
                return iW2;
            case 8:
                return sqh.Z(bArr, i, ie0Var);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return sqh.b0(jpk.b.a(cls), bArr, i, i2, ie0Var);
            case 11:
                return sqh.a0(bArr, i, ie0Var);
            case 16:
                int iO2 = sqh.O(bArr, i, ie0Var);
                int i7 = ie0Var.a;
                ie0Var.c = Integer.valueOf((i7 >>> 1) ^ (-(i7 & 1)));
                return iO2;
            case 17:
                int iW3 = sqh.W(bArr, i, ie0Var);
                long j2 = ie0Var.b;
                ie0Var.c = Long.valueOf((j2 >>> 1) ^ (-(j2 & 1)));
                return iW3;
        }
    }

    public static Field y(Class cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            tb2.A(sb, "Field ", str, " for ", name);
            fn2.h(tb2.q(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    public final void A(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (t(i2, i, obj2)) {
            long jB = b(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, jB);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            mpk mpkVarB = B(i);
            if (!t(i2, i, obj)) {
                if (l(object)) {
                    gok gokVarA = mpkVarB.a();
                    mpkVarB.e(gokVarA, object);
                    unsafe.putObject(obj, jB, gokVarA);
                } else {
                    unsafe.putObject(obj, jB, object);
                }
                u(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jB);
            if (!l(object2)) {
                gok gokVarA2 = mpkVarB.a();
                mpkVarB.e(gokVarA2, object2);
                unsafe.putObject(obj, jB, gokVarA2);
                object2 = gokVarA2;
            }
            mpkVarB.e(object2, object);
        }
    }

    public final mpk B(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        mpk mpkVar = (mpk) objArr[i2];
        if (mpkVar != null) {
            return mpkVar;
        }
        mpk mpkVarA = jpk.b.a((Class) objArr[i2 + 1]);
        objArr[i2] = mpkVarA;
        return mpkVarA;
    }

    public final Object C(int i) {
        return this.b[(i / 3) << 1];
    }

    public final mok D(int i) {
        return (mok) this.b[((i / 3) << 1) + 1];
    }

    public final Object E(int i, Object obj) {
        mpk mpkVarB = B(i);
        int iB = b(i) & 1048575;
        if (!r(i, obj)) {
            return mpkVarB.a();
        }
        Object object = k.getObject(obj, iB);
        if (l(object)) {
            return object;
        }
        gok gokVarA = mpkVarB.a();
        if (object != null) {
            mpkVarB.e(gokVarA, object);
        }
        return gokVarA;
    }

    public final void F(int i, Object obj, Object obj2) {
        k.putObject(obj, b(i) & 1048575, obj2);
        s(i, obj);
    }

    public final Object G(int i, int i2, Object obj) {
        mpk mpkVarB = B(i2);
        if (!t(i, i2, obj)) {
            return mpkVarB.a();
        }
        Object object = k.getObject(obj, b(i2) & 1048575);
        if (l(object)) {
            return object;
        }
        gok gokVarA = mpkVarB.a();
        if (object != null) {
            mpkVarB.e(gokVarA, object);
        }
        return gokVarA;
    }

    public final void H(int i, int i2, Object obj, Object obj2) {
        k.putObject(obj, b(i2) & 1048575, obj2);
        u(i, i2, obj);
    }

    public final Object I(Object obj, int i, Object obj2, Object obj3) {
        mok mokVarD;
        int i2 = this.a[i];
        Object objE = vpk.e(b(i) & 1048575, obj);
        if (objE == null || (mokVarD = D(i)) == null) {
            return obj2;
        }
        w1 w1VarD = ((zok) C(i)).d();
        Iterator it = ((apk) objE).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!mokVarD.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = xe8.H(obj3);
                }
                int iB = zok.b(w1VarD, entry.getKey(), entry.getValue());
                nnk nnkVar = onk.t;
                byte[] bArr = new byte[iB];
                rnk rnkVar = new rnk(iB, bArr);
                try {
                    zok.a(rnkVar, w1VarD, entry.getKey(), entry.getValue());
                    ((rpk) obj2).d((i2 << 3) | 2, nsh.w(rnkVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    w46.n(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final void J(int i, hj2 hj2Var, Object obj) {
        gj2 gj2Var = (gj2) hj2Var.d;
        long j2 = i & 1048575;
        if ((536870912 & i) != 0) {
            hj2Var.Q(2);
            vpk.f(obj, j2, gj2Var.V());
        } else if (!this.f) {
            vpk.f(obj, j2, hj2Var.Y());
        } else {
            hj2Var.Q(2);
            vpk.f(obj, j2, gj2Var.U());
        }
    }

    @Override // defpackage.mpk
    public final gok a() {
        return ((gok) this.e).i();
    }

    public final int b(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082 A[SYNTHETIC] */
    @Override // defpackage.mpk
    public final void c(Object obj) {
        if (!l(obj)) {
            return;
        }
        if (obj instanceof gok) {
            gok gokVar = (gok) obj;
            gokVar.l(Integer.MAX_VALUE);
            gokVar.zza = 0;
            gokVar.h();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                rpk rpkVar = ((gok) obj).zzc;
                if (rpkVar.e) {
                    rpkVar.e = false;
                    return;
                }
                return;
            }
            int iB = b(i);
            int i2 = 1048575 & iB;
            int i3 = (iB >>> 20) & 255;
            long j2 = i2;
            Unsafe unsafe = k;
            if (i3 != 9) {
                if (i3 != 60 && i3 != 68) {
                    switch (i3) {
                        case 17:
                            if (r(i, obj)) {
                                B(i).c(unsafe.getObject(obj, j2));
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
                            jnk jnkVar = (jnk) ((sok) vpk.e(j2, obj));
                            if (jnkVar.q) {
                                jnkVar.q = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((apk) object).d();
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (t(iArr[i], i, obj)) {
                    B(i).c(unsafe.getObject(obj, j2));
                }
            } else if (r(i, obj)) {
                B(i).c(unsafe.getObject(obj, j2));
            }
            i += 3;
        }
    }

    @Override // defpackage.mpk
    public final int d(gok gokVar) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.a.length; i5 += 3) {
            int iB = b(i5);
            int i6 = (iB >>> 20) & 255;
            if (i6 <= 50 || i6 >= 69) {
                long j2 = iB & 1048575;
                int iHashCode2 = 37;
                switch (i6) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(vpk.c.q(j2, gokVar));
                        byte[] bArr = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(vpk.c.m(j2, gokVar));
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = vpk.c(j2, gokVar);
                        byte[] bArr2 = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = vpk.c(j2, gokVar);
                        byte[] bArr3 = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = vpk.c(j2, gokVar);
                        byte[] bArr4 = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zJ = vpk.c.j(j2, gokVar);
                        byte[] bArr5 = qok.a;
                        i3 = zJ ? 1231 : 1237;
                        iHashCode = i + i3;
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = ((String) vpk.e(j2, gokVar)).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objE = vpk.e(j2, gokVar);
                        if (objE != null) {
                            iHashCode2 = objE.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.e(j2, gokVar).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = vpk.c(j2, gokVar);
                        byte[] bArr6 = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.a(j2, gokVar);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = vpk.c(j2, gokVar);
                        byte[] bArr7 = qok.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 17:
                        i4 = iHashCode * 53;
                        Object objE2 = vpk.e(j2, gokVar);
                        if (objE2 != null) {
                            iHashCode2 = objE2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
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
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.e(j2, gokVar).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = vpk.e(j2, gokVar).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i7 >= iArr.length) {
                return gokVar.zzc.hashCode() + (iHashCode * 53);
            }
            int i8 = iArr[i7];
            if (!t(0, i8, gokVar)) {
                iHashCode = vpk.e(b(i8) & 1048575, gokVar).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.mpk
    public final void e(Object obj, Object obj2) {
        Object obj3;
        m(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                rn3.g0(obj, obj2);
                return;
            }
            int iB = b(i);
            int i2 = iArr[i];
            long j2 = 1048575 & iB;
            switch ((iB >>> 20) & 255) {
                case 0:
                    if (!r(i, obj2)) {
                        obj3 = obj;
                    } else {
                        cqi cqiVar = vpk.c;
                        obj3 = obj;
                        cqiVar.s(obj3, j2, cqiVar.q(j2, obj2));
                        s(i, obj3);
                    }
                    break;
                case 1:
                    if (r(i, obj2)) {
                        cqi cqiVar2 = vpk.c;
                        cqiVar2.p(obj, j2, cqiVar2.m(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (r(i, obj2)) {
                        vpk.d(obj, j2, vpk.c(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (r(i, obj2)) {
                        vpk.d(obj, j2, vpk.c(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (r(i, obj2)) {
                        vpk.d(obj, j2, vpk.c(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (r(i, obj2)) {
                        cqi cqiVar3 = vpk.c;
                        cqiVar3.l(obj, j2, cqiVar3.j(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (r(i, obj2)) {
                        vpk.f(obj, j2, vpk.e(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    z(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (r(i, obj2)) {
                        vpk.f(obj, j2, vpk.e(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (r(i, obj2)) {
                        vpk.d(obj, j2, vpk.c(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (r(i, obj2)) {
                        vpk.b(obj, j2, vpk.a(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (r(i, obj2)) {
                        vpk.d(obj, j2, vpk.c(j2, obj2));
                        s(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    z(i, obj, obj2);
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
                    sok sokVarN = (sok) vpk.e(j2, obj);
                    sok sokVar = (sok) vpk.e(j2, obj2);
                    int size = sokVarN.size();
                    int size2 = sokVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!((jnk) sokVarN).q) {
                            sokVarN = sokVarN.n(size2 + size);
                        }
                        sokVarN.addAll(sokVar);
                    }
                    if (size > 0) {
                        sokVar = sokVarN;
                    }
                    vpk.f(obj, j2, sokVar);
                    obj3 = obj;
                    break;
                case 50:
                    vpk.f(obj, j2, v76.k0(vpk.e(j2, obj), vpk.e(j2, obj2)));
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
                    if (t(i2, i, obj2)) {
                        vpk.f(obj, j2, vpk.e(j2, obj2));
                        u(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    A(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i2, i, obj2)) {
                        vpk.f(obj, j2, vpk.e(j2, obj2));
                        u(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    A(i, obj, obj2);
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

    @Override // defpackage.mpk
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.h) {
            int i6 = this.g[i3];
            int iB = this.b(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = k.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            gpk gpkVar = this;
            Object obj2 = obj;
            if ((268435456 & iB) == 0 || gpkVar.q(obj2, i6, i, i2, i9)) {
                int i10 = (iB >>> 20) & 255;
                if (i10 != 9 && i10 != 17) {
                    if (i10 != 27) {
                        if (i10 == 60 || i10 == 68) {
                            if (!gpkVar.t(iArr[i6], i6, obj2) || gpkVar.B(i6).f(vpk.e(iB & 1048575, obj2))) {
                                i3++;
                                this = gpkVar;
                                obj = obj2;
                                i5 = i;
                                i4 = i2;
                            }
                        } else if (i10 != 49) {
                            if (i10 == 50) {
                                apk apkVar = (apk) vpk.e(iB & 1048575, obj2);
                                if (!apkVar.isEmpty() && ((ypk) ((zok) gpkVar.C(i6)).d().u).a() == zpk.A) {
                                    mpk mpkVarA = null;
                                    for (Object obj3 : apkVar.values()) {
                                        if (mpkVarA == null) {
                                            mpkVarA = jpk.b.a(((gok) obj3).getClass());
                                        }
                                        if (!mpkVarA.f(obj3)) {
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                            i3++;
                            this = gpkVar;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) vpk.e(iB & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        mpk mpkVarB = gpkVar.B(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (mpkVarB.f(list.get(i11))) {
                            }
                        }
                    }
                    i3++;
                    this = gpkVar;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else if (!gpkVar.q(obj2, i6, i, i2, i9) || gpkVar.B(i6).f(vpk.e(iB & 1048575, obj2))) {
                    i3++;
                    this = gpkVar;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01cf A[SYNTHETIC] */
    @Override // defpackage.mpk
    public final boolean g(gok gokVar, gok gokVar2) {
        boolean zL0;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iB = b(i);
                int i2 = (iB >>> 20) & 255;
                if (i2 <= 50 || i2 >= 69) {
                    long j2 = iB & 1048575;
                    switch (i2) {
                        case 0:
                            if (p(gokVar, gokVar2, i)) {
                                cqi cqiVar = vpk.c;
                                if (Double.doubleToLongBits(cqiVar.q(j2, gokVar)) != Double.doubleToLongBits(cqiVar.q(j2, gokVar2))) {
                                }
                            }
                            break;
                        case 1:
                            if (p(gokVar, gokVar2, i)) {
                                cqi cqiVar2 = vpk.c;
                                if (Float.floatToIntBits(cqiVar2.m(j2, gokVar)) != Float.floatToIntBits(cqiVar2.m(j2, gokVar2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!p(gokVar, gokVar2, i) || vpk.c(j2, gokVar) != vpk.c(j2, gokVar2)) {
                            }
                            break;
                        case 3:
                            if (!p(gokVar, gokVar2, i) || vpk.c(j2, gokVar) != vpk.c(j2, gokVar2)) {
                            }
                            break;
                        case 4:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case 5:
                            if (!p(gokVar, gokVar2, i) || vpk.c(j2, gokVar) != vpk.c(j2, gokVar2)) {
                            }
                            break;
                        case 6:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case 7:
                            if (p(gokVar, gokVar2, i)) {
                                cqi cqiVar3 = vpk.c;
                                if (cqiVar3.j(j2, gokVar) != cqiVar3.j(j2, gokVar2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!p(gokVar, gokVar2, i) || !rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2))) {
                            }
                            break;
                        case 9:
                            if (!p(gokVar, gokVar2, i) || !rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2))) {
                            }
                            break;
                        case 10:
                            if (!p(gokVar, gokVar2, i) || !rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2))) {
                            }
                            break;
                        case 11:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case 12:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case 14:
                            if (!p(gokVar, gokVar2, i) || vpk.c(j2, gokVar) != vpk.c(j2, gokVar2)) {
                            }
                            break;
                        case 15:
                            if (!p(gokVar, gokVar2, i) || vpk.a(j2, gokVar) != vpk.a(j2, gokVar2)) {
                            }
                            break;
                        case 16:
                            if (!p(gokVar, gokVar2, i) || vpk.c(j2, gokVar) != vpk.c(j2, gokVar2)) {
                            }
                            break;
                        case 17:
                            if (!p(gokVar, gokVar2, i) || !rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2))) {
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
                            zL0 = rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2));
                            if (zL0) {
                            }
                            break;
                        case 50:
                            zL0 = rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2));
                            if (zL0) {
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
                            long j3 = iArr[i + 2] & 1048575;
                            if (vpk.a(j3, gokVar) == vpk.a(j3, gokVar2) && rn3.L0(vpk.e(j2, gokVar), vpk.e(j2, gokVar2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i += 3;
            } else {
                int i3 = this.i;
                while (true) {
                    int[] iArr2 = this.g;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j4 = iArr[i4 + 2] & 1048575;
                        if (vpk.a(j4, gokVar) != vpk.a(j4, gokVar2)) {
                            return false;
                        }
                        if (!t(0, i4, gokVar)) {
                            long jB = b(i4) & 1048575;
                            if (rn3.L0(vpk.e(jB, gokVar), vpk.e(jB, gokVar2))) {
                            }
                        }
                        i3++;
                    } else if (gokVar.zzc.equals(gokVar2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.mpk
    public final void h(Object obj, byte[] bArr, int i, int i2, ie0 ie0Var) {
        x(obj, bArr, i, i2, 0, ie0Var);
    }

    @Override // defpackage.mpk
    public final void i(Object obj, ehd ehdVar) {
        int i;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i4 >= iArr.length) {
                ((gok) obj).zzc.b(ehdVar);
                return;
            }
            int iB = b(i4);
            int i6 = iArr[i4];
            int i7 = (iB >>> 20) & 255;
            Unsafe unsafe = k;
            if (i7 <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j2 = iB & i2;
            switch (i7) {
                case 0:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).L(i6, Double.doubleToRawLongBits(vpk.c.q(j2, obj)));
                    }
                    break;
                case 1:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).J(i6, Float.floatToRawIntBits(vpk.c.m(j2, obj)));
                    }
                    break;
                case 2:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).K(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).K(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).F(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).L(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).J(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).M(i6, vpk.c.j(j2, obj));
                    }
                    break;
                case 8:
                    if (q(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((znk) ehdVar.q).N(i6, (String) object);
                        } else {
                            ((znk) ehdVar.q).O(i6, (onk) object);
                        }
                    }
                    break;
                case 9:
                    if (q(obj, i4, i3, i5, i)) {
                        ehdVar.G(i6, unsafe.getObject(obj, j2), B(i4));
                    }
                    break;
                case 10:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).O(i6, (onk) unsafe.getObject(obj, j2));
                    }
                    break;
                case 11:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).H(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).F(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).J(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    if (q(obj, i4, i3, i5, i)) {
                        ((znk) ehdVar.q).L(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    if (q(obj, i4, i3, i5, i)) {
                        int i10 = unsafe.getInt(obj, j2);
                        ((znk) ehdVar.q).H(i6, (i10 << 1) ^ (i10 >> 31));
                    }
                    break;
                case 16:
                    if (q(obj, i4, i3, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((znk) ehdVar.q).K(i6, (j3 << 1) ^ (j3 >> 63));
                    }
                    break;
                case 17:
                    if (q(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        mpk mpkVarB = B(i4);
                        znk znkVar = (znk) ehdVar.q;
                        znkVar.D(i6, 3);
                        mpkVarB.i((ink) object2, ehdVar);
                        znkVar.D(i6, 4);
                    }
                    break;
                case 18:
                    rn3.k0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 19:
                    rn3.m0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 20:
                    rn3.o0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 21:
                    rn3.q0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 22:
                    rn3.u0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 23:
                    rn3.s0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 24:
                    rn3.x0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 25:
                    rn3.A0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 26:
                    int i11 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    if (list != null && !list.isEmpty()) {
                        ehdVar.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ((znk) ehdVar.q).N(i11, (String) list.get(i12));
                        }
                    }
                    break;
                case 27:
                    int i13 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    mpk mpkVarB2 = B(i4);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ehdVar.G(i13, list2.get(i14), mpkVarB2);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    if (list3 != null && !list3.isEmpty()) {
                        ehdVar.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((znk) ehdVar.q).O(i15, (onk) list3.get(i16));
                        }
                    }
                    break;
                case 29:
                    rn3.v0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 30:
                    rn3.z0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 31:
                    rn3.y0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 32:
                    rn3.t0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 33:
                    rn3.w0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 34:
                    rn3.r0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 35:
                    rn3.k0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 36:
                    rn3.m0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 37:
                    rn3.o0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 38:
                    rn3.q0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 39:
                    rn3.u0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 40:
                    rn3.s0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 41:
                    rn3.x0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 42:
                    rn3.A0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 43:
                    rn3.v0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 44:
                    rn3.z0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 45:
                    rn3.y0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 46:
                    rn3.t0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 47:
                    rn3.w0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 48:
                    rn3.r0(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 49:
                    int i17 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    mpk mpkVarB3 = B(i4);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            Object obj2 = list4.get(i18);
                            znk znkVar2 = (znk) ehdVar.q;
                            znkVar2.D(i17, 3);
                            mpkVarB3.i((ink) obj2, ehdVar);
                            znkVar2.D(i17, 4);
                        }
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j2);
                    if (object3 != null) {
                        w1 w1VarD = ((zok) C(i4)).d();
                        ehdVar.getClass();
                        for (Map.Entry entry : ((apk) object3).entrySet()) {
                            znk znkVar3 = (znk) ehdVar.q;
                            znkVar3.D(i6, 2);
                            znkVar3.V(zok.b(w1VarD, entry.getKey(), entry.getValue()));
                            zok.a(znkVar3, w1VarD, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case 51:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).L(i6, Double.doubleToRawLongBits(((Double) vpk.e(j2, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).J(i6, Float.floatToRawIntBits(((Float) vpk.e(j2, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).K(i6, o(j2, obj));
                    }
                    break;
                case 54:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).K(i6, o(j2, obj));
                    }
                    break;
                case 55:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).F(i6, n(j2, obj));
                    }
                    break;
                case 56:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).L(i6, o(j2, obj));
                    }
                    break;
                case 57:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).J(i6, n(j2, obj));
                    }
                    break;
                case 58:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).M(i6, ((Boolean) vpk.e(j2, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (t(i6, i4, obj)) {
                        Object object4 = unsafe.getObject(obj, j2);
                        if (object4 instanceof String) {
                            ((znk) ehdVar.q).N(i6, (String) object4);
                        } else {
                            ((znk) ehdVar.q).O(i6, (onk) object4);
                        }
                    }
                    break;
                case 60:
                    if (t(i6, i4, obj)) {
                        ehdVar.G(i6, unsafe.getObject(obj, j2), B(i4));
                    }
                    break;
                case 61:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).O(i6, (onk) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).H(i6, n(j2, obj));
                    }
                    break;
                case 63:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).F(i6, n(j2, obj));
                    }
                    break;
                case 64:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).J(i6, n(j2, obj));
                    }
                    break;
                case 65:
                    if (t(i6, i4, obj)) {
                        ((znk) ehdVar.q).L(i6, o(j2, obj));
                    }
                    break;
                case 66:
                    if (t(i6, i4, obj)) {
                        int iN = n(j2, obj);
                        ((znk) ehdVar.q).H(i6, (iN << 1) ^ (iN >> 31));
                    }
                    break;
                case 67:
                    if (t(i6, i4, obj)) {
                        long jO = o(j2, obj);
                        ((znk) ehdVar.q).K(i6, (jO << 1) ^ (jO >> 63));
                    }
                    break;
                case 68:
                    if (t(i6, i4, obj)) {
                        Object object5 = unsafe.getObject(obj, j2);
                        mpk mpkVarB4 = B(i4);
                        znk znkVar4 = (znk) ehdVar.q;
                        znkVar4.D(i6, 3);
                        mpkVarB4.i((ink) object5, ehdVar);
                        znkVar4.D(i6, 4);
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0538  */
    /* JADX WARN: Code duplicated, block: B:192:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x066e, code lost:
    
        if (q(r1, r2, r3, r4, r5) != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0676, code lost:
    
        if (q(r1, r2, r3, r4, r5) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x072b, code lost:
    
        if (q(r1, r2, r3, r4, r5) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0732, code lost:
    
        if (q(r1, r2, r3, r4, r5) != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0734, code lost:
    
        r0 = (defpackage.tb2.b(r11 << 3, 9, 352) >>> 6) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0789, code lost:
    
        if (q(r1, r2, r3, r4, r5) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x078b, code lost:
    
        r0 = (defpackage.tb2.b(r11 << 3, 9, 352) >>> 6) + 4;
     */
    @Override // defpackage.mpk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j(defpackage.gok r17) {
        /*
            Method dump skipped, instruction units count: 2118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpk.j(gok):int");
    }

    /* JADX WARN: Code duplicated, block: B:133:0x05ac A[LOOP:1: B:132:0x05aa->B:133:0x05ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x059e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mpk
    public final void k(Object obj, hj2 hj2Var, aok aokVar) throws Throwable {
        int[] iArr;
        gj2 gj2Var;
        gj2 gj2Var2 = (gj2) hj2Var.d;
        int[] iArr2 = this.g;
        int i = this.i;
        int i2 = this.h;
        aokVar.getClass();
        m(obj);
        Object objI = null;
        while (true) {
            try {
                int iX = hj2Var.X();
                int iV = (iX < this.c || iX > this.d) ? -1 : v(iX, 0);
                if (iV >= 0) {
                    int iB = b(iV);
                    switch ((iB >>> 20) & 255) {
                        case 0:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(1);
                            vpk.c.s(obj, iB & 1048575, gj2Var.M());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 1:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(5);
                            vpk.c.p(obj, iB & 1048575, gj2Var.N());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 2:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            vpk.d(obj, iB & 1048575, gj2Var.P());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 3:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            vpk.d(obj, iB & 1048575, gj2Var.O());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 4:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            vpk.b(obj, iB & 1048575, gj2Var.Q());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 5:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(1);
                            vpk.d(obj, iB & 1048575, gj2Var.R());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 6:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(5);
                            vpk.b(obj, iB & 1048575, gj2Var.S());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 7:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            vpk.c.l(obj, iB & 1048575, gj2Var.T());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 8:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            J(iB, hj2Var, obj);
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 9:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            ink inkVar = (ink) E(iV, obj);
                            mpk mpkVarB = B(iV);
                            hj2Var.Q(2);
                            hj2Var.R(inkVar, mpkVarB, aokVar);
                            F(iV, obj, inkVar);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 10:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            vpk.f(obj, iB & 1048575, hj2Var.Y());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 11:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            vpk.b(obj, iB & 1048575, gj2Var.Y());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 12:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(0);
                            int iZ = gj2Var.Z();
                            mok mokVarD = D(iV);
                            if (mokVarD == null || mokVarD.a(iZ)) {
                                vpk.b(obj, iB & 1048575, iZ);
                                s(iV, obj);
                            } else {
                                objI = rn3.i0(iX, iZ, obj, objI);
                            }
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            hj2Var.Q(5);
                            vpk.b(obj, iB & 1048575, gj2Var.a0());
                            s(iV, obj);
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 14:
                            int i3 = iB & 1048575;
                            hj2Var.Q(1);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            try {
                                vpk.d(obj, i3, gj2Var2.b0());
                                s(iV, obj);
                            } catch (uok unused) {
                                if (objI == null) {
                                    try {
                                        objI = xe8.H(obj);
                                    } catch (Throwable th) {
                                        th = th;
                                        while (i2 < i) {
                                            objI = I(obj, iArr[i2], objI, obj);
                                            i2++;
                                        }
                                        if (objI != null) {
                                            ((gok) obj).zzc = (rpk) objI;
                                        }
                                        throw th;
                                    }
                                }
                                if (!xe8.G(0, hj2Var, objI)) {
                                    while (i2 < i) {
                                        objI = I(obj, iArr[i2], objI, obj);
                                        i2++;
                                    }
                                    if (objI != null) {
                                        ((gok) obj).zzc = (rpk) objI;
                                    }
                                }
                            }
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 15:
                            hj2Var.Q(0);
                            vpk.b(obj, iB & 1048575, gj2Var2.c0());
                            s(iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 16:
                            hj2Var.Q(0);
                            vpk.d(obj, iB & 1048575, gj2Var2.d0());
                            s(iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 17:
                            ink inkVar2 = (ink) E(iV, obj);
                            mpk mpkVarB2 = B(iV);
                            hj2Var.Q(3);
                            hj2Var.S(inkVar2, mpkVarB2, aokVar);
                            F(iV, obj, inkVar2);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 18:
                            hj2Var.Z(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 19:
                            hj2Var.a0(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 20:
                            hj2Var.A(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 21:
                            hj2Var.b0(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 22:
                            hj2Var.B(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 23:
                            hj2Var.C(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 24:
                            hj2Var.D(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 25:
                            hj2Var.E(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 26:
                            boolean z = (536870912 & iB) != 0;
                            long j2 = iB & 1048575;
                            if (z) {
                                hj2Var.F(d26.S(j2, obj), true);
                            } else {
                                hj2Var.F(d26.S(j2, obj), false);
                            }
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 27:
                            hj2Var.G(d26.S(iB & 1048575, obj), B(iV), aokVar);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 28:
                            hj2Var.I(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 29:
                            hj2Var.J(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 30:
                            sok sokVarS = d26.S(iB & 1048575, obj);
                            hj2Var.K(sokVarS);
                            objI = rn3.h0(obj, iX, sokVarS, D(iV), objI);
                            break;
                        case 31:
                            hj2Var.L(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 32:
                            hj2Var.M(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 33:
                            hj2Var.N(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 34:
                            hj2Var.O(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 35:
                            hj2Var.Z(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 36:
                            hj2Var.a0(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 37:
                            hj2Var.A(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 38:
                            hj2Var.b0(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 39:
                            hj2Var.B(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 40:
                            hj2Var.C(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 41:
                            hj2Var.D(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 42:
                            hj2Var.E(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 43:
                            hj2Var.J(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 44:
                            sok sokVarS2 = d26.S(iB & 1048575, obj);
                            hj2Var.K(sokVarS2);
                            objI = rn3.h0(obj, iX, sokVarS2, D(iV), objI);
                            break;
                        case 45:
                            hj2Var.L(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 46:
                            hj2Var.M(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 47:
                            hj2Var.N(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 48:
                            hj2Var.O(d26.S(iB & 1048575, obj));
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 49:
                            hj2Var.H(d26.S(iB & 1048575, obj), B(iV), aokVar);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 50:
                            Object objC = C(iV);
                            long jB = b(iV) & 1048575;
                            Object objE = vpk.e(jB, obj);
                            if (objE == null) {
                                objE = apk.a().c();
                                vpk.f(obj, jB, objE);
                            } else if (!((apk) objE).f()) {
                                Object objC2 = apk.a().c();
                                v76.k0(objC2, objE);
                                vpk.f(obj, jB, objC2);
                                objE = objC2;
                            }
                            hj2Var.P((apk) objE, ((zok) objC).d(), aokVar);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 51:
                            hj2Var.Q(1);
                            vpk.f(obj, iB & 1048575, Double.valueOf(gj2Var2.M()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 52:
                            hj2Var.Q(5);
                            vpk.f(obj, iB & 1048575, Float.valueOf(gj2Var2.N()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 53:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Long.valueOf(gj2Var2.P()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 54:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Long.valueOf(gj2Var2.O()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 55:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Integer.valueOf(gj2Var2.Q()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 56:
                            hj2Var.Q(1);
                            vpk.f(obj, iB & 1048575, Long.valueOf(gj2Var2.R()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 57:
                            hj2Var.Q(5);
                            vpk.f(obj, iB & 1048575, Integer.valueOf(gj2Var2.S()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 58:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Boolean.valueOf(gj2Var2.T()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 59:
                            J(iB, hj2Var, obj);
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 60:
                            ink inkVar3 = (ink) G(iX, iV, obj);
                            mpk mpkVarB3 = B(iV);
                            hj2Var.Q(2);
                            hj2Var.R(inkVar3, mpkVarB3, aokVar);
                            H(iX, iV, obj, inkVar3);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 61:
                            vpk.f(obj, iB & 1048575, hj2Var.Y());
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 62:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Integer.valueOf(gj2Var2.Y()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 63:
                            hj2Var.Q(0);
                            int iZ2 = gj2Var2.Z();
                            mok mokVarD2 = D(iV);
                            if (mokVarD2 == null || mokVarD2.a(iZ2)) {
                                vpk.f(obj, iB & 1048575, Integer.valueOf(iZ2));
                                u(iX, iV, obj);
                                gj2Var = gj2Var2;
                                iArr = iArr2;
                                iArr2 = iArr;
                                gj2Var2 = gj2Var;
                            } else {
                                objI = rn3.i0(iX, iZ2, obj, objI);
                            }
                            break;
                        case 64:
                            hj2Var.Q(5);
                            vpk.f(obj, iB & 1048575, Integer.valueOf(gj2Var2.a0()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 65:
                            hj2Var.Q(1);
                            vpk.f(obj, iB & 1048575, Long.valueOf(gj2Var2.b0()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 66:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Integer.valueOf(gj2Var2.c0()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 67:
                            hj2Var.Q(0);
                            vpk.f(obj, iB & 1048575, Long.valueOf(gj2Var2.d0()));
                            u(iX, iV, obj);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        case 68:
                            ink inkVar4 = (ink) G(iX, iV, obj);
                            mpk mpkVarB4 = B(iV);
                            hj2Var.Q(3);
                            hj2Var.S(inkVar4, mpkVarB4, aokVar);
                            H(iX, iV, obj, inkVar4);
                            gj2Var = gj2Var2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            gj2Var2 = gj2Var;
                            break;
                        default:
                            if (objI == null) {
                                try {
                                    objI = xe8.H(obj);
                                } catch (uok unused2) {
                                    gj2Var = gj2Var2;
                                    iArr = iArr2;
                                    if (objI == null) {
                                        objI = xe8.H(obj);
                                    }
                                    if (!xe8.G(0, hj2Var, objI)) {
                                        while (i2 < i) {
                                            objI = I(obj, iArr[i2], objI, obj);
                                            i2++;
                                        }
                                    }
                                    iArr2 = iArr;
                                    gj2Var2 = gj2Var;
                                }
                                break;
                            }
                            if (!xe8.G(0, hj2Var, objI)) {
                                while (i2 < i) {
                                    objI = I(obj, iArr2[i2], objI, obj);
                                    i2++;
                                }
                            }
                            break;
                    }
                } else if (iX == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        objI = I(obj, iArr2[i2], objI, obj);
                        i2++;
                    }
                } else {
                    if (objI == null) {
                        objI = xe8.H(obj);
                    }
                    if (!xe8.G(0, hj2Var, objI)) {
                        while (i2 < i) {
                            objI = I(obj, iArr2[i2], objI, obj);
                            i2++;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iArr = iArr2;
            }
        }
        if (objI != null) {
            ((gok) obj).zzc = (rpk) objI;
        }
    }

    public final boolean p(gok gokVar, gok gokVar2, int i) {
        return r(i, gokVar) == r(i, gokVar2);
    }

    public final boolean q(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return r(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5 A[RETURN] */
    public final boolean r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            if ((vpk.a(j2, obj) & (1 << (i2 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int iB = b(i);
        long j3 = 1048575 & iB;
        switch ((iB >>> 20) & 255) {
            case 0:
                if (Double.doubleToRawLongBits(vpk.c.q(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(vpk.c.m(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (vpk.c(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (vpk.c(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (vpk.c(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return vpk.c.j(j3, obj);
            case 8:
                Object objE = vpk.e(j3, obj);
                if (objE instanceof String) {
                    if (((String) objE).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objE instanceof onk)) {
                    vbd.q();
                    return false;
                }
                if (onk.t.equals(objE)) {
                    return false;
                }
                return true;
            case 9:
                if (vpk.e(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (onk.t.equals(vpk.e(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (vpk.c(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (vpk.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (vpk.c(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (vpk.e(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                vbd.q();
                return false;
        }
    }

    public final void s(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        vpk.b(obj, j2, vpk.a(j2, obj) | (1 << (i2 >>> 20)));
    }

    public final boolean t(int i, int i2, Object obj) {
        return vpk.a((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void u(int i, int i2, Object obj) {
        vpk.b(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int v(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34001. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int x(java.lang.Object r37, byte[] r38, int r39, int r4, int r41, defpackage.ie0 r42) {
        /*
            Method dump skipped, instruction units count: 3400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpk.x(java.lang.Object, byte[], int, int, int, ie0):int");
    }

    public final void z(int i, Object obj, Object obj2) {
        if (r(i, obj2)) {
            long jB = b(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, jB);
            if (object == null) {
                int i2 = this.a[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            mpk mpkVarB = B(i);
            if (!r(i, obj)) {
                if (l(object)) {
                    gok gokVarA = mpkVarB.a();
                    mpkVarB.e(gokVarA, object);
                    unsafe.putObject(obj, jB, gokVarA);
                } else {
                    unsafe.putObject(obj, jB, object);
                }
                s(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jB);
            if (!l(object2)) {
                gok gokVarA2 = mpkVarB.a();
                mpkVarB.e(gokVarA2, object2);
                unsafe.putObject(obj, jB, gokVarA2);
                object2 = gokVarA2;
            }
            mpkVarB.e(object2, object);
        }
    }
}
