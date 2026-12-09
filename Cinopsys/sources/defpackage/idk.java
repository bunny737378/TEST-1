package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class idk {
    public final ugd a;
    public final e14 b = new e14(5);

    public idk(ugd ugdVar) {
        this.a = ugdVar;
    }

    public final void a(String str, Set set) {
        str.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bki.P(this.a, false, true, new i2b(this, new hdk((String) it.next(), str), (byte) 26));
        }
    }
}
