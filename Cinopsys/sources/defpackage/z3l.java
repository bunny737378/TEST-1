package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class z3l {
    public static final dyk a;

    static {
        int i = gzk.a;
        a = new dyk((byte) 14);
    }

    public static void a(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    ij2Var.A(i, (iIntValue << 1) ^ (iIntValue >> 31));
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iE += ij2.E((iIntValue2 << 1) ^ (iIntValue2 >> 31));
            }
            ij2Var.B(iE);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                ij2Var.B((iIntValue3 << 1) ^ (iIntValue3 >> 31));
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                int iF = d1lVar.f(i2);
                ij2Var.A(i, (iF << 1) ^ (iF >> 31));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < d1lVar.size(); i4++) {
            int iF2 = d1lVar.f(i4);
            iE2 += ij2.E((iF2 << 1) ^ (iF2 >> 31));
        }
        ij2Var.B(iE2);
        while (i2 < d1lVar.size()) {
            int iF3 = d1lVar.f(i2);
            ij2Var.B((iF3 << 1) ^ (iF3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.C(i, (jLongValue << 1) ^ (jLongValue >> 63));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iF += ij2.F((jLongValue2 << 1) ^ (jLongValue2 >> 63));
        }
        ij2Var.B(iF);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            ij2Var.D((jLongValue3 << 1) ^ (jLongValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.A(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += ij2.E(((Integer) list.get(i3)).intValue());
            }
            ij2Var.B(iE);
            while (i2 < list.size()) {
                ij2Var.B(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                ij2Var.A(i, d1lVar.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < d1lVar.size(); i4++) {
            iE2 += ij2.E(d1lVar.f(i4));
        }
        ij2Var.B(iE2);
        while (i2 < d1lVar.size()) {
            ij2Var.B(d1lVar.f(i2));
            i2++;
        }
    }

    public static void d(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.C(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ij2.F(((Long) list.get(i3)).longValue());
        }
        ij2Var.B(iF);
        while (i2 < list.size()) {
            ij2Var.D(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d1l)) {
            int iF = 0;
            while (i < size) {
                iF += ij2.F(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        d1l d1lVar = (d1l) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += ij2.F(d1lVar.f(i));
            i++;
        }
        return iF2;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ij2.E(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ij2.E(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d1l)) {
            int iF = 0;
            while (i < size) {
                iF += ij2.F(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        d1l d1lVar = (d1l) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += ij2.F(d1lVar.f(i));
            i++;
        }
        return iF2;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += ij2.F(((Long) list.get(i)).longValue());
        }
        return iF;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d1l)) {
            int iE = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iE += ij2.E((iIntValue << 1) ^ (iIntValue >> 31));
                i++;
            }
            return iE;
        }
        d1l d1lVar = (d1l) list;
        int iE2 = 0;
        while (i < size) {
            int iF = d1lVar.f(i);
            iE2 += ij2.E((iF << 1) ^ (iF >> 31));
            i++;
        }
        return iE2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iF += ij2.F((jLongValue << 1) ^ (jLongValue >> 63));
        }
        return iF;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof d1l)) {
            int iE = 0;
            while (i < size) {
                iE += ij2.E(((Integer) list.get(i)).intValue());
                i++;
            }
            return iE;
        }
        d1l d1lVar = (d1l) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += ij2.E(d1lVar.f(i));
            i++;
        }
        return iE2;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += ij2.F(((Long) list.get(i)).longValue());
        }
        return iF;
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
    public static void o(Object obj, Object obj2) {
        a1l a1lVar = (a1l) obj;
        t4l t4lVar = a1lVar.zzc;
        t4l t4lVar2 = ((a1l) obj2).zzc;
        t4l t4lVar3 = t4l.f;
        if (!t4lVar3.equals(t4lVar2)) {
            if (t4lVar3.equals(t4lVar)) {
                int i = t4lVar.a + t4lVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(t4lVar.b, i);
                System.arraycopy(t4lVar2.b, 0, iArrCopyOf, t4lVar.a, t4lVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(t4lVar.c, i);
                System.arraycopy(t4lVar2.c, 0, objArrCopyOf, t4lVar.a, t4lVar2.a);
                t4lVar = new t4l(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                t4lVar.getClass();
                if (!t4lVar2.equals(t4lVar3)) {
                    if (!t4lVar.e) {
                        vbd.i();
                        return;
                    }
                    int i2 = t4lVar.a + t4lVar2.a;
                    t4lVar.e(i2);
                    System.arraycopy(t4lVar2.b, 0, t4lVar.b, t4lVar.a, t4lVar2.a);
                    System.arraycopy(t4lVar2.c, 0, t4lVar.c, t4lVar.a, t4lVar2.a);
                    t4lVar.a = i2;
                }
            }
        }
        a1lVar.zzc = t4lVar;
    }

    public static void p(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                ij2Var.B(i << 3);
                ij2Var.q(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ij2Var.B(i3);
        while (i2 < list.size()) {
            ij2Var.q(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.u(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.B(i3);
        while (i2 < list.size()) {
            ij2Var.v(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.w(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += ij2.F(((Integer) list.get(i3)).intValue());
            }
            ij2Var.B(iF);
            while (i2 < list.size()) {
                ij2Var.x(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                ij2Var.w(i, d1lVar.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < d1lVar.size(); i4++) {
            iF2 += ij2.F(d1lVar.f(i4));
        }
        ij2Var.B(iF2);
        while (i2 < d1lVar.size()) {
            ij2Var.x(d1lVar.f(i2));
            i2++;
        }
    }

    public static void s(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ij2Var.B(i3);
            while (i2 < list.size()) {
                ij2Var.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                ij2Var.s(i, d1lVar.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < d1lVar.size(); i6++) {
            d1lVar.f(i6);
            i5 += 4;
        }
        ij2Var.B(i5);
        while (i2 < d1lVar.size()) {
            ij2Var.t(d1lVar.f(i2));
            i2++;
        }
    }

    public static void t(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.u(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.B(i3);
        while (i2 < list.size()) {
            ij2Var.v(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.s(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ij2Var.B(i3);
        while (i2 < list.size()) {
            ij2Var.t(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.w(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += ij2.F(((Integer) list.get(i3)).intValue());
            }
            ij2Var.B(iF);
            while (i2 < list.size()) {
                ij2Var.x(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                ij2Var.w(i, d1lVar.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < d1lVar.size(); i4++) {
            iF2 += ij2.F(d1lVar.f(i4));
        }
        ij2Var.B(iF2);
        while (i2 < d1lVar.size()) {
            ij2Var.x(d1lVar.f(i2));
            i2++;
        }
    }

    public static void w(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.C(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ij2.F(((Long) list.get(i3)).longValue());
        }
        ij2Var.B(iF);
        while (i2 < list.size()) {
            ij2Var.D(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!(list instanceof d1l)) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.z(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ij2Var.B(i3);
            while (i2 < list.size()) {
                ij2Var.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        d1l d1lVar = (d1l) list;
        if (!z) {
            while (i2 < d1lVar.size()) {
                ij2Var.s(i, d1lVar.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < d1lVar.size(); i6++) {
            d1lVar.f(i6);
            i5 += 4;
        }
        ij2Var.B(i5);
        while (i2 < d1lVar.size()) {
            ij2Var.t(d1lVar.f(i2));
            i2++;
        }
    }

    public static void y(int i, List list, b0l b0lVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) b0lVar.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.u(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ij2Var.z(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.B(i3);
        while (i2 < list.size()) {
            ij2Var.v(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
