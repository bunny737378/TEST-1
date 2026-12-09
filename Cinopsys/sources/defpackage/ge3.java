package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ge3 {
    public final pn3 a;
    public final ai2 b;

    public ge3(pn3 pn3Var, lb5 lb5Var) {
        this.a = pn3Var;
        this.b = new ai2(lb5Var);
    }

    public final void a(String str) {
        ai2 ai2Var = this.b;
        synchronized (ai2Var) {
            if (!Objects.equals((String) ai2Var.u, str)) {
                ai2.Y((lb5) ai2Var.t, str, (String) ai2Var.v);
                ai2Var.u = str;
            }
        }
    }
}
