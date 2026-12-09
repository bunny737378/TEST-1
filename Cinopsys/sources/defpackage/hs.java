package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class hs implements jgc {
    public final /* synthetic */ byte q;
    public final Object t;

    public hs(kg2 kg2Var, n37 n37Var) {
        this.q = (byte) 2;
        this.t = new rsf(kg2Var, n37Var);
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                Context context = (Context) ((da0) obj).b();
                context.getClass();
                return new is(context);
            case 1:
                return new opd((w1) ((ir4) obj).b());
            default:
                return (rsf) obj;
        }
    }

    public /* synthetic */ hs(jgc jgcVar, byte b) {
        this.q = b;
        this.t = jgcVar;
    }
}
