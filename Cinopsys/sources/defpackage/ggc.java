package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ggc {
    public final egc a;
    public final boolean b;
    public final fzf c;
    public final gt5 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public ggc(egc egcVar, Object obj, boolean z, fzf fzfVar, gt5 gt5Var, boolean z2) {
        this.a = egcVar;
        this.b = z;
        this.c = fzfVar;
        this.d = gt5Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        throw tb2.f("Unexpected form of a provided value");
    }
}
