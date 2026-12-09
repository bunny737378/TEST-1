package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class llk {
    public final /* synthetic */ byte a;

    public /* synthetic */ llk(byte b) {
        this.a = b;
    }

    public final void a(rkk rkkVar, Iterator it, hlk hlkVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (!rkkVar.c) {
                    ds.r("non repeating key");
                } else if (rkkVar.d && ((zmk) zmk.t.get()).q > 20) {
                    while (it.hasNext()) {
                        hlkVar.a(rkkVar.a, it.next());
                    }
                } else {
                    rkkVar.a(it, hlkVar);
                }
                break;
        }
    }

    private final void b(rkk rkkVar, Iterator it, hlk hlkVar) {
    }
}
