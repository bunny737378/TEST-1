package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class qkc implements vic {
    public final /* synthetic */ vkc a;
    public final /* synthetic */ blc b;
    public final /* synthetic */ Date c;
    public final /* synthetic */ s78 d;

    public qkc(vkc vkcVar, blc blcVar, Date date, s78 s78Var) {
        this.a = vkcVar;
        this.b = blcVar;
        this.c = date;
        this.d = s78Var;
    }

    @Override // defpackage.vic
    public final void a(ujc ujcVar, boolean z) {
        ujcVar.getClass();
        this.a.q(this.b, ujcVar, this.c, null);
        this.d.a(ujcVar, z);
    }

    @Override // defpackage.vic
    public final void b(wag wagVar, pl3 pl3Var) {
        this.a.q(this.b, null, this.c, pl3Var.q.t);
        this.d.a.p(wagVar, pl3Var);
    }
}
