package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class tgd {
    public da3 a;
    public Executor b;
    public ngd c;
    public x87 d;
    public final ai2 e = new ai2(new bt(0, this, tgd.class, "onClosed", "onClosed()V", 0, 11));
    public final ThreadLocal f = new ThreadLocal();
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public boolean i = true;

    public abstract Object a(tr7 tr7Var);

    public List b(LinkedHashMap linkedHashMap) {
        return mp4.q;
    }

    public x87 c() {
        throw new zca("This function should be implemented by Room's generated database implementation.");
    }

    public ygd d() {
        throw new zca("This function should be implemented by Room's generated database implementation.");
    }

    public final x87 e() {
        x87 x87Var = this.d;
        if (x87Var != null) {
            return x87Var;
        }
        e77.X("internalTracker");
        throw null;
    }

    public Set f() {
        return tp4.q;
    }

    public Map g() {
        return np4.q;
    }

    public Map h() {
        return np4.q;
    }

    public final Object i(boolean z, ut5 ut5Var, la3 la3Var) {
        ul8.W(this);
        ngd ngdVar = this.c;
        if (ngdVar != null) {
            return ngdVar.o(z, ut5Var, la3Var);
        }
        e77.X("connectionManager");
        throw null;
    }
}
