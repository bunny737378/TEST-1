package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hal extends upk {
    public final /* synthetic */ byte u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hal(String str, byte b) {
        super(str);
        this.u = b;
    }

    @Override // defpackage.upk
    public final dsk a(gi giVar, List list) {
        byte b = this.u;
        osk oskVar = dsk.i;
        switch (b) {
            case 0:
                return oskVar;
            case 1:
            case 2:
                return this;
            case 3:
                return new cpk(Double.valueOf(0.0d));
            default:
                return oskVar;
        }
    }
}
