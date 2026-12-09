package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hd2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ c4b u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ hd2(e4a e4aVar, c4b c4bVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = c4bVar;
        this.v = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        c4b c4bVar = this.u;
        e4a e4aVar2 = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                e4aVar2.setValue(str);
                c4bVar.i(c4bVar.h() + 1);
                e4aVar.setValue(Boolean.TRUE);
                break;
            default:
                str.getClass();
                e4aVar2.setValue(str);
                c4bVar.i(c4bVar.h() + 1);
                e4aVar.setValue(Boolean.TRUE);
                break;
        }
        return woiVar;
    }
}
