package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tj7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ String u;

    public /* synthetic */ tj7(Context context, String str, byte b) {
        this.q = b;
        this.t = context;
        this.u = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        Context context = this.t;
        switch (b) {
            case 0:
                return e9e.k(context, str);
            case 1:
                ez1.P(context, str);
                return woiVar;
            case 2:
                ez1.P(context, str);
                return woiVar;
            case 3:
                ez1.P(context, str);
                return woiVar;
            case 4:
                ez1.P(context, str);
                return woiVar;
            case 5:
                ez1.P(context, str);
                return woiVar;
            case 6:
                ez1.P(context, str);
                return woiVar;
            case 7:
                ez1.P(context, str);
                return woiVar;
            case 8:
                ez1.P(context, "https://www.imdb.com/name/".concat(str));
                return woiVar;
            case 9:
                ez1.P(context, str);
                return woiVar;
            default:
                return rn3.M(context, str);
        }
    }
}
