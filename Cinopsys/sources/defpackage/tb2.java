package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class tb2 {
    public static void A(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static void B(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.i(f, f2);
        q6bVar.i(f3, f4);
        q6bVar.c();
    }

    public static void C(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.h(f, f2);
        q6bVar.g(f3);
        q6bVar.o(f4);
        q6bVar.c();
    }

    public static /* synthetic */ byte a(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static int b(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static int c(int i, int i2, long j) {
        return i2 - (Long.numberOfLeadingZeros(j) * i);
    }

    public static int d(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static g2 e(ws4 ws4Var, ws4 ws4Var2) {
        ws4Var.getClass();
        return new g2(ws4Var2);
    }

    public static wv2 f(String str) {
        g13.b(str);
        return new wv2();
    }

    public static ea6 g(uu5 uu5Var) {
        ea6 ea6Var = new ea6();
        uu5Var.t0(ea6Var);
        return ea6Var;
    }

    public static c3a h(uu5 uu5Var) {
        c3a c3aVar = new c3a();
        uu5Var.t0(c3aVar);
        return c3aVar;
    }

    public static q6b i(float f, float f2) {
        q6b q6bVar = new q6b();
        q6bVar.j(f, f2);
        return q6bVar;
    }

    public static Object j(t3a t3aVar, String str) {
        return t3aVar.c(new qpb(str));
    }

    public static String k(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String l(String str, int i, String str2, String str3, String str4) {
        return str + i + str2 + str3 + str4;
    }

    public static String m(String str, long j) {
        return str + j;
    }

    public static String n(String str, String str2, String str3, int i, String str4) {
        return str + str2 + str3 + i + str4;
    }

    public static String o(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static String p(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String r(Object[] objArr, int i, String str, StringBuilder sb) {
        sb.append(String.format(str, Arrays.copyOf(objArr, i)));
        return sb.toString();
    }

    public static StringBuilder s(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static ArrayList u(ws4 ws4Var) {
        ArrayList arrayList = new ArrayList();
        ws4Var.getClass();
        return arrayList;
    }

    public static ArrayList v(Object obj) {
        d26.N(obj);
        return new ArrayList();
    }

    public static ArrayList w(List list) {
        list.getClass();
        return new ArrayList();
    }

    public static void x(int i, uu5 uu5Var, e00 e00Var, uu5 uu5Var2) {
        tl8.P(e00Var, uu5Var, Integer.valueOf(i));
        tl8.K(uu5Var2);
    }

    public static void y(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.h(f, f2);
        q6bVar.c();
        q6bVar.j(f3, f4);
    }

    public static void z(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }
}
