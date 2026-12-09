package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class fd5 implements b9e {
    public final b9e a;
    public final boolean b;
    public final gt5 c;

    public fd5(b9e b9eVar, boolean z, gt5 gt5Var) {
        this.a = b9eVar;
        this.b = z;
        this.c = gt5Var;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new ed5(this);
    }
}
