package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class nxk extends jyk {
    public final /* synthetic */ uyk A;
    public final /* synthetic */ String w;
    public final /* synthetic */ String x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ fvk z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nxk(uyk uykVar, String str, String str2, boolean z, fvk fvkVar) {
        super(uykVar, true);
        this.w = str;
        this.x = str2;
        this.y = z;
        this.z = fvkVar;
        Objects.requireNonNull(uykVar);
        this.A = uykVar;
    }

    @Override // defpackage.jyk
    public final void a() {
        jvk jvkVar = this.A.f;
        ual.p(jvkVar);
        jvkVar.getUserProperties(this.w, this.x, this.y, this.z);
    }

    @Override // defpackage.jyk
    public final void b() {
        this.z.y(null);
    }
}
