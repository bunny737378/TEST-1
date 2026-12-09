package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dz1 {
    public final Context a;
    public final hc3 b;
    public final mzf c;
    public final mzf d;
    public final LinkedHashSet e;

    public dz1(hc3 hc3Var, Context context) {
        hc3Var.getClass();
        this.a = context;
        this.b = hc3Var;
        this.c = new mzf();
        this.d = new mzf();
        this.e = new LinkedHashSet();
    }

    public final boolean a(vke vkeVar) {
        List<String> listE = vkeVar.e();
        if (listE.isEmpty()) {
            return false;
        }
        for (String str : listE) {
            if (!this.c.containsKey(str) && !this.d.containsKey(str)) {
                return true;
            }
        }
        return false;
    }
}
