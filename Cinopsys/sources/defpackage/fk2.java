package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class fk2 {
    public static /* synthetic */ boolean A(h23 h23Var, Object obj, h23 h23Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h23.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(h23Var, obj, h23Var2)) {
            if (atomicReferenceFieldUpdater.get(h23Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReference atomicReference, tdb tdbVar, tdb tdbVar2) {
        while (!atomicReference.compareAndSet(tdbVar, tdbVar2)) {
            if (atomicReference.get() != tdbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String C(int i) {
        if (i == 1) {
            return "UNKNOWN";
        }
        if (i == 2) {
            return "CONFIG_UPDATE_STREAM_ERROR";
        }
        if (i == 3) {
            return "CONFIG_UPDATE_MESSAGE_INVALID";
        }
        if (i != 4) {
            return i != 5 ? "null" : "CONFIG_UPDATE_UNAVAILABLE";
        }
        return "CONFIG_UPDATE_NOT_FETCHED";
    }

    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "_fstec";
            case 2:
                return "_fsntc";
            case 3:
                return "_tsns";
            case 4:
                return "_fr_tot";
            case 5:
                return "_fr_slo";
            case 6:
                return "_fr_fzn";
            default:
                throw null;
        }
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(int i, int i2, et5 et5Var) {
        return (et5Var.hashCode() + i) * i2;
    }

    public static int d(mx6 mx6Var, int i, int i2) {
        return (mx6Var.hashCode() + i) * i2;
    }

    public static int e(wh9 wh9Var, int i, int i2) {
        return (wh9Var.hashCode() + i) * i2;
    }

    public static int f(tdb tdbVar, int i, int i2) {
        return (tdbVar.hashCode() + i) * i2;
    }

    public static ck5 g(uu5 uu5Var) {
        ck5 ck5Var = new ck5();
        uu5Var.t0(ck5Var);
        return ck5Var;
    }

    public static xj7 h(pr9 pr9Var, float f, uu5 uu5Var, float f2, boolean z) {
        ayc.k(uu5Var, ttf.t(pr9Var, f));
        return new xj7(f2, z);
    }

    public static k3b i(int i, pn1 pn1Var) {
        return new k3b(pn1Var, new kh7(i));
    }

    public static k3b j(int i, u63 u63Var) {
        return new k3b(u63Var, new t63(i));
    }

    public static k3b k(int i, qhd qhdVar) {
        return new k3b(qhdVar, new kh7(i));
    }

    public static String l(float f, int i, uu5 uu5Var, uu5 uu5Var2, pr9 pr9Var) {
        ayc.k(uu5Var, ttf.h(pr9Var, f));
        return ual.d0(i, uu5Var2);
    }

    public static String m(int i, String str, String str2, String str3) {
        return str + str2 + i + str3;
    }

    public static String n(StringBuilder sb, Integer num, String str) {
        sb.append(num);
        sb.append(str);
        return sb.toString();
    }

    public static String o(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder p(int i, long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        sb.append(i);
        return sb;
    }

    public static /* synthetic */ List q(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj3 = objArr[i];
            Objects.requireNonNull(obj3);
            arrayList.add(obj3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ void r() {
    }

    public static void s(float f, sr9 sr9Var, uu5 uu5Var, uu5 uu5Var2, int i) {
        tn1.a(i, uu5Var2, ere.g(uu5Var, dtk.g(sr9Var, khd.b(f))));
    }

    public static void t(int i, cz2 cz2Var, uu5 uu5Var, boolean z) {
        cz2Var.p(uu5Var, Integer.valueOf(i));
        uu5Var.r(z);
    }

    public static void u(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void v(Integer num, String str, String str2, String str3, StringBuilder sb) {
        sb.append(num);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void w(StringBuilder sb, mx6 mx6Var, String str, mx6 mx6Var2, String str2) {
        sb.append(mx6Var);
        sb.append(str);
        sb.append(mx6Var2);
        sb.append(str2);
    }

    public static void x(StringBuilder sb, Integer num, String str, Double d, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(d);
        sb.append(str2);
    }

    public static void y(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
    }

    public static void z(StringBuilder sb, String str, String str2, Double d, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(d);
        sb.append(str3);
    }
}
