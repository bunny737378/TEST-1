package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hdl extends idl {
    public volatile String w;
    public final String x;

    public hdl(String str, u93 u93Var, String str2) {
        super(str, u93Var);
        this.x = str2;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object a() {
        return this.x;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object c(Object obj) {
        return (String) obj;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object d() {
        return this.w;
    }

    @Override // defpackage.idl
    public final /* synthetic */ void e(Object obj) {
        this.w = (String) obj;
    }

    @Override // defpackage.idl
    public final /* bridge */ /* synthetic */ Object b(String str) {
        return str;
    }
}
