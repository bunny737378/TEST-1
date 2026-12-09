package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class lra implements mx1 {
    public static final /* synthetic */ int[] q = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146};

    public static void A(String str, String str2, ArrayList arrayList) {
        arrayList.add(new k3b(str, str2));
    }

    public static void B(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void C(StringBuilder sb, String str, int i, String str2, int i2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    public static float D(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static /* synthetic */ int E(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] F(int i) {
        int[] iArr = new int[i];
        System.arraycopy(q, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int d(float f, float f2, float f3) {
        return Math.round((f + f2) * f3);
    }

    public static int e(int i, int i2, int i3, int i4) {
        return i + i2 + i3 + i4;
    }

    public static wv2 f(Object obj) {
        d26.N(obj);
        return new wv2();
    }

    public static wv2 g(String str) {
        j17.d(str);
        return new wv2();
    }

    public static ne4 h(ea0 ea0Var, int i) {
        return ne4.c(new da0(ea0Var, i));
    }

    public static ne4 i(fa0 fa0Var, int i) {
        return ne4.c(new da0(fa0Var, i));
    }

    public static ggc j(long j, zk4 zk4Var) {
        return zk4Var.a(new wl2(j));
    }

    public static ClassCastException k(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static Integer l(jjd jjdVar, int i) throws Exception {
        jjdVar.close();
        return new Integer(i);
    }

    public static Object m(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String n(int i, int i2, String str, String str2, String str3) {
        return str + str2 + i + str3 + i2;
    }

    public static String o(String str, float f, String str2, float f2, String str3) {
        return str + f + str2 + f2 + str3;
    }

    public static String p(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String q(String str, StringBuilder sb, List list) {
        qgl.h(list.size(), sb);
        sb.append(str);
        return sb.toString();
    }

    public static String r(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static String s(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder t(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder u(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void v(ai2 ai2Var, long j) {
        ai2Var.H().q();
        ai2Var.j0(j);
    }

    public static void w(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, ne4 ne4Var5) {
        ne4Var.getClass();
        ne4Var2.getClass();
        ne4Var3.getClass();
        ne4Var4.getClass();
        ne4Var5.getClass();
    }

    public static void x(uu5 uu5Var, boolean z, boolean z2, boolean z3) {
        uu5Var.r(z);
        uu5Var.r(z2);
        uu5Var.r(z3);
    }

    public static void y(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.c();
        q6bVar.j(f, f2);
        q6bVar.h(f3, f4);
    }

    public static /* synthetic */ void z(Object obj) {
        if (obj == null) {
            return;
        }
        w46.o();
    }
}
