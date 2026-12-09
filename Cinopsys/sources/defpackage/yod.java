package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yod {
    public static final Class a;
    public static final cpi b;
    public static final cpi c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ufc ufcVar = ufc.c;
        cpi cpiVar = null;
        try {
            cls = Class.forName("androidx.glance.appwidget.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            ufc ufcVar2 = ufc.c;
            try {
                cls2 = Class.forName("androidx.glance.appwidget.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                cpiVar = (cpi) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = cpiVar;
        c = new cpi();
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h47)) {
            int iF = 0;
            while (i < size) {
                iF += mj2.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        h47 h47Var = (h47) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += mj2.f(h47Var.f(i));
            i++;
        }
        return iF2;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mj2.d(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mj2.d(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h47)) {
            int iF = 0;
            while (i < size) {
                iF += mj2.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        h47 h47Var = (h47) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += mj2.f(h47Var.f(i));
            i++;
        }
        return iF2;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sf8)) {
            int iF = 0;
            while (i < size) {
                iF += mj2.f(((Long) list.get(i)).longValue());
                i++;
            }
            return iF;
        }
        sf8 sf8Var = (sf8) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += mj2.f(sf8Var.e(i));
            i++;
        }
        return iF2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h47)) {
            int iA = 0;
            while (i < size) {
                iA += mj2.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        h47 h47Var = (h47) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += mj2.a(h47Var.f(i));
            i++;
        }
        return iA2;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sf8)) {
            int iB = 0;
            while (i < size) {
                iB += mj2.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        sf8 sf8Var = (sf8) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += mj2.b(sf8Var.e(i));
            i++;
        }
        return iB2;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h47)) {
            int iE = 0;
            while (i < size) {
                iE += mj2.e(((Integer) list.get(i)).intValue());
                i++;
            }
            return iE;
        }
        h47 h47Var = (h47) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += mj2.e(h47Var.f(i));
            i++;
        }
        return iE2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sf8)) {
            int iF = 0;
            while (i < size) {
                iF += mj2.f(((Long) list.get(i)).longValue());
                i++;
            }
            return iF;
        }
        sf8 sf8Var = (sf8) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += mj2.f(sf8Var.e(i));
            i++;
        }
        return iF2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void k(cpi cpiVar, Object obj, Object obj2) {
        cpiVar.getClass();
        pv5 pv5Var = (pv5) obj;
        zoi zoiVar = pv5Var.unknownFields;
        zoi zoiVar2 = ((pv5) obj2).unknownFields;
        zoi zoiVar3 = zoi.f;
        if (!zoiVar3.equals(zoiVar2)) {
            if (zoiVar3.equals(zoiVar)) {
                int i = zoiVar.a + zoiVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(zoiVar.b, i);
                System.arraycopy(zoiVar2.b, 0, iArrCopyOf, zoiVar.a, zoiVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(zoiVar.c, i);
                System.arraycopy(zoiVar2.c, 0, objArrCopyOf, zoiVar.a, zoiVar2.a);
                zoiVar = new zoi(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                zoiVar.getClass();
                if (!zoiVar2.equals(zoiVar3)) {
                    if (!zoiVar.e) {
                        vbd.i();
                        return;
                    }
                    int i2 = zoiVar.a + zoiVar2.a;
                    zoiVar.a(i2);
                    System.arraycopy(zoiVar2.b, 0, zoiVar.b, zoiVar.a, zoiVar2.a);
                    System.arraycopy(zoiVar2.c, 0, zoiVar.c, zoiVar.a, zoiVar2.a);
                    zoiVar.a = i2;
                }
            }
        }
        pv5Var.unknownFields = zoiVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof yk1;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (z2) {
            if (z) {
                mj2Var.t(i, 2);
                mj2Var.v(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                mj2Var.i(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        mj2Var.v(i3);
        while (i2 < list.size()) {
            mj2Var.h(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof je4;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (z2) {
            if (z) {
                mj2Var.t(i, 2);
                mj2Var.v(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                mj2Var.m(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        mj2Var.v(i3);
        while (i2 < list.size()) {
            mj2Var.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += mj2.f(((Integer) list.get(i3)).intValue());
            }
            mj2Var.v(iF);
            while (i2 < list.size()) {
                mj2Var.p(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                mj2Var.o(i, h47Var.f(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < h47Var.u; i4++) {
            iF2 += mj2.f(h47Var.f(i4));
        }
        mj2Var.v(iF2);
        while (i2 < h47Var.u) {
            mj2Var.p(h47Var.f(i2));
            i2++;
        }
    }

    public static void p(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.k(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            mj2Var.v(i3);
            while (i2 < list.size()) {
                mj2Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                mj2Var.k(i, h47Var.f(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < h47Var.u; i6++) {
            h47Var.f(i6);
            i5 += 4;
        }
        mj2Var.v(i5);
        while (i2 < h47Var.u) {
            mj2Var.l(h47Var.f(i2));
            i2++;
        }
    }

    public static void q(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof sf8;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.m(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            mj2Var.v(i3);
            while (i2 < list.size()) {
                mj2Var.n(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sf8 sf8Var = (sf8) list;
        if (!z) {
            while (i2 < 0) {
                mj2Var.m(i, sf8Var.e(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            sf8Var.e(i6);
            i5 += 8;
        }
        mj2Var.v(i5);
        while (i2 < 0) {
            mj2Var.n(sf8Var.e(i2));
            i2++;
        }
    }

    public static void r(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof hg5;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (z2) {
            if (z) {
                mj2Var.t(i, 2);
                mj2Var.v(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                mj2Var.k(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        mj2Var.v(i3);
        while (i2 < list.size()) {
            mj2Var.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += mj2.f(((Integer) list.get(i3)).intValue());
            }
            mj2Var.v(iF);
            while (i2 < list.size()) {
                mj2Var.p(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                mj2Var.o(i, h47Var.f(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < h47Var.u; i4++) {
            iF2 += mj2.f(h47Var.f(i4));
        }
        mj2Var.v(iF2);
        while (i2 < h47Var.u) {
            mj2Var.p(h47Var.f(i2));
            i2++;
        }
    }

    public static void t(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof sf8;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.w(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += mj2.f(((Long) list.get(i3)).longValue());
            }
            mj2Var.v(iF);
            while (i2 < list.size()) {
                mj2Var.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sf8 sf8Var = (sf8) list;
        if (!z) {
            while (i2 < 0) {
                mj2Var.w(i, sf8Var.e(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += mj2.f(sf8Var.e(i4));
        }
        mj2Var.v(iF2);
        while (i2 < 0) {
            mj2Var.x(sf8Var.e(i2));
            i2++;
        }
    }

    public static void u(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.k(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            mj2Var.v(i3);
            while (i2 < list.size()) {
                mj2Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                mj2Var.k(i, h47Var.f(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < h47Var.u; i6++) {
            h47Var.f(i6);
            i5 += 4;
        }
        mj2Var.v(i5);
        while (i2 < h47Var.u) {
            mj2Var.l(h47Var.f(i2));
            i2++;
        }
    }

    public static void v(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof sf8;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.m(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            mj2Var.v(i3);
            while (i2 < list.size()) {
                mj2Var.n(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sf8 sf8Var = (sf8) list;
        if (!z) {
            while (i2 < 0) {
                mj2Var.m(i, sf8Var.e(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            sf8Var.e(i6);
            i5 += 8;
        }
        mj2Var.v(i5);
        while (i2 < 0) {
            mj2Var.n(sf8Var.e(i2));
            i2++;
        }
    }

    public static void w(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    mj2Var.u(i, (iIntValue << 1) ^ (iIntValue >> 31));
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += mj2.a(((Integer) list.get(i3)).intValue());
            }
            mj2Var.v(iA);
            while (i2 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i2)).intValue();
                mj2Var.v((iIntValue2 << 1) ^ (iIntValue2 >> 31));
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                int iF = h47Var.f(i2);
                mj2Var.u(i, (iF << 1) ^ (iF >> 31));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < h47Var.u; i4++) {
            iA2 += mj2.a(h47Var.f(i4));
        }
        mj2Var.v(iA2);
        while (i2 < h47Var.u) {
            int iF2 = h47Var.f(i2);
            mj2Var.v((iF2 << 1) ^ (iF2 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof sf8;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    mj2Var.w(i, (jLongValue << 1) ^ (jLongValue >> 63));
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += mj2.b(((Long) list.get(i3)).longValue());
            }
            mj2Var.v(iB);
            while (i2 < list.size()) {
                long jLongValue2 = ((Long) list.get(i2)).longValue();
                mj2Var.x((jLongValue2 << 1) ^ (jLongValue2 >> 63));
                i2++;
            }
            return;
        }
        sf8 sf8Var = (sf8) list;
        if (!z) {
            while (i2 < 0) {
                long jE = sf8Var.e(i2);
                mj2Var.w(i, (jE << 1) ^ (jE >> 63));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iB2 += mj2.b(sf8Var.e(i4));
        }
        mj2Var.v(iB2);
        while (i2 < 0) {
            long jE2 = sf8Var.e(i2);
            mj2Var.x((jE2 << 1) ^ (jE2 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof h47;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += mj2.e(((Integer) list.get(i3)).intValue());
            }
            mj2Var.v(iE);
            while (i2 < list.size()) {
                mj2Var.v(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        h47 h47Var = (h47) list;
        if (!z) {
            while (i2 < h47Var.u) {
                mj2Var.u(i, h47Var.f(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < h47Var.u; i4++) {
            iE2 += mj2.e(h47Var.f(i4));
        }
        mj2Var.v(iE2);
        while (i2 < h47Var.u) {
            mj2Var.v(h47Var.f(i2));
            i2++;
        }
    }

    public static void z(int i, List list, ztk ztkVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof sf8;
        mj2 mj2Var = (mj2) ztkVar.t;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    mj2Var.w(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            mj2Var.t(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += mj2.f(((Long) list.get(i3)).longValue());
            }
            mj2Var.v(iF);
            while (i2 < list.size()) {
                mj2Var.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sf8 sf8Var = (sf8) list;
        if (!z) {
            while (i2 < 0) {
                mj2Var.w(i, sf8Var.e(i2));
                i2++;
            }
            return;
        }
        mj2Var.t(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += mj2.f(sf8Var.e(i4));
        }
        mj2Var.v(iF2);
        while (i2 < 0) {
            mj2Var.x(sf8Var.e(i2));
            i2++;
        }
    }

    public static Object j(Object obj, int i, h67 h67Var, Object obj2, cpi cpiVar) {
        return obj2;
    }
}
