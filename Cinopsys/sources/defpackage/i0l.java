package defpackage;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i0l implements h0l, o2l {
    public final sbl q;

    public /* synthetic */ i0l(sbl sblVar) {
        this.q = sblVar;
    }

    public final void a(int i, String str, String str2, String str3) {
        String str4 = str == null ? "" : str;
        wzk wzkVar = this.q.u;
        sbl.W(wzkVar);
        wzkVar.K0(i, 0L, str4, str2, str3 == null ? "" : str3);
    }

    @Override // defpackage.h0l
    public final void b(String str, String str2) {
        a(1, str, "param_dropped_count", str2);
    }

    @Override // defpackage.o2l
    public final /* synthetic */ void c(String str, int i, IOException iOException, byte[] bArr, Map map) {
        this.q.A(str, i, iOException, bArr, map);
    }
}
