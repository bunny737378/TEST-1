package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class hgi implements b9e {
    public final b9e a;
    public final gt5 b;

    public hgi(b9e b9eVar, gt5 gt5Var) {
        b9eVar.getClass();
        this.a = b9eVar;
        this.b = gt5Var;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new ggi(this);
    }
}
