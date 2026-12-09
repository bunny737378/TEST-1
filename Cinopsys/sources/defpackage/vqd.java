package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vqd extends hh implements ut5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqd(xqd xqdVar, byte b) {
        super(2, xqdVar, xqd.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4);
        this.z = b;
        switch (b) {
            case 1:
                super(2, xqdVar, xqd.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.z;
        woi woiVar = woi.a;
        Object obj3 = this.q;
        switch (b) {
            case 0:
                xqd xqdVar = (xqd) obj3;
                i53.A(xqdVar.d0.c(), null, null, new wqd(xqdVar, ((qxi) obj).a, null, (byte) 1), 3);
                break;
            case 1:
                xqd xqdVar2 = (xqd) obj3;
                i53.A(xqdVar2.d0.c(), null, null, new wqd(xqdVar2, ((qxi) obj).a, null, (byte) 2), 3);
                break;
            case 2:
                ((ikj) obj3).c((List) obj);
                break;
            default:
                ((ikj) obj3).c((List) obj);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqd(Object obj, byte b) {
        super(2, obj, ikj.class, "noteTitlesRemoved", "noteTitlesRemoved(Ljava/util/List;)V", 4);
        this.z = b;
        switch (b) {
            case 3:
                super(2, obj, ikj.class, "noteTitlesRemoved", "noteTitlesRemoved(Ljava/util/List;)V", 4);
                break;
            default:
                break;
        }
    }
}
