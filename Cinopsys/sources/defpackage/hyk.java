package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class hyk extends jyk {
    public final /* synthetic */ uyk A;
    public final /* synthetic */ String w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Bundle y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hyk(uyk uykVar, String str, String str2, Bundle bundle, boolean z) {
        super(uykVar, true);
        this.w = str;
        this.x = str2;
        this.y = bundle;
        this.z = z;
        this.A = uykVar;
    }

    @Override // defpackage.jyk
    public final void a() {
        long j = this.q;
        uyk uykVar = this.A;
        if (uykVar.g < 157) {
            jvk jvkVar = uykVar.f;
            ual.p(jvkVar);
            jvkVar.logEvent(this.w, this.x, this.y, this.z, true, j);
        } else {
            long j2 = this.t;
            jvk jvkVar2 = uykVar.f;
            ual.p(jvkVar2);
            jvkVar2.logEventWithElapsedTime(this.w, this.x, this.y, this.z, true, j, j2);
        }
    }
}
