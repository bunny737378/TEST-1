package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class un8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ byte u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ un8(int i, String str) {
        this.q = (byte) 0;
        this.u = i;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e(str, "cursor", false);
                kadVar.e(7, "days", false);
                break;
            case 1:
                kadVar.e(ee6.h(kadVar, "id", str, false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.e(ee6.h(kadVar, "id", str, false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ un8(String str, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = i;
    }
}
