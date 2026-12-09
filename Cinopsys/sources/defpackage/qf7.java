package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class qf7 implements eu5, Serializable {
    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    public qf7(int i) {
        this.q = i;
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.q;
    }

    public final String toString() {
        r1d.a.getClass();
        return s1d.a(this);
    }
}
