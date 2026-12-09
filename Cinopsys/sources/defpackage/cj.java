package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c4b t;

    public /* synthetic */ cj(c4b c4bVar, byte b) {
        this.q = b;
        this.t = c4bVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        c4b c4bVar = this.t;
        switch (b) {
            case 0:
                c4bVar.i(((Integer) obj).intValue());
                return woiVar;
            case 1:
                c4bVar.i(((Integer) obj).intValue());
                return woiVar;
            case 2:
                c4bVar.i(((Integer) obj).intValue());
                return woiVar;
            case 3:
                c4bVar.i((int) (((a57) obj).a & 4294967295L));
                return woiVar;
            case 4:
                c4bVar.i(((Integer) obj).intValue());
                return woiVar;
            case 5:
                c4bVar.i((int) (((a57) obj).a & 4294967295L));
                return woiVar;
            case 6:
                ((kd4) obj).getClass();
                if (c4bVar != null) {
                    c4bVar.i(c4bVar.h() + 1);
                }
                return new mu(c4bVar, (byte) 7);
            case 7:
                c4bVar.i((int) (((a57) obj).a & 4294967295L));
                return woiVar;
            case 8:
                c4bVar.i(((Integer) obj).intValue());
                return woiVar;
            case 9:
                c4bVar.i(Math.max(c4bVar.h(), (int) (((a57) obj).a & 4294967295L)));
                return woiVar;
            default:
                c4bVar.i(Math.max(c4bVar.h(), (int) (((a57) obj).a & 4294967295L)));
                return woiVar;
        }
    }
}
