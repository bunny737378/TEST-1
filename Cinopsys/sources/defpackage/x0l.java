package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x0l {
    public final String a;
    public final suk b;
    public final Object c;
    public volatile Object d = null;

    public /* synthetic */ x0l(String str, Object obj, suk sukVar) {
        this.a = str;
        this.c = obj;
        this.b = sukVar;
    }

    public final Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        if (bki.g != null) {
            if (!dvg.b()) {
                try {
                    for (x0l x0lVar : z0l.a) {
                        if (dvg.b()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objA = null;
                        try {
                            suk sukVar = x0lVar.b;
                            if (sukVar != null) {
                                objA = sukVar.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        x0lVar.d = objA;
                    }
                } catch (SecurityException unused2) {
                }
                suk sukVar2 = this.b;
                if (sukVar2 == null) {
                    return this.c;
                }
                try {
                    return sukVar2.a();
                } catch (IllegalStateException | SecurityException unused3) {
                    return this.c;
                }
            }
            Object obj2 = this.d;
            if (obj2 != null) {
                return obj2;
            }
        }
        return this.c;
    }
}
