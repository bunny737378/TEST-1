package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nda implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ nda(String str, e4a e4aVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        e4a e4aVar = this.u;
        String str = this.t;
        switch (b) {
            case 0:
                String str2 = ((c4h) e4aVar.getValue()).a.t;
                if (str == null) {
                    str = "";
                }
                return Boolean.valueOf(!e77.i(str2, str));
            default:
                e4aVar.setValue(new d1j(str));
                return woi.a;
        }
    }
}
