package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b3 {
    public static /* synthetic */ boolean A(rp1 rp1Var, r5e r5eVar, r5e r5eVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rp1.A;
        while (!atomicReferenceFieldUpdater.compareAndSet(rp1Var, r5eVar, r5eVar2)) {
            if (atomicReferenceFieldUpdater.get(rp1Var) != r5eVar) {
                return false;
            }
        }
        return true;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f / f2) * f3);
    }

    public static void C(god godVar, float f, float f2, float f3, float f4) {
        godVar.getClass();
        godVar.e(f, f2);
        godVar.d(f3, f4);
    }

    public static /* synthetic */ String D(int i) {
        if (i == 1) {
            return "OK";
        }
        if (i == 2) {
            return "TRANSIENT_ERROR";
        }
        if (i != 3) {
            return i != 4 ? "null" : "INVALID_PAYLOAD";
        }
        return "FATAL_ERROR";
    }

    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "account_selection_token";
            case 2:
                return "account_selection_state";
            case 3:
                return "allow_multiple";
            case 4:
                return "mimetypes";
            case 5:
                return "file_ids";
            case 6:
                return "trigger_onepick";
            case 7:
                return "allow_folder_selection";
            case 8:
                return "stid";
            case 9:
                return "stids";
            case 10:
                return "stc";
            case 11:
                return "itk";
            default:
                throw null;
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (f * f2 * f3) + f4;
    }

    public static float c(float f, float f2, float f3, float f4, int i) {
        return (k2g.U(f, f2, i) * f3) + f4;
    }

    public static float d(float f, float f2, float f3, int i, int i2) {
        return (k2g.V(f, i, i2) * f2) + f3;
    }

    public static float e(god godVar, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        godVar.h(f, f2, f3, f4);
        return (f5 * f6) + f7;
    }

    public static wv2 f(String str) {
        a78.b(str);
        return new wv2();
    }

    public static sr9 g(float f, float f2, float f3, float f4, pr9 pr9Var) {
        return dtk.g(pr9Var, new z3g(f, f2, f3, f4));
    }

    public static sr9 h(float f, float f2, float f3, float f4, sr9 sr9Var) {
        return dtk.g(sr9Var, new z3g(f, f2, f3, f4));
    }

    public static sr9 i(float f, sr9 sr9Var, boolean z) {
        return sr9Var.K(new xj7(f, z));
    }

    public static q6b j(float f, float f2, float f3, float f4) {
        q6b q6bVar = new q6b();
        q6bVar.j(f, f2);
        q6bVar.i(f3, f4);
        return q6bVar;
    }

    public static String k(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String l(long j, String str, String str2, String str3) {
        return str + j + str2 + str3;
    }

    public static String m(String str, rwg rwgVar, String str2, rwg rwgVar2) {
        return str + rwgVar + str2 + rwgVar2;
    }

    public static StringBuilder n(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, Integer num, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(num);
        sb.append(str4);
        return sb;
    }

    public static Iterator p(uu5 uu5Var, sr9 sr9Var, e00 e00Var, int i, List list) {
        tl8.P(e00Var, uu5Var, sr9Var);
        uu5Var.i0(i);
        return list.iterator();
    }

    public static LinkedHashSet q(LinkedHashMap linkedHashMap, String str, lwg lwgVar) {
        linkedHashMap.put(str, lwgVar);
        return new LinkedHashSet();
    }

    public static void r(float f, int i, uu5 uu5Var, uu5 uu5Var2, pr9 pr9Var) {
        uu5Var.i0(i);
        ayc.k(uu5Var2, ttf.t(pr9Var, f));
    }

    public static void s(long j, t3a t3aVar, qpb qpbVar) {
        t3aVar.e(qpbVar, new Long(j));
    }

    public static void t(uu5 uu5Var, boolean z, pr9 pr9Var, float f, uu5 uu5Var2) {
        uu5Var.r(z);
        ayc.k(uu5Var2, ttf.h(pr9Var, f));
    }

    public static void u(god godVar, float f, float f2, float f3, float f4) {
        godVar.d(f, f2);
        godVar.d(f3, f4);
        godVar.m();
    }

    public static void v(Integer num, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(num);
        sb.append(str3);
    }

    public static void w(StringBuilder sb, mx6 mx6Var, String str, boolean z, String str2) {
        sb.append(mx6Var);
        sb.append(str);
        sb.append(z);
        sb.append(str2);
    }

    public static void x(StringBuilder sb, String str, String str2, List list, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
    }

    public static void y(StringBuilder sb, List list, String str, List list2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(list2);
        sb.append(str2);
    }

    public static /* synthetic */ boolean z(rp1 rp1Var, r5e r5eVar, k42 k42Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rp1.A;
        while (!atomicReferenceFieldUpdater.compareAndSet(rp1Var, r5eVar, k42Var)) {
            if (atomicReferenceFieldUpdater.get(rp1Var) != r5eVar) {
                return false;
            }
        }
        return true;
    }
}
