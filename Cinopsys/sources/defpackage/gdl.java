package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gdl extends idl {
    public volatile long w;
    public final long x;

    public gdl(String str, u93 u93Var, long j) {
        super(str, u93Var);
        this.x = j;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object a() {
        return Long.valueOf(this.x);
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object c(Object obj) {
        return (Long) obj;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object d() {
        return Long.valueOf(this.w);
    }

    @Override // defpackage.idl
    public final /* synthetic */ void e(Object obj) {
        this.w = ((Long) obj).longValue();
    }
}
