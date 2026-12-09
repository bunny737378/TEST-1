package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l0h {
    public final b40 a;
    public final t5h b;
    public final boolean e;
    public final w04 g;
    public final fn5 h;
    public final pd8 i;
    public bm2 k;
    public eh7 l;
    public final int c = Integer.MAX_VALUE;
    public final boolean d = true;
    public final boolean f = true;
    public final List j = mp4.q;

    public l0h(b40 b40Var, t5h t5hVar, boolean z, w04 w04Var, fn5 fn5Var, pd8 pd8Var) {
        this.a = b40Var;
        this.b = t5hVar;
        this.e = z;
        this.g = w04Var;
        this.h = fn5Var;
        this.i = pd8Var;
    }

    public final void a(eh7 eh7Var) {
        bm2 bm2Var = this.k;
        if (bm2Var == null || eh7Var != this.l || bm2Var.h()) {
            this.l = eh7Var;
            bm2Var = new bm2(this.a, qgl.h0(this.b, eh7Var), this.j, this.g, this.h, this.e, this.i);
        }
        this.k = bm2Var;
    }
}
