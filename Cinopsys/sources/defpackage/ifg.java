package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class ifg implements lr6 {
    public volatile boolean q = false;
    public final ConcurrentHashMap t = new ConcurrentHashMap();
    public final LinkedBlockingQueue u = new LinkedBlockingQueue();

    @Override // defpackage.lr6
    public final synchronized ff8 d(String str) {
        hfg hfgVar;
        hfgVar = (hfg) this.t.get(str);
        if (hfgVar == null) {
            hfgVar = new hfg(str, this.u, this.q);
            this.t.put(str, hfgVar);
        }
        return hfgVar;
    }
}
