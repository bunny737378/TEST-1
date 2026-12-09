package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g4f {
    public static h4f a(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        if (xcg.X0(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            acdVar = (h4f) h4f.d.b(h4f.Companion.serializer(), str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (h4f) (acdVar instanceof acd ? null : acdVar);
    }

    public final id7 serializer() {
        return f4f.a;
    }
}
