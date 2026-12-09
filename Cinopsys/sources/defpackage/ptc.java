package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ptc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wtc t;
    public final /* synthetic */ Context u;

    public /* synthetic */ ptc(wtc wtcVar, Context context, byte b) {
        this.q = b;
        this.t = wtcVar;
        this.u = context;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Context context = this.u;
        wtc wtcVar = this.t;
        switch (b) {
            case 0:
                String str = wtcVar.g;
                if (str != null) {
                    ez1.P(context, str);
                }
                break;
            default:
                String str2 = wtcVar.g;
                if (str2 != null) {
                    ez1.P(context, str2);
                }
                break;
        }
        return woiVar;
    }
}
