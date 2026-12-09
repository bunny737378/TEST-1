package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yf2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ int u;

    public /* synthetic */ yf2(Context context, int i, byte b) {
        this.q = b;
        this.t = context;
        this.u = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        Context context = this.t;
        switch (b) {
            case 0:
                context.getClass();
                sqh.G(context, i);
                break;
            default:
                String str = bne.a;
                ez1.P(context, "https://www.themoviedb.org/person/" + i);
                break;
        }
        return woiVar;
    }
}
