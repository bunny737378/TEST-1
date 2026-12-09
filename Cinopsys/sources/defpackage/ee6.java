package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ee6 {
    public static /* synthetic */ String A(int i) {
        if (i == 1) {
            return "ATTEMPT_MIGRATION";
        }
        if (i == 2) {
            return "NOT_GENERATED";
        }
        if (i == 3) {
            return "UNREGISTERED";
        }
        if (i != 4) {
            return i != 5 ? "null" : "REGISTER_ERROR";
        }
        return "REGISTERED";
    }

    public static final int a(int i) {
        if (i == 1) {
            return 40;
        }
        if (i == 2) {
            return 30;
        }
        if (i == 3) {
            return 20;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 5) {
            return 0;
        }
        throw null;
    }

    public static float b(float f, float f2, float f3, float f4, float f5) {
        return zsk.t((f - f2) / f3, f4, f5);
    }

    public static int c(int i, int i2, int i3, int i4) {
        return mj2.e(i) + i2 + i3 + i4;
    }

    public static int e(v2 v2Var, int i, int i2) {
        return (v2Var.hashCode() + i) * i2;
    }

    public static int f(deb debVar, int i, int i2) {
        return (debVar.hashCode() + i) * i2;
    }

    public static int g(ArrayList arrayList, int i, int i2) {
        return (arrayList.hashCode() + i) * i2;
    }

    public static Integer h(kad kadVar, String str, String str2, boolean z, int i) {
        kadVar.getClass();
        kadVar.d(str2, str, z);
        return Integer.valueOf(i);
    }

    public static String i(String str, StringBuilder sb, List list) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder j(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder k(String str, String str2, String str3, List list, List list2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(list);
        sb.append(str2);
        sb.append(list2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void l(da7 da7Var, Object obj, qy6 qy6Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = da7.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(da7Var, obj, qy6Var) && atomicReferenceFieldUpdater.get(da7Var) == obj) {
        }
    }

    public static /* synthetic */ void m(he8 he8Var) {
        if (he8Var != null) {
            return;
        }
        w46.o();
    }

    public static /* synthetic */ void n(ie8 ie8Var, ke8 ke8Var, ke8 ke8Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ie8.a;
        while (!atomicReferenceFieldUpdater.compareAndSet(ie8Var, ke8Var, ke8Var2) && atomicReferenceFieldUpdater.get(ie8Var) == ke8Var) {
        }
    }

    public static void o(q6b q6bVar, float f, float f2, float f3) {
        q6bVar.h(f, f2);
        q6bVar.o(f3);
        q6bVar.c();
    }

    public static void p(kad kadVar, long j, String str, boolean z) {
        kadVar.getClass();
        kadVar.d(Long.valueOf(j), str, z);
    }

    public static /* synthetic */ void q(acd acdVar) {
        if (acdVar == null) {
            return;
        }
        w46.o();
    }

    public static /* synthetic */ void r(Object obj) {
        throw new ClassCastException();
    }

    public static void s(StringBuilder sb, et5 et5Var, String str, et5 et5Var2, String str2) {
        sb.append(et5Var);
        sb.append(str);
        sb.append(et5Var2);
        sb.append(str2);
    }

    public static void t(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static /* synthetic */ boolean u(da7 da7Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = da7.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(da7Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(da7Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(he8 he8Var, he8 he8Var2, he8 he8Var3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = he8.t;
        while (!atomicReferenceFieldUpdater.compareAndSet(he8Var, he8Var2, he8Var3)) {
            if (atomicReferenceFieldUpdater.get(he8Var) != he8Var2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReference atomicReference, tdb tdbVar, tdb tdbVar2) {
        while (!atomicReference.compareAndSet(tdbVar, tdbVar2)) {
            if (atomicReference.get() != tdbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(he8 he8Var, he8 he8Var2, he8 he8Var3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = he8.q;
        while (!atomicReferenceFieldUpdater.compareAndSet(he8Var, he8Var2, he8Var3)) {
            if (atomicReferenceFieldUpdater.get(he8Var) != he8Var2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReference atomicReference, tdb tdbVar, tdb tdbVar2) {
        while (!atomicReference.compareAndSet(tdbVar, tdbVar2)) {
            if (atomicReference.get() != tdbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String z(int i) {
        if (i == 1) {
            return "ERROR";
        }
        if (i == 2) {
            return "WARN";
        }
        if (i == 3) {
            return "INFO";
        }
        if (i != 4) {
            return i != 5 ? "null" : "TRACE";
        }
        return "DEBUG";
    }
}
