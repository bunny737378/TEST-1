package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class tg3 implements lgc {
    public final /* synthetic */ byte q;
    public final vgl t;

    public /* synthetic */ tg3(vgl vglVar, byte b) {
        this.q = b;
        this.t = vglVar;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        vgl vglVar = this.t;
        switch (b) {
            case 0:
                return new ai2(vglVar.t, (Object) new evg((byte) 5), (Object) new evg((byte) 4), (byte) 14);
            default:
                return new xod(xod.v, (Context) vglVar.t, "com.google.android.datatransport.events");
        }
    }
}
