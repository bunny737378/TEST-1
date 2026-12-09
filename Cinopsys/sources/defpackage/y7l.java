package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y7l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lzk t;
    public final /* synthetic */ long u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ u8l w;

    public /* synthetic */ y7l(u8l u8lVar, lzk lzkVar, long j, boolean z, byte b) {
        this.q = b;
        this.t = lzkVar;
        this.u = j;
        this.v = z;
        this.w = u8lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        long j = this.u;
        boolean z = this.v;
        lzk lzkVar = this.t;
        u8l u8lVar = this.w;
        switch (b) {
            case 0:
                u8lVar.h0(lzkVar);
                u8lVar.t0(lzkVar, j, z);
                break;
            default:
                u8lVar.h0(lzkVar);
                u8lVar.t0(lzkVar, j, z);
                break;
        }
    }
}
