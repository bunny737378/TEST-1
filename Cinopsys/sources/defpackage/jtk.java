package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class jtk implements mtk {
    public final /* synthetic */ byte q;
    public final gi t;
    public final String u;

    public /* synthetic */ jtk(gi giVar, String str, byte b) {
        this.q = b;
        this.t = giVar;
        this.u = str;
    }

    @Override // defpackage.mtk
    public final gi a(dsk dskVar) {
        byte b = this.q;
        String str = this.u;
        gi giVar = this.t;
        switch (b) {
            case 0:
                gi giVarH = giVar.h();
                giVarH.k(str, dskVar);
                ((HashMap) giVarH.d).put(str, Boolean.TRUE);
                return giVarH;
            default:
                giVar.k(str, dskVar);
                return giVar;
        }
    }
}
