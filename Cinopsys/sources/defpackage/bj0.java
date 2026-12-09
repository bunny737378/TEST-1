package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bj0 {
    public static final bj0 a = new bj0();

    public final boolean a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof kv6) || !(obj2 instanceof kv6)) {
            return e77.i(obj, obj2);
        }
        kv6 kv6Var = (kv6) obj;
        kv6 kv6Var2 = (kv6) obj2;
        return e77.i(kv6Var.a, kv6Var2.a) && e77.i(kv6Var.b, kv6Var2.b) && kv6Var.d.equals(kv6Var2.d) && e77.i(kv6Var.m, kv6Var2.m) && kv6Var.n == kv6Var2.n && kv6Var.o == kv6Var2.o;
    }

    public final int b(Object obj) {
        if (!(obj instanceof kv6)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        kv6 kv6Var = (kv6) obj;
        return kv6Var.o.hashCode() + ((kv6Var.n.hashCode() + ((kv6Var.m.hashCode() + bvc.f((kv6Var.b.hashCode() + (kv6Var.a.hashCode() * 31)) * 961, 961, kv6Var.d)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
