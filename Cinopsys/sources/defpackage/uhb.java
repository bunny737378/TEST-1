package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class uhb {
    public static final ArrayList e = new ArrayList();
    public final p26 a;
    public final bki b;
    public List c;
    public boolean d;

    public uhb(p26 p26Var, bki bkiVar) {
        p26Var.getClass();
        ArrayList arrayList = e;
        arrayList.getClass();
        if ((arrayList instanceof zc7) && !(arrayList instanceof bd7)) {
            bki.a0("kotlin.collections.MutableList", arrayList);
            throw null;
        }
        this.a = p26Var;
        this.b = bkiVar;
        this.c = arrayList;
        this.d = true;
        if (arrayList.isEmpty()) {
            return;
        }
        ds.r("The shared empty array list has been modified");
        throw null;
    }

    public final String toString() {
        return "Phase `" + ((String) this.a.t) + "`, " + this.c.size() + " handlers";
    }
}
