package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class sd4 extends a2 {
    public final Iterator u;
    public final gt5 v;
    public final HashSet w;

    public sd4(Iterator it, gt5 gt5Var) {
        it.getClass();
        this.u = it;
        this.v = gt5Var;
        this.w = new HashSet();
    }

    @Override // defpackage.a2
    public final void a() {
        Object next;
        do {
            Iterator it = this.u;
            if (!it.hasNext()) {
                this.q = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.w.add(this.v.j(next)));
        this.t = next;
        this.q = (byte) 1;
    }
}
