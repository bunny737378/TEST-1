package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e35 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lqd t;

    public /* synthetic */ e35(lqd lqdVar, byte b) {
        this.q = b;
        this.t = lqdVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        lqd lqdVar = this.t;
        switch (b) {
            case 0:
                if (lqdVar.f.h() > 0 && lqdVar.f.h() != Integer.MAX_VALUE) {
                    z = true;
                }
                break;
            default:
                if (lqdVar.f.h() > 0 && lqdVar.f.h() != Integer.MAX_VALUE) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
