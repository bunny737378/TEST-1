package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class uv5 implements b9e {
    public final et5 a;
    public final gt5 b;

    public uv5(et5 et5Var, gt5 gt5Var) {
        this.a = et5Var;
        this.b = gt5Var;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new q02(this);
    }
}
