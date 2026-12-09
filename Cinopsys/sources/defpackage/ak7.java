package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ak7 implements hgc {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile hgc b;

    public ak7(hgc hgcVar) {
        this.b = hgcVar;
    }

    @Override // defpackage.hgc
    public final Object get() {
        Object obj;
        Object obj2 = this.a;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.a;
            if (obj == obj3) {
                obj = this.b.get();
                this.a = obj;
                this.b = null;
            }
        }
        return obj;
    }
}
