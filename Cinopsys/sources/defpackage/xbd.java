package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class xbd extends bd1 {
    public xbd(ja3 ja3Var) {
        super(ja3Var);
        if (ja3Var == null || ja3Var.s() == ip4.q) {
            return;
        }
        ds.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return ip4.q;
    }
}
