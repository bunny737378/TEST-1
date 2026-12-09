package defpackage;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zhk {
    public static final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final b36 a;

    public zhk(b36 b36Var) {
        this.a = b36Var;
    }

    public final sjk a(sjk sjkVar) {
        sjkVar.f();
        b36 b36Var = this.a;
        h36 h36Var = b36Var.j;
        h36Var.getClass();
        fik fikVar = new fik(new nik(sjkVar), h36Var.A.get(), b36Var);
        cjk cjkVar = h36Var.E;
        cjkVar.sendMessage(cjkVar.obtainMessage(4, fikVar));
        return sjkVar;
    }
}
