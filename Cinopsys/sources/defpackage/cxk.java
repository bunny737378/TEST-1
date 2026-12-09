package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class cxk extends jyk {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w = 0;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ uyk z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxk(uyk uykVar, String str, String str2, Bundle bundle) {
        super(uykVar, true);
        this.x = str;
        this.y = str2;
        this.A = bundle;
        Objects.requireNonNull(uykVar);
        this.z = uykVar;
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = this.z.f;
                ual.p(jvkVar);
                jvkVar.clearConditionalUserProperty(this.x, this.y, (Bundle) this.A);
                break;
            case 1:
                jvk jvkVar2 = this.z.f;
                ual.p(jvkVar2);
                jvkVar2.getConditionalUserProperties(this.x, this.y, (fvk) this.A);
                break;
            default:
                jvk jvkVar3 = this.z.f;
                ual.p(jvkVar3);
                jvkVar3.setCurrentScreenByScionActivityInfo((xwk) this.A, this.x, this.y, this.q);
                break;
        }
    }

    @Override // defpackage.jyk
    public final void b() {
        switch (this.w) {
            case 1:
                ((fvk) this.A).y(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxk(uyk uykVar, String str, String str2, fvk fvkVar) {
        super(uykVar, true);
        this.x = str;
        this.y = str2;
        this.A = fvkVar;
        Objects.requireNonNull(uykVar);
        this.z = uykVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxk(uyk uykVar, xwk xwkVar, String str, String str2) {
        super(uykVar, true);
        this.A = xwkVar;
        this.x = str;
        this.y = str2;
        Objects.requireNonNull(uykVar);
        this.z = uykVar;
    }
}
