package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class kxk extends jyk {
    public final /* synthetic */ byte w;
    public final /* synthetic */ String x;
    public final /* synthetic */ uyk y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxk(uyk uykVar, String str, byte b) {
        super(uykVar, true);
        this.w = b;
        switch (b) {
            case 1:
                this.x = str;
                Objects.requireNonNull(uykVar);
                this.y = uykVar;
                super(uykVar, true);
                break;
            default:
                this.x = str;
                Objects.requireNonNull(uykVar);
                this.y = uykVar;
                break;
        }
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = this.y.f;
                ual.p(jvkVar);
                jvkVar.beginAdUnitExposure(this.x, this.t);
                break;
            default:
                jvk jvkVar2 = this.y.f;
                ual.p(jvkVar2);
                jvkVar2.endAdUnitExposure(this.x, this.t);
                break;
        }
    }
}
