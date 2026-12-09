package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e1l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public e1l(i1l i1lVar, v0l v0lVar, long j) {
        this.u = v0lVar;
        this.t = j;
        Objects.requireNonNull(i1lVar);
        this.v = i1lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Object obj = this.v;
        long j = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                i1l i1lVar = (i1l) obj;
                i1lVar.e0((v0l) obj2, false, j);
                i1lVar.w = null;
                eal ealVarO = ((f4l) i1lVar.q).o();
                ealVarO.P();
                ealVarO.a0();
                ealVarO.o0(new nz3(ealVarO, null));
                break;
            default:
                u8l u8lVar = (u8l) obj2;
                u8lVar.B0("fetch_sgtm_batches", j);
                abl ablVar = (abl) obj;
                if (ablVar != null) {
                    ArrayList arrayList = ablVar.q;
                    if (!arrayList.isEmpty()) {
                        u8lVar.y0("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_fetched_batches", Integer.valueOf(arrayList.size())));
                    }
                } else {
                    u8lVar.y0("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_failed_fetch", 1));
                }
                break;
        }
    }

    public /* synthetic */ e1l(u8l u8lVar, long j, abl ablVar) {
        this.u = u8lVar;
        this.t = j;
        this.v = ablVar;
    }
}
