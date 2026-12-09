package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kl9 {
    public final pq6 a;
    public final ai2 b;
    public final HashMap c;

    public kl9(Context context, ai2 ai2Var) {
        pq6 pq6Var = new pq6(context);
        this.c = new HashMap();
        this.a = pq6Var;
        this.b = ai2Var;
    }

    public final synchronized lhi a(String str) {
        if (this.c.containsKey(str)) {
            return (lhi) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryU = this.a.u(str);
        if (cctBackendFactoryU == null) {
            return null;
        }
        ai2 ai2Var = this.b;
        lhi lhiVarCreate = cctBackendFactoryU.create(new eq0((Context) ai2Var.t, (evg) ai2Var.u, (evg) ai2Var.v, str));
        this.c.put(str, lhiVarCreate);
        return lhiVarCreate;
    }
}
