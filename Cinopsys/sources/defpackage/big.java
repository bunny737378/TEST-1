package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class big implements gt5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ long v;

    public /* synthetic */ big(boolean z, String str, bjg bjgVar, boolean z2, long j) {
        this.q = z;
        this.t = str;
        this.u = z2;
        this.v = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        t3a t3aVar = (t3a) obj;
        t3aVar.getClass();
        boolean z = this.q;
        String str = this.t;
        boolean z2 = z || str != null;
        qpb qpbVar = bjg.q;
        Long l = (Long) t3aVar.c(qpbVar);
        if (z2 || !bjg.c(t3aVar)) {
            t3aVar.d(qpbVar);
            bjg.h(t3aVar, z, str);
        } else if (this.u) {
            long j = this.v;
            if (l == null) {
                t3aVar.f(qpbVar, Long.valueOf(j));
            } else if (j - l.longValue() >= 86400000) {
                t3aVar.d(qpbVar);
                bjg.h(t3aVar, false, null);
            }
        }
        return woi.a;
    }
}
