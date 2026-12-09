package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class adl extends idl {
    public volatile boolean w;
    public final boolean x;

    public adl(String str, u93 u93Var, boolean z) {
        super(str, u93Var);
        this.x = z;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object a() {
        return Boolean.valueOf(this.x);
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object d() {
        return Boolean.valueOf(this.w);
    }

    @Override // defpackage.idl
    public final /* synthetic */ void e(Object obj) {
        this.w = ((Boolean) obj).booleanValue();
    }
}
