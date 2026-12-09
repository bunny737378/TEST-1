package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jw4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ byte t;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jw4(int i, byte b) {
        this.q = b;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = false;
        byte b2 = this.t;
        switch (b) {
            case 0:
                gvc gvcVar = (gvc) obj;
                gvcVar.getClass();
                Integer num = gvcVar.c;
                if (num != null && num.intValue() < b2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                if (b2 > 60) {
                    b2 = 60;
                }
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e("watched", "types_in", false);
                return woi.a;
        }
    }
}
