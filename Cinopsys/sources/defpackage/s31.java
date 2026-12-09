package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s31 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ti8 t;
    public final /* synthetic */ Context u;

    public /* synthetic */ s31(ti8 ti8Var, Context context, byte b) {
        this.q = b;
        this.t = ti8Var;
        this.u = context;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.String[]] */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Context context = this.u;
        ti8 ti8Var = this.t;
        switch (b) {
            case 0:
                aab.g0(ti8Var, context, new String[]{"*/*"});
                break;
            case 1:
                aab.g0(ti8Var, context, new String[]{"*/*"});
                break;
            default:
                aab.g0(ti8Var, context, null);
                break;
        }
        return woiVar;
    }
}
