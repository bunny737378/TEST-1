package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a6a {
    public final hg7 a;
    public final ehd b;
    public final ehd c;
    public final ehd d;
    public final AtomicReference e;
    public volatile ro f;
    public volatile iji g;

    public a6a(hg7 hg7Var) {
        hg7Var.getClass();
        this.a = hg7Var;
        this.b = new ehd((byte) 14);
        this.c = new ehd((byte) 14);
        this.d = new ehd((byte) 14);
        this.e = new AtomicReference(null);
    }

    public final void a() {
    }

    public final void b(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.g = new iji(list, list2, list3);
    }

    public final void c(qh9 qh9Var, boolean z) {
        if (this.a.e.q.getValue() == kb0.ENGLISH || z) {
            this.b.E(qh9Var.a, qh9Var);
        }
    }
}
