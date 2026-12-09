package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class bxk extends jyk {
    public final /* synthetic */ byte w = 0;
    public final /* synthetic */ uyk x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxk(uyk uykVar, Bundle bundle) {
        super(uykVar, true);
        this.y = bundle;
        Objects.requireNonNull(uykVar);
        this.x = uykVar;
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = this.x.f;
                ual.p(jvkVar);
                jvkVar.setConditionalUserProperty((Bundle) this.y, this.q);
                break;
            case 1:
                jvk jvkVar2 = this.x.f;
                ual.p(jvkVar2);
                jvkVar2.retrieveAndUploadBatches(new lxk(this, (zwk) this.y));
                break;
            default:
                jvk jvkVar3 = this.x.f;
                ual.p(jvkVar3);
                jvkVar3.logHealthData(5, "Error with data collection. Data lost.", new uka((Throwable) this.y), new uka(null), new uka(null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxk(uyk uykVar, Throwable th) {
        super(uykVar, false);
        this.y = th;
        this.x = uykVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxk(uyk uykVar, zwk zwkVar) {
        super(uykVar, true);
        this.y = zwkVar;
        this.x = uykVar;
    }
}
