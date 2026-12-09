package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h2a implements md4 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ h2a(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.md4
    public final void a() {
        switch (this.q) {
            case 0:
                String str = (String) this.t;
                ju0 ju0Var = (ju0) this.u;
                synchronized (i2a.b) {
                    LinkedHashMap linkedHashMap = i2a.c;
                    i2a i2aVar = (i2a) linkedHashMap.get(str);
                    if (i2aVar != null) {
                        i2aVar.a.remove(ju0Var);
                        if (i2aVar.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            i2aVar.stopWatching();
                        }
                    }
                    break;
                }
                return;
            default:
                ((Context) this.t).unregisterComponentCallbacks((ux) this.u);
                return;
        }
    }
}
