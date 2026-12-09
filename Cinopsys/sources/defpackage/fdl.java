package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fdl extends idl {
    public volatile double w;

    public fdl(u93 u93Var) {
        super("measurement.test.double_flag", u93Var);
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // defpackage.idl
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.w);
    }

    @Override // defpackage.idl
    public final /* synthetic */ void e(Object obj) {
        this.w = ((Double) obj).doubleValue();
    }
}
