package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ojg extends la3 implements eu5 {
    public final byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public ojg(int i, ja3 ja3Var) {
        super(ja3Var);
        this.v = i;
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.v;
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
