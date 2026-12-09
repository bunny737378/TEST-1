package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class obl {
    public static final ve0 a = new ve0(0);

    public static synchronized void a() {
        ve0 ve0Var = a;
        Iterator it = ((se0) ve0Var.values()).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        ve0Var.clear();
    }
}
