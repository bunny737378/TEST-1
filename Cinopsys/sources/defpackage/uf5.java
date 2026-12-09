package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class uf5 implements b9e {
    public final b9e a;
    public final gt5 b;
    public final gt5 c;

    public uf5(b9e b9eVar, gt5 gt5Var, gt5 gt5Var2) {
        b9eVar.getClass();
        this.a = b9eVar;
        this.b = gt5Var;
        this.c = gt5Var2;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new tf5(this);
    }
}
