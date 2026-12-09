package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class zod {
    public static final Class a;
    public static final dvg b;

    static {
        Class<?> cls;
        Class cls2 = rr.a;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = new dvg((byte) 4);
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g47)) {
            int iD = 0;
            while (i < size) {
                iD += ij2.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        g47 g47Var = (g47) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += ij2.d(g47Var.f(i));
            i++;
        }
        return iD2;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ij2.b(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ij2.b(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g47)) {
            int iD = 0;
            while (i < size) {
                iD += ij2.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        g47 g47Var = (g47) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += ij2.d(g47Var.f(i));
            i++;
        }
        return iD2;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            iD += ij2.d(((Long) list.get(i)).longValue());
        }
        return iD;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g47)) {
            int iA = 0;
            while (i < size) {
                iA += ij2.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        g47 g47Var = (g47) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += ij2.a(g47Var.f(i));
            i++;
        }
        return iA2;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iD += ij2.d((jLongValue << 1) ^ (jLongValue >> 63));
        }
        return iD;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g47)) {
            int iC = 0;
            while (i < size) {
                iC += ij2.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        g47 g47Var = (g47) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += ij2.c(g47Var.f(i));
            i++;
        }
        return iC2;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i = 0; i < size; i++) {
            iD += ij2.d(((Long) list.get(i)).longValue());
        }
        return iD;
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
    public static void j(dvg dvgVar, Object obj, Object obj2) {
        dvgVar.getClass();
        qv5 qv5Var = (qv5) obj;
        api apiVar = qv5Var.unknownFields;
        api apiVar2 = ((qv5) obj2).unknownFields;
        api apiVar3 = api.f;
        if (!apiVar3.equals(apiVar2)) {
            if (apiVar3.equals(apiVar)) {
                int i = apiVar.a + apiVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(apiVar.b, i);
                System.arraycopy(apiVar2.b, 0, iArrCopyOf, apiVar.a, apiVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(apiVar.c, i);
                System.arraycopy(apiVar2.c, 0, objArrCopyOf, apiVar.a, apiVar2.a);
                apiVar = new api(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                apiVar.getClass();
                if (!apiVar2.equals(apiVar3)) {
                    if (!apiVar.e) {
                        vbd.i();
                        return;
                    }
                    int i2 = apiVar.a + apiVar2.a;
                    int[] iArr = apiVar.b;
                    if (i2 > iArr.length) {
                        int i3 = apiVar.a;
                        int i4 = (i3 / 2) + i3;
                        if (i4 < i2) {
                            i4 = i2;
                        }
                        if (i4 < 8) {
                            i4 = 8;
                        }
                        apiVar.b = Arrays.copyOf(iArr, i4);
                        apiVar.c = Arrays.copyOf(apiVar.c, i4);
                    }
                    System.arraycopy(apiVar2.b, 0, apiVar.b, apiVar.a, apiVar2.a);
                    System.arraycopy(apiVar2.c, 0, apiVar.c, apiVar.a, apiVar2.a);
                    apiVar.a = i2;
                }
            }
        }
        qv5Var.unknownFields = apiVar;
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void l(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                ij2Var.m(i, 0);
                ij2Var.e(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        ij2Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ij2Var.o(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ij2Var.e(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void m(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                ij2Var.m(i, 1);
                ij2Var.i(jDoubleToRawLongBits);
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.o(i3);
        while (i2 < list.size()) {
            ij2Var.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void n(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += ij2.d(((Integer) list.get(i3)).intValue());
            }
            ij2Var.o(iD);
            while (i2 < list.size()) {
                ij2Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                ij2Var.j(i, g47Var.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < g47Var.u; i4++) {
            iD2 += ij2.d(g47Var.f(i4));
        }
        ij2Var.o(iD2);
        while (i2 < g47Var.u) {
            ij2Var.k(g47Var.f(i2));
            i2++;
        }
    }

    public static void o(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ij2Var.o(i3);
            while (i2 < list.size()) {
                ij2Var.h(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                ij2Var.g(i, g47Var.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g47Var.u; i6++) {
            g47Var.f(i6);
            i5 += 4;
        }
        ij2Var.o(i5);
        while (i2 < g47Var.u) {
            ij2Var.h(g47Var.f(i2));
            i2++;
        }
    }

    public static void p(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.m(i, 1);
                ij2Var.i(jLongValue);
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.o(i3);
        while (i2 < list.size()) {
            ij2Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void q(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ij2Var.g(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ij2Var.o(i3);
        while (i2 < list.size()) {
            ij2Var.h(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void r(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += ij2.d(((Integer) list.get(i3)).intValue());
            }
            ij2Var.o(iD);
            while (i2 < list.size()) {
                ij2Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                ij2Var.j(i, g47Var.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < g47Var.u; i4++) {
            iD2 += ij2.d(g47Var.f(i4));
        }
        ij2Var.o(iD2);
        while (i2 < g47Var.u) {
            ij2Var.k(g47Var.f(i2));
            i2++;
        }
    }

    public static void s(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.m(i, 0);
                ij2Var.p(jLongValue);
            }
            return;
        }
        ij2Var.m(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += ij2.d(((Long) list.get(i3)).longValue());
        }
        ij2Var.o(iD);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ij2Var.p(((Long) list.get(i4)).longValue());
        }
    }

    public static void t(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.g(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ij2Var.o(i3);
            while (i2 < list.size()) {
                ij2Var.h(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                ij2Var.g(i, g47Var.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g47Var.u; i6++) {
            g47Var.f(i6);
            i5 += 4;
        }
        ij2Var.o(i5);
        while (i2 < g47Var.u) {
            ij2Var.h(g47Var.f(i2));
            i2++;
        }
    }

    public static void u(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.m(i, 1);
                ij2Var.i(jLongValue);
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ij2Var.o(i3);
        while (i2 < list.size()) {
            ij2Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void v(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    ij2Var.n(i, (iIntValue << 1) ^ (iIntValue >> 31));
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += ij2.a(((Integer) list.get(i3)).intValue());
            }
            ij2Var.o(iA);
            while (i2 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i2)).intValue();
                ij2Var.o((iIntValue2 << 1) ^ (iIntValue2 >> 31));
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                int iF = g47Var.f(i2);
                ij2Var.n(i, (iF << 1) ^ (iF >> 31));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < g47Var.u; i4++) {
            iA2 += ij2.a(g47Var.f(i4));
        }
        ij2Var.o(iA2);
        while (i2 < g47Var.u) {
            int iF2 = g47Var.f(i2);
            ij2Var.o((iF2 << 1) ^ (iF2 >> 31));
            i2++;
        }
    }

    public static void w(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.m(i, 0);
                ij2Var.p((jLongValue << 1) ^ (jLongValue >> 63));
            }
            return;
        }
        ij2Var.m(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iD += ij2.d((jLongValue2 << 1) ^ (jLongValue2 >> 63));
        }
        ij2Var.o(iD);
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            ij2Var.p((jLongValue3 << 1) ^ (jLongValue3 >> 63));
        }
    }

    public static void x(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof g47;
        ij2 ij2Var = (ij2) ehdVar.q;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    ij2Var.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ij2Var.m(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += ij2.c(((Integer) list.get(i3)).intValue());
            }
            ij2Var.o(iC);
            while (i2 < list.size()) {
                ij2Var.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g47 g47Var = (g47) list;
        if (!z) {
            while (i2 < g47Var.u) {
                ij2Var.n(i, g47Var.f(i2));
                i2++;
            }
            return;
        }
        ij2Var.m(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < g47Var.u; i4++) {
            iC2 += ij2.c(g47Var.f(i4));
        }
        ij2Var.o(iC2);
        while (i2 < g47Var.u) {
            ij2Var.o(g47Var.f(i2));
            i2++;
        }
    }

    public static void y(int i, List list, ehd ehdVar, boolean z) throws kj2 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ij2 ij2Var = (ij2) ehdVar.q;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ij2Var.m(i, 0);
                ij2Var.p(jLongValue);
            }
            return;
        }
        ij2Var.m(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += ij2.d(((Long) list.get(i3)).longValue());
        }
        ij2Var.o(iD);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ij2Var.p(((Long) list.get(i4)).longValue());
        }
    }
}
