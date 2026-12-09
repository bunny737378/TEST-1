package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class apd {
    public static final Class a;
    public static final pp6 b;

    static {
        Class<?> cls;
        Class cls2 = sr.a;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = new pp6((byte) 20);
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bz.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bz.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bz.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bz.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bz.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iH += bz.h((iIntValue << 1) ^ (iIntValue >> 31));
        }
        return iH;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long jLongValue = ((Long) list.get(i2)).longValue();
            i += bz.i((jLongValue << 1) ^ (jLongValue >> 63));
        }
        return i;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i = 0; i < size; i++) {
            iH += bz.h(((Integer) list.get(i)).intValue());
        }
        return iH;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bz.i(((Long) list.get(i2)).longValue());
        }
        return i;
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
    public static void k(pp6 pp6Var, Object obj, Object obj2) {
        pp6Var.getClass();
        rv5 rv5Var = (rv5) obj;
        bpi bpiVar = rv5Var.unknownFields;
        bpi bpiVar2 = ((rv5) obj2).unknownFields;
        bpi bpiVar3 = bpi.f;
        if (!bpiVar3.equals(bpiVar2)) {
            if (bpiVar3.equals(bpiVar)) {
                int i = bpiVar.a + bpiVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(bpiVar.b, i);
                System.arraycopy(bpiVar2.b, 0, iArrCopyOf, bpiVar.a, bpiVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(bpiVar.c, i);
                System.arraycopy(bpiVar2.c, 0, objArrCopyOf, bpiVar.a, bpiVar2.a);
                bpiVar = new bpi(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                bpiVar.getClass();
                if (!bpiVar2.equals(bpiVar3)) {
                    if (!bpiVar.e) {
                        vbd.i();
                        return;
                    }
                    int i2 = bpiVar.a + bpiVar2.a;
                    bpiVar.a(i2);
                    System.arraycopy(bpiVar2.b, 0, bpiVar.b, bpiVar.a, bpiVar2.a);
                    System.arraycopy(bpiVar2.c, 0, bpiVar.c, bpiVar.a, bpiVar2.a);
                    bpiVar.a = i2;
                }
            }
        }
        rv5Var.unknownFields = bpiVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.r(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.p(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.w(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.x(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.y(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += bz.i(((Integer) list.get(i4)).intValue());
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.z(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.w(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.x(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.u(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.v(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.y(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += bz.i(((Integer) list.get(i4)).intValue());
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.z(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.G(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += bz.i(((Long) list.get(i4)).longValue());
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.H(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.w(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.x(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                bzVar.E(i, (iIntValue << 1) ^ (iIntValue >> 31));
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iH += bz.h((iIntValue2 << 1) ^ (iIntValue2 >> 31));
        }
        bzVar.F(iH);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            bzVar.F((iIntValue3 << 1) ^ (iIntValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                bzVar.G(i, (jLongValue << 1) ^ (jLongValue >> 63));
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue2 = ((Long) list.get(i4)).longValue();
            i3 += bz.i((jLongValue2 << 1) ^ (jLongValue2 >> 63));
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            bzVar.H((jLongValue3 << 1) ^ (jLongValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.E(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += bz.h(((Integer) list.get(i3)).intValue());
        }
        bzVar.F(iH);
        while (i2 < list.size()) {
            bzVar.F(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, p26 p26Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bz bzVar = (bz) p26Var.t;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                bzVar.G(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        bzVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += bz.i(((Long) list.get(i4)).longValue());
        }
        bzVar.F(i3);
        while (i2 < list.size()) {
            bzVar.H(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, j67 j67Var, Object obj2, pp6 pp6Var) {
        return obj2;
    }
}
