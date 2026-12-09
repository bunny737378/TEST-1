package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class dl9 implements rod {
    public static final int[] h = new int[0];
    public static final Unsafe i = eqi.i();
    public final int[] a;
    public final Object[] b;
    public final o2 c;
    public final int[] d;
    public final int e;
    public final int f;
    public final dvg g;

    public dl9(int[] iArr, Object[] objArr, int i2, int i3, o2 o2Var, int[] iArr2, int i4, int i5, dvg dvgVar, xw2 xw2Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i4;
        this.f = i5;
        this.g = dvgVar;
        this.c = o2Var;
    }

    public static boolean n(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof qv5) {
            return ((qv5) obj).m();
        }
        return true;
    }

    public static int r(long j, Object obj) {
        return ((Integer) eqi.h(j, obj)).intValue();
    }

    public static long s(long j, Object obj) {
        return ((Long) eqi.h(j, obj)).longValue();
    }

    public static Field t(Class cls, String str) {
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

    public static int w(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // defpackage.rod
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!n(obj)) {
            ds.i(bjb.o("Mutating immutable message: ", obj));
            return;
        }
        byte[] bArr = l67.a;
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                zod.j(this.g, obj, obj2);
                return;
            }
            int iX = x(i2);
            long j = 1048575 & iX;
            int i3 = iArr[i2];
            switch (w(iX)) {
                case 0:
                    if (!l(i2, obj2)) {
                        obj3 = obj;
                    } else {
                        cqi cqiVar = eqi.c;
                        obj3 = obj;
                        cqiVar.e(obj3, j, cqiVar.b(j, obj2));
                        u(i2, obj3);
                    }
                    break;
                case 1:
                    if (l(i2, obj2)) {
                        cqi cqiVar2 = eqi.c;
                        cqiVar2.f(obj, j, cqiVar2.c(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (l(i2, obj2)) {
                        eqi.n(obj, j, eqi.g(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (l(i2, obj2)) {
                        eqi.n(obj, j, eqi.g(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (l(i2, obj2)) {
                        eqi.n(obj, j, eqi.g(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (l(i2, obj2)) {
                        cqi cqiVar3 = eqi.c;
                        cqiVar3.d(obj, j, cqiVar3.a(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (l(i2, obj2)) {
                        eqi.o(obj, j, eqi.h(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    p(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (l(i2, obj2)) {
                        eqi.o(obj, j, eqi.h(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (l(i2, obj2)) {
                        eqi.n(obj, j, eqi.g(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (l(i2, obj2)) {
                        eqi.m(obj, j, eqi.f(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (l(i2, obj2)) {
                        eqi.n(obj, j, eqi.g(j, obj2));
                        u(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    p(i2, obj, obj2);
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
                    i67 i67VarC = (i67) eqi.h(j, obj);
                    i67 i67Var = (i67) eqi.h(j, obj2);
                    int size = i67VarC.size();
                    int size2 = i67Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((a3) i67VarC).q) {
                            i67VarC = i67VarC.c(size2 + size);
                        }
                        i67VarC.addAll(i67Var);
                    }
                    if (size > 0) {
                        i67Var = i67VarC;
                    }
                    eqi.o(obj, j, i67Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = zod.a;
                    eqi.o(obj, j, dtk.v(eqi.h(j, obj), eqi.h(j, obj2)));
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
                    if (o(i3, i2, obj2)) {
                        eqi.o(obj, j, eqi.h(j, obj2));
                        v(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    q(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (o(i3, i2, obj2)) {
                        eqi.o(obj, j, eqi.h(j, obj2));
                        v(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    q(i2, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i2 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[SYNTHETIC] */
    @Override // defpackage.rod
    public final void b(Object obj) {
        if (n(obj)) {
            if (obj instanceof qv5) {
                qv5 qv5Var = (qv5) obj;
                qv5Var.q(Integer.MAX_VALUE);
                qv5Var.memoizedHashCode = 0;
                qv5Var.n();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iX = x(i2);
                long j = 1048575 & iX;
                int iW = w(iX);
                Unsafe unsafe = i;
                if (iW != 9) {
                    if (iW != 60 && iW != 68) {
                        switch (iW) {
                            case 17:
                                if (l(i2, obj)) {
                                    k(i2).b(unsafe.getObject(obj, j));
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
                                a3 a3Var = (a3) ((i67) eqi.h(j, obj));
                                if (a3Var.q) {
                                    a3Var.q = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((jj8) object).q = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (o(iArr[i2], i2, obj)) {
                        k(i2).b(unsafe.getObject(obj, j));
                    }
                } else if (l(i2, obj)) {
                    k(i2).b(unsafe.getObject(obj, j));
                }
            }
            this.g.getClass();
            api apiVar = ((qv5) obj).unknownFields;
            if (apiVar.e) {
                apiVar.e = false;
            }
        }
    }

    @Override // defpackage.rod
    public final boolean c(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.e) {
            int i7 = this.d[i5];
            int iX = this.x(i7);
            int[] iArr = this.a;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i4) {
                if (i9 != 1048575) {
                    i6 = i.getInt(obj, i9);
                }
                i3 = i6;
                i2 = i9;
            } else {
                i2 = i4;
                i3 = i6;
            }
            dl9 dl9Var = this;
            Object obj2 = obj;
            if ((268435456 & iX) == 0 || dl9Var.m(obj2, i7, i2, i3, i10)) {
                int iW = w(iX);
                if (iW != 9 && iW != 17) {
                    if (iW != 27) {
                        if (iW == 60 || iW == 68) {
                            if (!dl9Var.o(iArr[i7], i7, obj2) || dl9Var.k(i7).c(eqi.h(iX & 1048575, obj2))) {
                                i5++;
                                this = dl9Var;
                                obj = obj2;
                                i4 = i2;
                                i6 = i3;
                            }
                        } else if (iW != 49) {
                            if (iW == 50) {
                                jj8 jj8Var = (jj8) eqi.h(iX & 1048575, obj2);
                                if (!jj8Var.isEmpty() && ((nbk) ((ej8) dl9Var.j(i7)).a.u).q == pbk.A) {
                                    rod rodVarA = null;
                                    for (Object obj3 : jj8Var.values()) {
                                        if (rodVarA == null) {
                                            rodVarA = wfc.b.a(((qv5) obj3).getClass());
                                        }
                                        if (!rodVarA.c(obj3)) {
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            this = dl9Var;
                            obj = obj2;
                            i4 = i2;
                            i6 = i3;
                        }
                    }
                    List list = (List) eqi.h(iX & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        rod rodVarK = dl9Var.k(i7);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (rodVarK.c(list.get(i11))) {
                            }
                        }
                    }
                    i5++;
                    this = dl9Var;
                    obj = obj2;
                    i4 = i2;
                    i6 = i3;
                } else if (!dl9Var.m(obj2, i7, i2, i3, i10) || dl9Var.k(i7).c(eqi.h(iX & 1048575, obj2))) {
                    i5++;
                    this = dl9Var;
                    obj = obj2;
                    i4 = i2;
                    i6 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.rod
    public final qv5 d() {
        return ((qv5) this.c).o();
    }

    /* JADX WARN: Code duplicated, block: B:194:0x04c1  */
    @Override // defpackage.rod
    public final int e(qv5 qv5Var) {
        int i2;
        int iB;
        int iB2;
        int iB3;
        int iD;
        int iB4;
        int iD2;
        int iB5;
        int iB6;
        int iB7;
        int iX;
        int iB8;
        int iG;
        int iB9;
        int iG2;
        int iC;
        int iB10;
        int size;
        int i3;
        int iB11;
        int iX2;
        int iC2;
        int iB12;
        int size2;
        int iB13;
        int iG3;
        int iB14;
        int iB15;
        int iD3;
        int iB16;
        int iD4;
        int iB17;
        int iX3;
        dl9 dl9Var = this;
        qv5 qv5Var2 = qv5Var;
        int i4 = 0;
        int i5 = 0;
        int iA = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = dl9Var.a;
            if (i4 >= iArr.length) {
                dl9Var.g.getClass();
                return qv5Var2.unknownFields.a() + iA;
            }
            int iX4 = dl9Var.x(i4);
            int iW = w(iX4);
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & 1048575;
            Unsafe unsafe = i;
            if (iW <= 17) {
                if (i9 != i6) {
                    i5 = i9 == 1048575 ? 0 : unsafe.getInt(qv5Var2, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iX4 & 1048575;
            if (iW >= ta5.t.q) {
                byte b = ta5.u.q;
            }
            switch (iW) {
                case 0:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB = ij2.b(i7);
                        iC = iB + 8;
                        iA += iC;
                    }
                    break;
                case 1:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB2 = ij2.b(i7);
                        iB6 = iB2 + 4;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 2:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(qv5Var2, j);
                        iB3 = ij2.b(i7);
                        iD = ij2.d(j2);
                        iA += iD + iB3;
                    }
                    dl9Var = this;
                    break;
                case 3:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        long j3 = unsafe.getLong(qv5Var2, j);
                        iB3 = ij2.b(i7);
                        iD = ij2.d(j3);
                        iA += iD + iB3;
                    }
                    dl9Var = this;
                    break;
                case 4:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        int i10 = unsafe.getInt(qv5Var2, j);
                        iB4 = ij2.b(i7);
                        iD2 = ij2.d(i10);
                        iA += iD2 + iB4;
                    }
                    dl9Var = this;
                    break;
                case 5:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB5 = ij2.b(i7);
                        iB6 = iB5 + 8;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 6:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB2 = ij2.b(i7);
                        iB6 = iB2 + 4;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 7:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB6 = ij2.b(i7) + 1;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 8:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        Object object = unsafe.getObject(qv5Var2, j);
                        if (object instanceof rt1) {
                            iB7 = ij2.b(i7);
                            iX = ((rt1) object).size();
                        } else {
                            iB7 = ij2.b(i7);
                            iX = tvi.a.x((String) object);
                        }
                        iA = cg5.A(iX, iX, iB7, iA);
                    }
                    dl9Var = this;
                    break;
                case 9:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        Object object2 = unsafe.getObject(qv5Var2, j);
                        rod rodVarK = dl9Var.k(i4);
                        Class cls = zod.a;
                        iB8 = ij2.b(i7);
                        iG = ((o2) object2).g(rodVarK);
                        iA = cg5.A(iG, iG, iB8, iA);
                    }
                    break;
                case 10:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        rt1 rt1Var = (rt1) unsafe.getObject(qv5Var2, j);
                        int iB18 = ij2.b(i7);
                        int size3 = rt1Var.size();
                        iA = cg5.A(size3, size3, iB18, iA);
                    }
                    dl9Var = this;
                    break;
                case 11:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        int i11 = unsafe.getInt(qv5Var2, j);
                        iB4 = ij2.b(i7);
                        iD2 = ij2.c(i11);
                        iA += iD2 + iB4;
                    }
                    dl9Var = this;
                    break;
                case 12:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(qv5Var2, j);
                        iB4 = ij2.b(i7);
                        iD2 = ij2.d(i12);
                        iA += iD2 + iB4;
                    }
                    dl9Var = this;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB2 = ij2.b(i7);
                        iB6 = iB2 + 4;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 14:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        iB5 = ij2.b(i7);
                        iB6 = iB5 + 8;
                        iA += iB6;
                    }
                    dl9Var = this;
                    qv5Var2 = qv5Var;
                    break;
                case 15:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(qv5Var2, j);
                        iB4 = ij2.b(i7);
                        iD2 = ij2.a(i13);
                        iA += iD2 + iB4;
                    }
                    dl9Var = this;
                    break;
                case 16:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        long j4 = unsafe.getLong(qv5Var2, j);
                        iB3 = ij2.b(i7);
                        iD = ij2.d((j4 << 1) ^ (j4 >> 63));
                        iA += iD + iB3;
                    }
                    dl9Var = this;
                    break;
                case 17:
                    if (dl9Var.m(qv5Var2, i4, i6, i5, i2)) {
                        o2 o2Var = (o2) unsafe.getObject(qv5Var2, j);
                        rod rodVarK2 = dl9Var.k(i4);
                        Class cls2 = zod.a;
                        iB9 = ij2.b(i7) << 1;
                        iG2 = o2Var.g(rodVarK2);
                        iC = iG2 + iB9;
                        iA += iC;
                    }
                    break;
                case 18:
                    iC = zod.c(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 19:
                    iC = zod.b(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(qv5Var2, j);
                    Class cls3 = zod.a;
                    if (list.size() == 0) {
                        iB10 = 0;
                    } else {
                        iB10 = (ij2.b(i7) * list.size()) + zod.e(list);
                    }
                    iA += iB10;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls4 = zod.a;
                    size = list2.size();
                    if (size != 0) {
                        i3 = zod.i(list2);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls5 = zod.a;
                    size = list3.size();
                    if (size != 0) {
                        i3 = zod.d(list3);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 23:
                    iC = zod.c(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 24:
                    iC = zod.b(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls6 = zod.a;
                    int size4 = list4.size();
                    iA += size4 == 0 ? 0 : (ij2.b(i7) + 1) * size4;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls7 = zod.a;
                    int size5 = list5.size();
                    if (size5 != 0) {
                        iB10 = ij2.b(i7) * size5;
                        for (int i14 = 0; i14 < size5; i14++) {
                            Object obj = list5.get(i14);
                            if (obj instanceof rt1) {
                                iX2 = ((rt1) obj).size();
                                iC2 = ij2.c(iX2);
                            } else {
                                iX2 = tvi.a.x((String) obj);
                                iC2 = ij2.c(iX2);
                            }
                            iB10 = iC2 + iX2 + iB10;
                        }
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(qv5Var2, j);
                    rod rodVarK3 = dl9Var.k(i4);
                    Class cls8 = zod.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iB12 = 0;
                    } else {
                        iB12 = ij2.b(i7) * size6;
                        for (int i15 = 0; i15 < size6; i15++) {
                            int iG4 = ((o2) list6.get(i15)).g(rodVarK3);
                            iB12 += ij2.c(iG4) + iG4;
                        }
                    }
                    iA += iB12;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls9 = zod.a;
                    int size7 = list7.size();
                    if (size7 != 0) {
                        iB10 = ij2.b(i7) * size7;
                        for (int i16 = 0; i16 < list7.size(); i16++) {
                            int size8 = ((rt1) list7.get(i16)).size();
                            iB10 += ij2.c(size8) + size8;
                        }
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls10 = zod.a;
                    size = list8.size();
                    if (size != 0) {
                        i3 = zod.h(list8);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls11 = zod.a;
                    size = list9.size();
                    if (size != 0) {
                        i3 = zod.a(list9);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 31:
                    iC = zod.b(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 32:
                    iC = zod.c(i7, (List) unsafe.getObject(qv5Var2, j));
                    iA += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls12 = zod.a;
                    size = list10.size();
                    if (size != 0) {
                        i3 = zod.f(list10);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls13 = zod.a;
                    size = list11.size();
                    if (size != 0) {
                        i3 = zod.g(list11);
                        iB11 = ij2.b(i7);
                        iB10 = (iB11 * size) + i3;
                    } else {
                        iB10 = 0;
                    }
                    iA += iB10;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls14 = zod.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls15 = zod.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 37:
                    size2 = zod.e((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 38:
                    size2 = zod.i((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 39:
                    size2 = zod.d((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls16 = zod.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls17 = zod.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls18 = zod.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 43:
                    size2 = zod.h((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 44:
                    size2 = zod.a((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls19 = zod.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(qv5Var2, j);
                    Class cls20 = zod.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 47:
                    size2 = zod.f((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 48:
                    size2 = zod.g((List) unsafe.getObject(qv5Var2, j));
                    if (size2 > 0) {
                        iB13 = ij2.b(i7);
                        iA = cg5.A(size2, iB13, size2, iA);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(qv5Var2, j);
                    rod rodVarK4 = dl9Var.k(i4);
                    Class cls21 = zod.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iG3 = 0;
                    } else {
                        iG3 = 0;
                        for (int i17 = 0; i17 < size9; i17++) {
                            iG3 += ((o2) list19.get(i17)).g(rodVarK4) + (ij2.b(i7) << 1);
                        }
                    }
                    iA += iG3;
                    break;
                case 50:
                    jj8 jj8Var = (jj8) unsafe.getObject(qv5Var2, j);
                    ej8 ej8Var = (ej8) dl9Var.j(i4);
                    if (jj8Var.isEmpty()) {
                        iB10 = 0;
                    } else {
                        iB10 = 0;
                        for (Map.Entry entry : jj8Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int iB19 = ij2.b(i7);
                            int iA2 = ej8.a(ej8Var.a, key, value);
                            iB10 = cg5.A(iA2, iA2, iB19, iB10);
                        }
                    }
                    iA += iB10;
                    break;
                case 51:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB = ij2.b(i7);
                        iC = iB + 8;
                        iA += iC;
                    }
                    break;
                case 52:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB14 = ij2.b(i7);
                        iC = iB14 + 4;
                        iA += iC;
                    }
                    break;
                case 53:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        long jS = s(j, qv5Var2);
                        iB15 = ij2.b(i7);
                        iD3 = ij2.d(jS);
                        iA += iD3 + iB15;
                    }
                    break;
                case 54:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        long jS2 = s(j, qv5Var2);
                        iB15 = ij2.b(i7);
                        iD3 = ij2.d(jS2);
                        iA += iD3 + iB15;
                    }
                    break;
                case 55:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        int iR = r(j, qv5Var2);
                        iB16 = ij2.b(i7);
                        iD4 = ij2.d(iR);
                        iC = iD4 + iB16;
                        iA += iC;
                    }
                    break;
                case 56:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB = ij2.b(i7);
                        iC = iB + 8;
                        iA += iC;
                    }
                    break;
                case 57:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB14 = ij2.b(i7);
                        iC = iB14 + 4;
                        iA += iC;
                    }
                    break;
                case 58:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iC = ij2.b(i7) + 1;
                        iA += iC;
                    }
                    break;
                case 59:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        Object object3 = unsafe.getObject(qv5Var2, j);
                        if (object3 instanceof rt1) {
                            iB17 = ij2.b(i7);
                            iX3 = ((rt1) object3).size();
                        } else {
                            iB17 = ij2.b(i7);
                            iX3 = tvi.a.x((String) object3);
                        }
                        iA = cg5.A(iX3, iX3, iB17, iA);
                    }
                    break;
                case 60:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        Object object4 = unsafe.getObject(qv5Var2, j);
                        rod rodVarK5 = dl9Var.k(i4);
                        Class cls22 = zod.a;
                        iB8 = ij2.b(i7);
                        iG = ((o2) object4).g(rodVarK5);
                        iA = cg5.A(iG, iG, iB8, iA);
                    }
                    break;
                case 61:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        rt1 rt1Var2 = (rt1) unsafe.getObject(qv5Var2, j);
                        int iB20 = ij2.b(i7);
                        int size10 = rt1Var2.size();
                        iA = cg5.A(size10, size10, iB20, iA);
                    }
                    break;
                case 62:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        int iR2 = r(j, qv5Var2);
                        iB16 = ij2.b(i7);
                        iD4 = ij2.c(iR2);
                        iC = iD4 + iB16;
                        iA += iC;
                    }
                    break;
                case 63:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        int iR3 = r(j, qv5Var2);
                        iB16 = ij2.b(i7);
                        iD4 = ij2.d(iR3);
                        iC = iD4 + iB16;
                        iA += iC;
                    }
                    break;
                case 64:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB14 = ij2.b(i7);
                        iC = iB14 + 4;
                        iA += iC;
                    }
                    break;
                case 65:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        iB = ij2.b(i7);
                        iC = iB + 8;
                        iA += iC;
                    }
                    break;
                case 66:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        int iR4 = r(j, qv5Var2);
                        iB16 = ij2.b(i7);
                        iD4 = ij2.a(iR4);
                        iC = iD4 + iB16;
                        iA += iC;
                    }
                    break;
                case 67:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        long jS3 = s(j, qv5Var2);
                        iB15 = ij2.b(i7);
                        iD3 = ij2.d((jS3 << 1) ^ (jS3 >> 63));
                        iA += iD3 + iB15;
                    }
                    break;
                case 68:
                    if (dl9Var.o(i7, i4, qv5Var2)) {
                        o2 o2Var2 = (o2) unsafe.getObject(qv5Var2, j);
                        rod rodVarK6 = dl9Var.k(i4);
                        Class cls23 = zod.a;
                        iB9 = ij2.b(i7) << 1;
                        iG2 = o2Var2.g(rodVarK6);
                        iC = iG2 + iB9;
                        iA += iC;
                    }
                    break;
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rod
    public final void f(Object obj, ehd ehdVar) throws kj2 {
        int i2;
        int i3;
        dl9 dl9Var = this;
        int[] iArr = dl9Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int iX = dl9Var.x(i6);
            int i8 = iArr[i6];
            int iW = w(iX);
            Unsafe unsafe = i;
            if (iW <= 17) {
                int i9 = iArr[i6 + 2];
                i2 = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i3 = 1 << (i9 >>> 20);
            } else {
                i2 = 1;
                i3 = 0;
            }
            long j = iX & i4;
            int i11 = 2;
            switch (iW) {
                case 0:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        double dB = eqi.c.b(j, obj);
                        ij2 ij2Var = (ij2) ehdVar.q;
                        long jDoubleToRawLongBits = Double.doubleToRawLongBits(dB);
                        ij2Var.m(i8, 1);
                        ij2Var.i(jDoubleToRawLongBits);
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).g(i8, Float.floatToRawIntBits(eqi.c.c(j, obj)));
                    }
                    break;
                case 2:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        ij2 ij2Var2 = (ij2) ehdVar.q;
                        ij2Var2.m(i8, 0);
                        ij2Var2.p(j2);
                    }
                    break;
                case 3:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        long j3 = unsafe.getLong(obj, j);
                        ij2 ij2Var3 = (ij2) ehdVar.q;
                        ij2Var3.m(i8, 0);
                        ij2Var3.p(j3);
                    }
                    break;
                case 4:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).j(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        long j4 = unsafe.getLong(obj, j);
                        ij2 ij2Var4 = (ij2) ehdVar.q;
                        ij2Var4.m(i8, 1);
                        ij2Var4.i(j4);
                    }
                    break;
                case 6:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).g(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        boolean zA = eqi.c.a(j, obj);
                        ij2 ij2Var5 = (ij2) ehdVar.q;
                        ij2Var5.m(i8, 0);
                        ij2Var5.e(zA ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ij2 ij2Var6 = (ij2) ehdVar.q;
                            ij2Var6.m(i8, 2);
                            ij2Var6.l((String) object);
                        } else {
                            rt1 rt1Var = (rt1) object;
                            ij2 ij2Var7 = (ij2) ehdVar.q;
                            ij2Var7.m(i8, 2);
                            ij2Var7.o(rt1Var.size());
                            rt1Var.m(ij2Var7);
                        }
                    }
                    break;
                case 9:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ehdVar.F(i8, unsafe.getObject(obj, j), dl9Var.k(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        rt1 rt1Var2 = (rt1) unsafe.getObject(obj, j);
                        ij2 ij2Var8 = (ij2) ehdVar.q;
                        ij2Var8.m(i8, 2);
                        ij2Var8.o(rt1Var2.size());
                        rt1Var2.m(ij2Var8);
                    }
                    break;
                case 11:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).n(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).j(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        ((ij2) ehdVar.q).g(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        long j5 = unsafe.getLong(obj, j);
                        ij2 ij2Var9 = (ij2) ehdVar.q;
                        ij2Var9.m(i8, 1);
                        ij2Var9.i(j5);
                    }
                    break;
                case 15:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        ((ij2) ehdVar.q).n(i8, (i12 << 1) ^ (i12 >> 31));
                    }
                    break;
                case 16:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        long j6 = unsafe.getLong(obj, j);
                        ij2 ij2Var10 = (ij2) ehdVar.q;
                        ij2Var10.m(i8, 0);
                        ij2Var10.p((j6 << 1) ^ (j6 >> 63));
                    }
                    break;
                case 17:
                    if (dl9Var.m(obj, i6, i5, i7, i3)) {
                        Object object2 = unsafe.getObject(obj, j);
                        rod rodVarK = dl9Var.k(i6);
                        ehdVar.getClass();
                        ij2 ij2Var11 = (ij2) ehdVar.q;
                        ij2Var11.m(i8, 3);
                        rodVarK.f((o2) object2, ehdVar);
                        ij2Var11.m(i8, 4);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    zod.m(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 19:
                    zod.q(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    zod.s(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    zod.y(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    zod.r(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    zod.p(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    zod.o(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 25:
                    zod.l(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = zod.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        ehdVar.getClass();
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            ij2 ij2Var12 = (ij2) ehdVar.q;
                            String str = (String) list.get(i14);
                            ij2Var12.m(i13, 2);
                            ij2Var12.l(str);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 27:
                    int i15 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    rod rodVarK2 = dl9Var.k(i6);
                    Class cls2 = zod.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        ehdVar.getClass();
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            ehdVar.F(i15, list2.get(i16), rodVarK2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 28:
                    int i17 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = zod.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        ehdVar.getClass();
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            ij2 ij2Var13 = (ij2) ehdVar.q;
                            rt1 rt1Var3 = (rt1) list3.get(i18);
                            ij2Var13.m(i17, 2);
                            ij2Var13.o(rt1Var3.size());
                            rt1Var3.m(ij2Var13);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 29:
                    zod.x(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    zod.n(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 31:
                    zod.t(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    zod.u(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 33:
                    zod.v(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 34:
                    zod.w(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 35:
                    zod.m(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 36:
                    zod.q(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 37:
                    zod.s(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 38:
                    zod.y(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 39:
                    zod.r(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    zod.p(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 41:
                    zod.o(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 42:
                    zod.l(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 43:
                    zod.x(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    zod.n(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    zod.t(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    zod.u(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    zod.v(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, i2);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 48:
                    zod.w(iArr[i6], (List) unsafe.getObject(obj, j), ehdVar, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    int i19 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    rod rodVarK3 = dl9Var.k(i6);
                    Class cls4 = zod.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        ehdVar.getClass();
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            o2 o2Var = (o2) list4.get(i20);
                            ij2 ij2Var14 = (ij2) ehdVar.q;
                            ij2Var14.m(i19, 3);
                            rodVarK3.f(o2Var, ehdVar);
                            ij2Var14.m(i19, 4);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        ai2 ai2Var = ((ej8) dl9Var.j(i6)).a;
                        ij2 ij2Var15 = (ij2) ehdVar.q;
                        for (Map.Entry entry : ((jj8) object3).entrySet()) {
                            ij2Var15.m(i8, i11);
                            ij2Var15.o(ej8.a(ai2Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            qa5.c(ij2Var15, (fbk) ai2Var.t, 1, key);
                            qa5.c(ij2Var15, (nbk) ai2Var.u, 2, value);
                            i11 = 2;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 51:
                    if (dl9Var.o(i8, i6, obj)) {
                        double dDoubleValue = ((Double) eqi.h(j, obj)).doubleValue();
                        ij2 ij2Var16 = (ij2) ehdVar.q;
                        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(dDoubleValue);
                        ij2Var16.m(i8, 1);
                        ij2Var16.i(jDoubleToRawLongBits2);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).g(i8, Float.floatToRawIntBits(((Float) eqi.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (dl9Var.o(i8, i6, obj)) {
                        long jS = s(j, obj);
                        ij2 ij2Var17 = (ij2) ehdVar.q;
                        ij2Var17.m(i8, 0);
                        ij2Var17.p(jS);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (dl9Var.o(i8, i6, obj)) {
                        long jS2 = s(j, obj);
                        ij2 ij2Var18 = (ij2) ehdVar.q;
                        ij2Var18.m(i8, 0);
                        ij2Var18.p(jS2);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).j(i8, r(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 56:
                    if (dl9Var.o(i8, i6, obj)) {
                        long jS3 = s(j, obj);
                        ij2 ij2Var19 = (ij2) ehdVar.q;
                        ij2Var19.m(i8, 1);
                        ij2Var19.i(jS3);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).g(i8, r(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (dl9Var.o(i8, i6, obj)) {
                        boolean zBooleanValue = ((Boolean) eqi.h(j, obj)).booleanValue();
                        ij2 ij2Var20 = (ij2) ehdVar.q;
                        ij2Var20.m(i8, 0);
                        ij2Var20.e(zBooleanValue ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (dl9Var.o(i8, i6, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            ij2 ij2Var21 = (ij2) ehdVar.q;
                            ij2Var21.m(i8, 2);
                            ij2Var21.l((String) object4);
                        } else {
                            rt1 rt1Var4 = (rt1) object4;
                            ij2 ij2Var22 = (ij2) ehdVar.q;
                            ij2Var22.m(i8, 2);
                            ij2Var22.o(rt1Var4.size());
                            rt1Var4.m(ij2Var22);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 60:
                    if (dl9Var.o(i8, i6, obj)) {
                        ehdVar.F(i8, unsafe.getObject(obj, j), dl9Var.k(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (dl9Var.o(i8, i6, obj)) {
                        rt1 rt1Var5 = (rt1) unsafe.getObject(obj, j);
                        ij2 ij2Var23 = (ij2) ehdVar.q;
                        ij2Var23.m(i8, 2);
                        ij2Var23.o(rt1Var5.size());
                        rt1Var5.m(ij2Var23);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).n(i8, r(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 63:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).j(i8, r(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (dl9Var.o(i8, i6, obj)) {
                        ((ij2) ehdVar.q).g(i8, r(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (dl9Var.o(i8, i6, obj)) {
                        long jS4 = s(j, obj);
                        ij2 ij2Var24 = (ij2) ehdVar.q;
                        ij2Var24.m(i8, i2);
                        ij2Var24.i(jS4);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (dl9Var.o(i8, i6, obj)) {
                        int iR = r(j, obj);
                        ((ij2) ehdVar.q).n(i8, (iR << 1) ^ (iR >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (dl9Var.o(i8, i6, obj)) {
                        long jS5 = s(j, obj);
                        ij2 ij2Var25 = (ij2) ehdVar.q;
                        ij2Var25.m(i8, 0);
                        ij2Var25.p((jS5 << i2) ^ (jS5 >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (dl9Var.o(i8, i6, obj)) {
                        Object object5 = unsafe.getObject(obj, j);
                        rod rodVarK4 = dl9Var.k(i6);
                        ehdVar.getClass();
                        ij2 ij2Var26 = (ij2) ehdVar.q;
                        ij2Var26.m(i8, 3);
                        rodVarK4.f((o2) object5, ehdVar);
                        ij2Var26.m(i8, 4);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                default:
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    break;
            }
            dl9Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        dl9Var.g.getClass();
        ((qv5) obj).unknownFields.b(ehdVar);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ce  */
    @Override // defpackage.rod
    public final boolean g(qv5 qv5Var, qv5 qv5Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean zK = true;
            if (i2 < length) {
                int iX = x(i2);
                int iW = w(iX);
                if (iW <= 50 || iW >= 69) {
                    long j = iX & 1048575;
                    switch (iW) {
                        case 0:
                            if (!i(qv5Var, qv5Var2, i2)) {
                                zK = false;
                            } else {
                                cqi cqiVar = eqi.c;
                                if (Double.doubleToLongBits(cqiVar.b(j, qv5Var)) != Double.doubleToLongBits(cqiVar.b(j, qv5Var2))) {
                                    zK = false;
                                }
                            }
                            break;
                        case 1:
                            if (!i(qv5Var, qv5Var2, i2)) {
                                zK = false;
                            } else {
                                cqi cqiVar2 = eqi.c;
                                if (Float.floatToIntBits(cqiVar2.c(j, qv5Var)) != Float.floatToIntBits(cqiVar2.c(j, qv5Var2))) {
                                    zK = false;
                                }
                            }
                            break;
                        case 2:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.g(j, qv5Var) != eqi.g(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 3:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.g(j, qv5Var) != eqi.g(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 4:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 5:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.g(j, qv5Var) != eqi.g(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 6:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 7:
                            if (!i(qv5Var, qv5Var2, i2)) {
                                zK = false;
                            } else {
                                cqi cqiVar3 = eqi.c;
                                if (cqiVar3.a(j, qv5Var) != cqiVar3.a(j, qv5Var2)) {
                                    zK = false;
                                }
                            }
                            break;
                        case 8:
                            if (!i(qv5Var, qv5Var2, i2) || !zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2))) {
                                zK = false;
                            }
                            break;
                        case 9:
                            if (!i(qv5Var, qv5Var2, i2) || !zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2))) {
                                zK = false;
                            }
                            break;
                        case 10:
                            if (!i(qv5Var, qv5Var2, i2) || !zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2))) {
                                zK = false;
                            }
                            break;
                        case 11:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 12:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 14:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.g(j, qv5Var) != eqi.g(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 15:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.f(j, qv5Var) != eqi.f(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 16:
                            if (!i(qv5Var, qv5Var2, i2) || eqi.g(j, qv5Var) != eqi.g(j, qv5Var2)) {
                                zK = false;
                            }
                            break;
                        case 17:
                            if (!i(qv5Var, qv5Var2, i2) || !zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2))) {
                                zK = false;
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
                            zK = zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2));
                            break;
                        case 50:
                            zK = zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2));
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
                            long j2 = iArr[i2 + 2] & 1048575;
                            if (eqi.f(j2, qv5Var) != eqi.f(j2, qv5Var2) || !zod.k(eqi.h(j, qv5Var), eqi.h(j, qv5Var2))) {
                                zK = false;
                            }
                            break;
                    }
                    if (zK) {
                    }
                }
                i2 += 3;
            } else {
                int i3 = this.f;
                while (true) {
                    int[] iArr2 = this.d;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j3 = iArr[i4 + 2] & 1048575;
                        if (eqi.f(j3, qv5Var) != eqi.f(j3, qv5Var2)) {
                            return false;
                        }
                        if (!o(0, i4, qv5Var)) {
                            long jX = x(i4) & 1048575;
                            if (zod.k(eqi.h(jX, qv5Var), eqi.h(jX, qv5Var2))) {
                            }
                        }
                        i3++;
                    } else {
                        this.g.getClass();
                        if (qv5Var.unknownFields.equals(qv5Var2.unknownFields)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.rod
    public final int h(qv5 qv5Var) {
        int i2;
        int iA;
        int length = this.a.length;
        int iHashCode = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iX = x(i3);
            int iW = w(iX);
            if (iW <= 50 || iW >= 69) {
                long j = iX & 1048575;
                int iHashCode2 = 37;
                switch (iW) {
                    case 0:
                        i2 = iHashCode * 53;
                        iA = l67.a(Double.doubleToLongBits(eqi.c.b(j, qv5Var)));
                        iHashCode = i2 + iA;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iA = Float.floatToIntBits(eqi.c.c(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 2:
                        i2 = iHashCode * 53;
                        iA = l67.a(eqi.g(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 3:
                        i2 = iHashCode * 53;
                        iA = l67.a(eqi.g(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case 5:
                        i2 = iHashCode * 53;
                        iA = l67.a(eqi.g(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case 7:
                        int i4 = iHashCode * 53;
                        boolean zA = eqi.c.a(j, qv5Var);
                        byte[] bArr = l67.a;
                        iHashCode = i4 + (zA ? 1231 : 1237);
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iA = ((String) eqi.h(j, qv5Var)).hashCode();
                        iHashCode = i2 + iA;
                        break;
                    case 9:
                        Object objH = eqi.h(j, qv5Var);
                        if (objH != null) {
                            iHashCode2 = objH.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iA = eqi.h(j, qv5Var).hashCode();
                        iHashCode = i2 + iA;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case 14:
                        i2 = iHashCode * 53;
                        iA = l67.a(eqi.g(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iA = eqi.f(j, qv5Var);
                        iHashCode = i2 + iA;
                        break;
                    case 16:
                        i2 = iHashCode * 53;
                        iA = l67.a(eqi.g(j, qv5Var));
                        iHashCode = i2 + iA;
                        break;
                    case 17:
                        Object objH2 = eqi.h(j, qv5Var);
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
                        i2 = iHashCode * 53;
                        iA = eqi.h(j, qv5Var).hashCode();
                        iHashCode = i2 + iA;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iA = eqi.h(j, qv5Var).hashCode();
                        iHashCode = i2 + iA;
                        break;
                }
            }
        }
        int i5 = this.f;
        while (true) {
            int[] iArr = this.d;
            if (i5 >= iArr.length) {
                this.g.getClass();
                return qv5Var.unknownFields.hashCode() + (iHashCode * 53);
            }
            int i6 = iArr[i5];
            if (!o(0, i6, qv5Var)) {
                iHashCode = eqi.h(x(i6) & 1048575, qv5Var).hashCode() + (iHashCode * 53);
            }
            i5++;
        }
    }

    public final boolean i(qv5 qv5Var, qv5 qv5Var2, int i2) {
        return l(i2, qv5Var) == l(i2, qv5Var2);
    }

    public final Object j(int i2) {
        return this.b[(i2 / 3) << 1];
    }

    public final rod k(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        rod rodVar = (rod) objArr[i3];
        if (rodVar != null) {
            return rodVar;
        }
        rod rodVarA = wfc.b.a((Class) objArr[i3 + 1]);
        objArr[i3] = rodVarA;
        return rodVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[RETURN] */
    public final boolean l(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            if ((eqi.f(j, obj) & (1 << (i3 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int iX = x(i2);
        long j2 = 1048575 & iX;
        switch (w(iX)) {
            case 0:
                if (Double.doubleToRawLongBits(eqi.c.b(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(eqi.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (eqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (eqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (eqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return eqi.c.a(j2, obj);
            case 8:
                Object objH = eqi.h(j2, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof rt1) {
                    return !rt1.t.equals(objH);
                }
                vbd.q();
                return false;
            case 9:
                if (eqi.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !rt1.t.equals(eqi.h(j2, obj));
            case 11:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (eqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (eqi.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (eqi.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (eqi.h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                vbd.q();
                return false;
        }
    }

    public final boolean m(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return l(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final boolean o(int i2, int i3, Object obj) {
        return eqi.f((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    public final void p(int i2, Object obj, Object obj2) {
        if (l(i2, obj2)) {
            long jX = x(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                w46.e(this.a[i2], obj2);
                return;
            }
            rod rodVarK = k(i2);
            if (!l(i2, obj)) {
                if (n(object)) {
                    qv5 qv5VarD = rodVarK.d();
                    rodVarK.a(qv5VarD, object);
                    unsafe.putObject(obj, jX, qv5VarD);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                u(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!n(object2)) {
                qv5 qv5VarD2 = rodVarK.d();
                rodVarK.a(qv5VarD2, object2);
                unsafe.putObject(obj, jX, qv5VarD2);
                object2 = qv5VarD2;
            }
            rodVarK.a(object2, object);
        }
    }

    public final void q(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (o(i3, i2, obj2)) {
            long jX = x(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                w46.e(iArr[i2], obj2);
                return;
            }
            rod rodVarK = k(i2);
            if (!o(i3, i2, obj)) {
                if (n(object)) {
                    qv5 qv5VarD = rodVarK.d();
                    rodVarK.a(qv5VarD, object);
                    unsafe.putObject(obj, jX, qv5VarD);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                v(i3, i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!n(object2)) {
                qv5 qv5VarD2 = rodVarK.d();
                rodVarK.a(qv5VarD2, object2);
                unsafe.putObject(obj, jX, qv5VarD2);
                object2 = qv5VarD2;
            }
            rodVarK.a(object2, object);
        }
    }

    public final void u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        eqi.m(obj, j, eqi.f(j, obj) | (1 << (i3 >>> 20)));
    }

    public final void v(int i2, int i3, Object obj) {
        eqi.m(obj, this.a[i3 + 2] & 1048575, i2);
    }

    public final int x(int i2) {
        return this.a[i2 + 1];
    }
}
