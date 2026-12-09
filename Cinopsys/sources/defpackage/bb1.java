package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bb1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c4b t;

    public /* synthetic */ bb1(c4b c4bVar, byte b) {
        this.q = b;
        this.t = c4bVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        int iH;
        byte b = this.q;
        c4b c4bVar = this.t;
        switch (b) {
            case 0:
                jhd jhdVar = hb1.a;
                iH = c4bVar.h();
                break;
            case 1:
                List list = tz1.a;
                iH = c4bVar.h();
                break;
            default:
                iH = c4bVar.h();
                break;
        }
        return Integer.valueOf(iH);
    }
}
