package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ybd extends xbd implements eu5 {
    public final byte t;

    /* JADX WARN: Multi-variable type inference failed */
    public ybd(int i, ja3 ja3Var) {
        super(ja3Var);
        this.t = i;
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.t;
    }

    @Override // defpackage.bd1
    public final String toString() {
        if (this.q != null) {
            return super.toString();
        }
        r1d.a.getClass();
        return s1d.a(this);
    }
}
