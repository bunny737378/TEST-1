package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hxk extends jyk {
    public final /* synthetic */ byte w = 0;
    public final /* synthetic */ uyk x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxk(uyk uykVar, Boolean bool) {
        super(uykVar, true);
        this.y = bool;
        Objects.requireNonNull(uykVar);
        this.x = uykVar;
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = this.x.f;
                ual.p(jvkVar);
                jvkVar.setMeasurementEnabled(((Boolean) this.y).booleanValue(), this.q);
                break;
            default:
                jvk jvkVar2 = this.x.f;
                ual.p(jvkVar2);
                jvkVar2.registerOnMeasurementEventListener((lyk) this.y);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxk(uyk uykVar, lyk lykVar) {
        super(uykVar, true);
        this.y = lykVar;
        this.x = uykVar;
    }
}
