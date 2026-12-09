package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ax3 implements za6, ab6 {
    public final ak7 a;
    public final Context b;
    public final hgc c;
    public final Set d;
    public final Executor e;

    public ax3(Context context, String str, Set set, hgc hgcVar, Executor executor) {
        this.a = new ak7(new sy2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = hgcVar;
        this.b = context;
    }

    public final nfl a() {
        if (!leg.x0(this.b)) {
            return leg.l0("");
        }
        return leg.V(this.e, new zw3(this, (byte) 0));
    }

    public final void b() {
        if (this.d.size() <= 0) {
            leg.l0(null);
        } else if (!leg.x0(this.b)) {
            leg.l0(null);
        } else {
            leg.V(this.e, new q23(this, (byte) 2));
        }
    }
}
