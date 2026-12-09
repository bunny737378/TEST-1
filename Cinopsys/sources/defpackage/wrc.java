package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wrc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ msc t;

    public /* synthetic */ wrc(msc mscVar, byte b) {
        this.q = b;
        this.t = mscVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        msc mscVar = this.t;
        switch (b) {
            case 0:
                lrc lrcVar = (lrc) obj;
                lrcVar.getClass();
                mscVar.l(new arc(lrcVar));
                break;
            case 1:
                lrc lrcVar2 = (lrc) obj;
                lrcVar2.getClass();
                mscVar.l(new arc(lrcVar2));
                break;
            default:
                Set set = (Set) obj;
                set.getClass();
                mscVar.l(new zqc(set));
                break;
        }
        return woiVar;
    }
}
